package com.supercoding.store;

public class DeliveryInfo {
    int daysForDeliver = 3;
    int costForDeliver = 15_000;

    public DeliveryInfo(int daysForDeliver, int costForDeliver) {
        this.daysForDeliver = daysForDeliver;
        this.costForDeliver = costForDeliver;
    }

    public int getDaysForDeliver() {
        return daysForDeliver;
    }

    public void setDaysForDeliver(int daysForDeliver) {
        this.daysForDeliver = daysForDeliver;
    }

    public int getCostForDeliver() {
        return costForDeliver;
    }

    public void setCostForDeliver(int costForDeliver) {
        this.costForDeliver = costForDeliver;
    }
}
