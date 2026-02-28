package com.waste.entity;

import java.time.LocalDate;

public class WasteCollection {
    private String collectionId;
    private String customerId;
    private String wasteType;
    private LocalDate requestDate;
    private Status status;
    public WasteCollection(String collectionId, String customerId, String wasteType,
                           LocalDate requestDate, Status status) {
        this.collectionId = collectionId;
        this.customerId = customerId;
        this.wasteType = wasteType;
        this.requestDate = requestDate;
        this.status = status;
    }
	public String getCollectionId() {
		return collectionId;
	}
	public void setCollectionId(String collectionId) {
		this.collectionId = collectionId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getWasteType() {
		return wasteType;
	}
	public void setWasteType(String wasteType) {
		this.wasteType = wasteType;
	}
	public LocalDate getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(LocalDate requestDate) {
		this.requestDate = requestDate;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "WasteCollection [collectionId=" + collectionId + ", customerId=" + customerId + ", wasteType="
				+ wasteType + ", requestDate=" + requestDate + ", status=" + status + "]";
	}
}