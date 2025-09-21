package com.supercoding.store;

public class Customer {
    private long cache;
    private boolean isCustomerLikeDelivery;
    private String currentEmotion;

    public Customer(long cache, boolean isCustomerLikeDelivery) {
        this.cache = cache;
        this.isCustomerLikeDelivery = isCustomerLikeDelivery;
        this.currentEmotion = "무감정 상태입니다.";
    }

    public long getCache() {
        return cache;
    }

    public void setCache(long cache) {
        this.cache = cache;
    }

    public boolean isCustomerLikeDelivery() {
        return isCustomerLikeDelivery;
    }

    public void setCustomerLikeDelivery(boolean customerLikeDelivery) {
        isCustomerLikeDelivery = customerLikeDelivery;
    }

    public Sneakers askNikeSneakers(Staff staff) {
        System.out.println("고객: Nike 운동화에 대해 알려주세요");
        return staff.sayNikeSneakersInfo("Nike");
    }

    public boolean orderSneakers(long price) {
        if (price > cache) {
            sayGoodbye();
            return false;
        }
        return true;
    }

    public void paySneakersPrice(Staff staff, Sneakers sneakers) {
        cache -= sneakers.getPrice();
        System.out.printf("고객: 신발 가격으로 %d원 드립니다.%n", sneakers.getPrice());
        Sneakers purchasedSneakers = staff.buySneakers(sneakers);
        if(purchasedSneakers != null) {
            wearingSneakers(purchasedSneakers);
        }
    }

    private void wearingSneakers(Sneakers purchasedSneakers) {
        System.out.println("고객: 구매한 nike 운동화를 신어봅니다.");
        System.out.printf("고객: 이 운동화는 %s이(가) 좋습니다%n", purchasedSneakers.getFeature());
        currentEmotion = "기분이 좋아졌습니다.";
        System.out.printf("고객: %s%n", currentEmotion);
    }

    public void requestDelivery(Staff staff, Sneakers sneakers) {
        System.out.printf("고객: 신발 가격으로 %d원 드립니다.%n", sneakers.getPrice());
        cache -= sneakers.getPrice();
        DeliveryInfo deliveryInfo = staff.checkDeliverySneakers(sneakers);

        if (deliveryInfo == null) {
            return;
        }

        if (deliveryInfo.getCostForDeliver() > cache) {
            System.out.println("고객: 돈이 부족하네요. 환불 부탁드려요.");
            long refund = staff.requestRefund(sneakers.getPrice());
            System.out.printf("고객: %d원을 받았습니다.%n", refund);
            cache += refund;
            sayGoodbye();
            return;
        }

        System.out.println("고객: 그러면 배달 주문으로 해주세요.");
        staff.requestDelivery(sneakers, this);
    }

    public void sayGoodbye() {
        System.out.println("고객: 다음에 올게요");
    }

    public void setPackage(DeliveryPackage deliveryPackage, DeliveryManager deliveryManager) {
        System.out.printf("고객: 택배비 %d원 드립니다.%n", deliveryPackage.getDeliveryCost());
        cache -= deliveryPackage.getDeliveryCost();
        deliveryManager.payDeliveryCost(deliveryPackage.getDeliveryCost());
        wearingSneakers(deliveryPackage.getSneakers());
    }
}

