package com.waste.service;

import com.waste.entity.*;
import com.waste.repository.EntityDetails;
import java.time.LocalDate;
import java.util.Iterator;

public class AdminService {

    public void viewAllCustomers() 
    {
        EntityDetails.users.stream()
                .filter(u -> u.getRole() == Role.CUSTOMER)
                .forEach(System.out::println);
    }
    public void viewAllStaff() 
    {
        EntityDetails.users.stream()
                .filter(u -> u.getRole() == Role.STAFF)
                .forEach(System.out::println);
    }
    public void viewAllCollections() 
    {
        EntityDetails.collections.forEach(System.out::println);
    }
    public void filterByWasteType(String type) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getWasteType().equalsIgnoreCase(type))
                .forEach(System.out::println);
    }
    public void filterByCustomer(String customerId) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getCustomerId().equalsIgnoreCase(customerId))
                .forEach(System.out::println);
    }
    public void filterByDate(LocalDate date) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getRequestDate().equals(date))
                .forEach(System.out::println);
    }
    public void filterByPeriod(LocalDate start, LocalDate end) {
        EntityDetails.collections.stream()
                .filter(c -> !c.getRequestDate().isBefore(start) && !c.getRequestDate().isAfter(end))
                .forEach(System.out::println);
    }
    public void addCategory(String id, String name) 
    {
        EntityDetails.categories.add(new WasteCategory(id, name));
        System.out.println("Category added: " + name);
    }
    public void updateCategory(String id, String newName) 
    {
        for (WasteCategory c : EntityDetails.categories) 
        {
            if (c.getCategoryId().equals(id)) 
            {
                c.setCategoryName(newName);
                System.out.println("Category updated: " + newName);
                return;
            }
        }
        System.out.println("Category ID not found");
    }
    public void deleteCategory(String id) 
    {
        Iterator<WasteCategory> it = EntityDetails.categories.iterator();
        while (it.hasNext()) 
        {
            WasteCategory c = it.next();
            if (c.getCategoryId().equals(id)) 
            {
                it.remove();
                System.out.println("Category deleted");
                return;
            }
        }
        System.out.println("Category ID not found");
    }
    public void viewAllCategories() 
    {
        EntityDetails.categories.forEach(System.out::println);
    }
}