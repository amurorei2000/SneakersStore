package com.supercoding.store;

public class DeliveryPackage {
    Sneakers sneakers;
    Customer customer;
    long deliveryCost;

    public DeliveryPackage(Sneakers sneakers, Customer customer, long deliveryCost) {
        this.sneakers = sneakers;
        this.customer = customer;
        this.deliveryCost = deliveryCost;
    }

    public Sneakers getSneakers() {
        return sneakers;
    }

    public void setSneakers(Sneakers sneakers) {
        this.sneakers = sneakers;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public long getDeliveryCost() {
        return deliveryCost;
    }

    public void setDeliveryCost(long deliveryCost) {
        this.deliveryCost = deliveryCost;
    }
}
