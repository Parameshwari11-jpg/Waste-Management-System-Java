package com.waste.service;

import com.waste.entity.*;
import com.waste.repository.EntityDetails;
import java.time.LocalDate;

public class CustomerService {

    public void viewProfile(User user) 
    { 
    	System.out.println(user); 
    }
    public void editProfile(User user, String email, long phone, String address) 
    {
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        System.out.println("Profile updated");
    }
    public void requestPickup(String customerId, String wasteType) 
    {
        String collectionId = "COL" + (EntityDetails.collections.size() + 1);
        EntityDetails.collections.add(
                new WasteCollection(collectionId, customerId, wasteType, LocalDate.now(), Status.REQUESTED));
        System.out.println("Pickup requested: " + collectionId);
    }
    public void trackStatus(String customerId) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getCustomerId().equals(customerId))
                .forEach(System.out::println);
    }
    public void viewHistory(String customerId) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getCustomerId().equals(customerId) && c.getStatus() == Status.COMPLETED)
                .forEach(System.out::println);
    }
    public void viewActiveRequests(String customerId) 
    {
        EntityDetails.collections.stream()
                .filter(c -> c.getCustomerId().equals(customerId) && c.getStatus() != Status.COMPLETED)
                .forEach(System.out::println);
    }
}