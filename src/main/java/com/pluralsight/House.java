package com.pluralsight;

public class House extends Asset {
    private String address;
    private int condition, squareFoot, lotSize;

    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }
    @Override
    public double getValue(){
        double pricePerSqFoot;

        if(condition == 1){
            pricePerSqFoot = 180.00;
        }else if (condition == 2){
            pricePerSqFoot = 130.00;
        }else if (condition == 3) {
            pricePerSqFoot = 90.00;
        } else {
            pricePerSqFoot = 80.00;
        }

        return (pricePerSqFoot * this.squareFoot) + (0.25 * this.lotSize);
    }
}
