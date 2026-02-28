package com.waste.service;

import com.waste.entity.*;
import com.waste.repository.EntityDetails;
import java.time.LocalDate;

public class StaffService {

    public void viewAllCustomers() 
    {
        EntityDetails.users.stream()
                .filter(u -> u.getRole() == Role.CUSTOMER)
                .forEach(System.out::println);
    }
    public void registerCollection(String customerId, String wasteType) 
    {
        String collectionId = "COL" + (EntityDetails.collections.size() + 1);
        EntityDetails.collections.add(new WasteCollection(collectionId, customerId, wasteType,LocalDate.now(), Status.REQUESTED));
        System.out.println("Collection registered: " + collectionId);
    }
    public void updateStatus(String collectionId, Status status) 
    {
        for (WasteCollection wc : EntityDetails.collections) 
        {
            if (wc.getCollectionId().equals(collectionId)) 
            {
                wc.setStatus(status);
                System.out.println("Status updated: " + status);
                return;
            }
        }
        System.out.println("Collection ID not found");
    }
    public void closeCollection(String collectionId) 
    {
        updateStatus(collectionId, Status.COMPLETED);
    }
}