package com.pluralsight;

public class Asset {
    protected String description, dateAcquired;
    protected double originalCost;

    public Asset(String description, String dateAcquired, double originalCost) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = cost;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateAcquired() {
        return dateAcquired;
    }

    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public double getCost() {
        return originalCost;
    }

    public void setCost(double cost) {
        this.originalCost = cost;
    }
    public double getValue(){
        return originalCost;
    }
}
