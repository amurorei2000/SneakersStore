package com.supercoding.store;

import java.util.List;
import java.util.Optional;

public class Staff {
    private String storeName;
    private long salesCache;
    private DeliveryManager deliveryManager;
    private List<Sneakers> sneakersData;
    private long deliveryCost;

    public Staff(String storeName, List<Sneakers> hasSneakers, DeliveryManager deliveryManager) {
        this.storeName = storeName;
        this.sneakersData = hasSneakers;
        this.deliveryManager =deliveryManager;
        this.salesCache = 0L;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public List<Sneakers> getSneakersData() {
        return sneakersData;
    }

    public void setSneakersData(List<Sneakers> sneakersData) {
        this.sneakersData = sneakersData;
    }

    public Sneakers sayNikeSneakersInfo(String brandName) {
        Optional<Sneakers> sneakers = sneakersData.stream()
                .filter(item -> item.getBrand().equals(brandName))
                .findFirst();

        if (sneakers.isPresent()) {
            Sneakers foundSneakers = sneakers.get();

            System.out.printf("점원: 이 운동화는 %s이라는 특징이 있고, 가격은 %d원입니다.%n", foundSneakers.getFeature(), foundSneakers.getPrice());

            return foundSneakers;
        } else {
            System.out.println("점원: 저희 가게는 그 운동화를 판매하고 있지 않습니다.");
            return null;
        }
    }

    public boolean checkingStock(Sneakers sneakers) {
        if (sneakers.isHavingStock()) {
            System.out.println("점원: 다행히도 재고가 있습니다. 바로 구매하시겠습니까?");
            return true;
        }

        System.out.println("점원: 현재 저희 매장에 재고가 없습니다. 택배로 배송해드려도 될까요?");
        return false;
    }

    private Sneakers calculatePrice(Sneakers sneakers) {
        Optional<Sneakers> foundSneakers = sneakersData.stream()
                .filter(item -> item.getBrand().equals(sneakers.getBrand()))
                .findFirst();

        if (foundSneakers.isPresent()) {
            Sneakers salesSneakers = foundSneakers.get();
            System.out.printf("점원: %d원을 결제하셨습니다.%n", salesSneakers.getPrice());
            salesCache += salesSneakers.getPrice();
            return salesSneakers;
        }
        return null;
    }

    public Sneakers buySneakers(Sneakers sneakers) {
        Sneakers salesSneakers = calculatePrice(sneakers);
        if (salesSneakers != null) {
            salesSneakers.setHavingStock(false);
            System.out.println("점원: 구매하신 신발을 드립니다.");
        }
        return salesSneakers;
    }

    public DeliveryInfo checkDeliverySneakers(Sneakers sneakers) {
        Sneakers salesSneakers = calculatePrice(sneakers);
        if (salesSneakers != null) {
            System.out.println("점원: 택배 배송 정보를 배송 담당자에게 문의하겠습니다.");
            DeliveryInfo deliveryInfo = deliveryManager.getDeliveryInfo(salesSneakers);

            System.out.printf("점원: 고객님, 배송 기간은 %d일이고, 배송비는 %d원입니다.%n", deliveryInfo.getDaysForDeliver(), deliveryInfo.getCostForDeliver());
            deliveryCost = deliveryInfo.getCostForDeliver();

            return deliveryInfo;
        }
        return null;
    }

    public long requestRefund(long price) {
        System.out.printf("점원: %d원을 환불해드리도록 하겠습니다.%n", price);
        salesCache -= price;
        return price;
    }

    public void requestDelivery(Sneakers sneakers, Customer customer) {
        System.out.printf("점원: %s 신발을 택배 패키지에 포장합니다.%n",  sneakers.getBrand());
        DeliveryPackage deliveryPackage = new DeliveryPackage(sneakers, customer, deliveryCost);

        System.out.println("점원: 배송 담당자에게 패키지와 고객 정보를 전달합니다.");
        deliveryManager.requestDelivery(deliveryPackage, customer);
    }
}
