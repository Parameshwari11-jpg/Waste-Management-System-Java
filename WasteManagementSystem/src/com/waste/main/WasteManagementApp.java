package com.waste.main;

import com.waste.entity.*;
import com.waste.repository.EntityDetails;
import com.waste.service.*;

import java.time.LocalDate;
import java.util.Scanner;

public class WasteManagementApp {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        initDefaultData();
        while(true) {
        	System.out.println("\n--------- WASTE MANAGEMENT SYSTEM ----------");
        	System.out.println("\n1.Register");
        	System.out.println("2.Login");
        	System.out.println("3.Exit");
        	System.out.print("Enter your choice (1 to 3): "); 
        	int choice = sc.nextInt();
            switch(choice) {
                case 1: registerUser(); break;
                case 2: loginUser(); break;
                case 3: 
                	System.out.println("\nExiting the Waste Management System. Have a nice day!\n");
                	System.exit(0);
                	System.exit(0);
            }
        }
    }
    static void initDefaultData() {
    	EntityDetails.users.add(new User("admin1","Abi","123", Role.ADMIN,"abi@gmail.com",987654321,"Chennai"));
    	EntityDetails.users.add(new User("admin2","Divya","123", Role.ADMIN,"divya@gmail.com",987654322,"Coimbatore"));
    	
    	EntityDetails.users.add(new User("staff1","Babu","123", Role.STAFF,"babu@gmail.com",900000001,"Coimbatore"));
    	EntityDetails.users.add(new User("staff2","Chandra","123", Role.STAFF,"chandra@gmail.com",900000002,"Madurai"));
    	EntityDetails.users.add(new User("staff3","Dany","123", Role.STAFF,"dany@gmail.com",900000003,"Salem"));
    	EntityDetails.users.add(new User("staff4","Eniyavan","123", Role.STAFF,"eniyavan@gmail.com",900000004,"Trichy"));
    	EntityDetails.users.add(new User("staff5","Farik","123", Role.STAFF,"farik@gmail.com",900000005,"Erode"));

    	EntityDetails.users.add(new User("cust1","Arun","123", Role.CUSTOMER,"arun@gmail.com",800000001,"Chennai"));
    	EntityDetails.users.add(new User("cust2","Rakesh","123", Role.CUSTOMER,"rakesh@gmail.com",800000002,"Madurai"));
    	EntityDetails.users.add(new User("cust3","Mouli","123", Role.CUSTOMER,"mouli@gmail.com",800000003,"Salem"));
    	EntityDetails.users.add(new User("cust4","Varsha","123", Role.CUSTOMER,"varsha@gmail.com",800000004,"Trichy"));
    	EntityDetails.users.add(new User("cust5","Disha","123", Role.CUSTOMER,"disha@gmail.com",800000005,"Erode"));
    	EntityDetails.users.add(new User("cust6","Karthik","123", Role.CUSTOMER,"karthik@gmail.com",800000006,"Chennai"));
    	EntityDetails.users.add(new User("cust7","Priya","123", Role.CUSTOMER,"priya@gmail.com",800000007,"Coimbatore"));
    	EntityDetails.users.add(new User("cust8","Sakthi","123", Role.CUSTOMER,"sakthi@gmail.com",800000008,"Madurai"));
    	EntityDetails.users.add(new User("cust9","Meena","123", Role.CUSTOMER,"meena@gmail.com",800000009,"Salem"));
    	EntityDetails.users.add(new User("cust10","Vikram","123", Role.CUSTOMER,"vikram@gmail.com",800000010,"Trichy"));
    	
    	EntityDetails.categories.add(new WasteCategory("W1","Plastic"));
    	EntityDetails.categories.add(new WasteCategory("W2","Organic"));
    	EntityDetails.categories.add(new WasteCategory("W3","E-Waste"));
    	EntityDetails.categories.add(new WasteCategory("W4","Metal"));
    	EntityDetails.categories.add(new WasteCategory("W5","Glass"));

    	EntityDetails.collections.add(new WasteCollection("C1","cust1","Plastic", LocalDate.now().minusDays(1), Status.COMPLETED));
    	EntityDetails.collections.add(new WasteCollection("C2","cust2","Organic", LocalDate.now().minusDays(2), Status.COMPLETED));
    	EntityDetails.collections.add(new WasteCollection("C3","cust3","E-Waste", LocalDate.now().minusDays(3), Status.IN_PROGRESS));
    	EntityDetails.collections.add(new WasteCollection("C4","cust4","Plastic", LocalDate.now(), Status.REQUESTED));
    	EntityDetails.collections.add(new WasteCollection("C5","cust5","Metal", LocalDate.now().minusDays(1), Status.COMPLETED));
    	EntityDetails.collections.add(new WasteCollection("C6","cust6","Glass", LocalDate.now().minusDays(5), Status.IN_PROGRESS));
    	EntityDetails.collections.add(new WasteCollection("C7","cust7","Organic", LocalDate.now().minusDays(1), Status.REQUESTED));
    	EntityDetails.collections.add(new WasteCollection("C8","cust8","Plastic", LocalDate.now(), Status.IN_PROGRESS));
    	EntityDetails.collections.add(new WasteCollection("C9","cust9","E-Waste", LocalDate.now().minusDays(2), Status.COMPLETED));
    	EntityDetails.collections.add(new WasteCollection("C10","cust10","Metal", LocalDate.now(), Status.REQUESTED));
    }

    static void registerUser() {
        System.out.print("Enter UserID: "); 
        String id=sc.next();
        System.out.print("Enter UserName: "); 
        String name=sc.next();
        System.out.print("Enter Password: "); 
        String pass=sc.next();
        System.out.print("Enter Role (ADMIN/STAFF/CUSTOMER): "); 
        Role role=Role.valueOf(sc.next().toUpperCase());
        System.out.print("Enter Email: "); 
        String email=sc.next();
        System.out.print("Enter Phone: "); 
        long phone=sc.nextLong();
        sc.nextLine();
        System.out.print("Enter Address: "); 
        String address=sc.nextLine();
        User user = new User(id,name,pass,role,email,phone,address);
        EntityDetails.users.add(user);
        System.out.println("Registered Successfully!");
    }

    static void loginUser() {
        System.out.print("Enter Username: "); String uname=sc.next();
        System.out.print("Enter Password: "); String pass=sc.next();
        User u = new UserService().login(uname,pass);
        if(u==null) 
        { 
        	System.out.println("Invalid Credentials"); 
        	return; 
        }
        switch(u.getRole()) {
            case ADMIN: 
            	  adminMenu(); 
            	  break;
            case STAFF: 
            	  staffMenu(); 
            	  break;
            case CUSTOMER: 
            	customerMenu(u); 
            	break;
        }
    }

    static void adminMenu() {
        AdminService admin = new AdminService();
        while(true){
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Customers");
            System.out.println("2. View All Staff");
            System.out.println("3. View All Waste Collections");
            System.out.println("4. Filter Collections by Waste Type");
            System.out.println("5. Filter Collections by Customer");
            System.out.println("6. Filter Collections by Date");
            System.out.println("7. Filter Collections by Period (Date Range)");
            System.out.println("8. Add New Waste Category");
            System.out.println("9. Update Waste Category");
            System.out.println("10. Delete Waste Category");
            System.out.println("11. View All Categories");
            System.out.println("12. Logout\n");
            int ch;
            try {
                ch = sc.nextInt();
            } catch (Exception e) {
                sc.nextLine(); 
                System.out.println("Please enter a valid number!");
                continue;
            }
            sc.nextLine(); 
            switch(ch){
                case 1: 
                	admin.viewAllCustomers(); 
                	break;
                case 2: 
                	admin.viewAllStaff(); 
                	break;
                case 3: 
                	admin.viewAllCollections(); 
                	break;
                case 4:
                    System.out.print("Enter Waste Type (Plastic/Organic/E-Waste): ");
                    String type = sc.nextLine();
                    admin.filterByWasteType(type);
                    break;
                case 5:
                    System.out.print("Enter Customer ID: ");
                    String custId = sc.nextLine();
                    admin.filterByCustomer(custId);
                    break;
                case 6:
                    System.out.print("Enter Date (yyyy-mm-dd): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    admin.filterByDate(date);
                    break;
                case 7:
                    System.out.print("Enter Start Date (yyyy-mm-dd): ");
                    LocalDate start = LocalDate.parse(sc.nextLine());
                    System.out.print("Enter End Date (yyyy-mm-dd): ");
                    LocalDate end = LocalDate.parse(sc.nextLine());
                    admin.filterByPeriod(start,end);
                    break;
                case 8:
                    System.out.print("Enter New Category ID: ");
                    String newCatId = sc.nextLine();
                    System.out.print("Enter New Category Name: ");
                    String newCatName = sc.nextLine();
                    admin.addCategory(newCatId,newCatName);
                    break;
                case 9:
                    System.out.print("Enter Category ID to Update: ");
                    String updId = sc.nextLine();
                    System.out.print("Enter New Category Name: ");
                    String updName = sc.nextLine();
                    admin.updateCategory(updId, updName);
                    break;
                case 10:
                    System.out.print("Enter Category ID to Delete: ");
                    String delId = sc.nextLine();
                    admin.deleteCategory(delId);
                    break;
                case 11:
                    admin.viewAllCategories();
                    break;
                case 12:
                    System.out.println("\nYou have successfully logged out. Returning to main menu...\n");
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1-12.");
            }
        }
    }

    static void staffMenu() {
        StaffService staff = new StaffService();
        while(true){
            System.out.println("\n--- STAFF MENU ---");
            System.out.println("1. View All Customers");
            System.out.println("2. Register Collection");
            System.out.println("3. Update Collection Status");
            System.out.println("4. Close Collection");
            System.out.println("5. Logout\n");
            int ch=sc.nextInt();
            switch(ch){
                case 1: 
                	staff.viewAllCustomers(); 
                	break;
                case 2: 
                    System.out.print("Customer ID: "); 
                    String cid=sc.next();
                    System.out.print("Waste Type: "); 
                    String type=sc.next();
                    staff.registerCollection(cid,type); 
                    break;
                case 3:
                    System.out.print("Collection ID: "); 
                    String coid=sc.next();
                    System.out.print("Status (REQUESTED/IN_PROGRESS/COMPLETED): "); 
                    Status st=Status.valueOf(sc.next().toUpperCase());
                    staff.updateStatus(coid, st); 
                    break;
                case 4:
                    System.out.print("Collection ID: "); 
                    staff.closeCollection(sc.next()); 
                    break;
                case 5: 
                	System.out.println("\nYou have successfully logged out. Returning to main menu...\n");
                	return;
            }
        }
    }

    static void customerMenu(User u) {
        CustomerService cust = new CustomerService();
        while(true){
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Request Waste Pickup");
            System.out.println("4. Track Pickup Status");
            System.out.println("5. View Collection History");
            System.out.println("6. Logout\n");
            int ch=sc.nextInt();
            switch(ch){
                case 1: 
                	cust.viewProfile(u); break;
                case 2:
                    System.out.print("Enter new Email: ");
                    String email = sc.next();
                    System.out.print("Enter new Phone: ");
                    long phone = sc.nextLong();
                    sc.nextLine();                     
                    System.out.print("Enter new Address: ");
                    String address = sc.nextLine();                    
                    cust.editProfile(u, email, phone, address);
                    break;
                case 3:
                    System.out.print("Waste Type: "); 
                    cust.requestPickup(u.getId(), sc.next()); 
                    break;
                case 4: 
                	cust.trackStatus(u.getId()); 
                	break;
                case 5: 
                	cust.viewHistory(u.getId()); 
                	break;
                case 6: 
                	System.out.println("Exiting the Waste Management System. Have a nice day!");
                	System.exit(0);
                	return;
            }
        }
    }
}