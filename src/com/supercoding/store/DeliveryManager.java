package com.supercoding.store;

public class DeliveryManager {
    private DeliveryInfo deliveryInfo;
    private Sneakers deliberyItem;
    private long salesCache;

    public DeliveryManager(int daysForDeliver, int costForDeliver) {
        deliveryInfo = new DeliveryInfo(daysForDeliver, costForDeliver);
    }

    public Sneakers getDeliberyItem() {
        return deliberyItem;
    }

    public void setDeliberyItem(Sneakers deliberyItem) {
        this.deliberyItem = deliberyItem;
    }

    public long getSalesCache() {
        return salesCache;
    }

    public void setSalesCache(long salesCache) {
        this.salesCache = salesCache;
    }

    public DeliveryInfo getDeliveryInfo(Sneakers salesItem) {
        deliberyItem = salesItem;
        String comment = String.format("배송 담당자: 배송 기간은 %d일이고, 배송비는 %d원입니다.", deliveryInfo.getDaysForDeliver(), deliveryInfo.getCostForDeliver());
        System.out.println(comment);
        return deliveryInfo;
    }

    public void requestDelivery(DeliveryPackage deliveryPackage, Customer customer) {
        System.out.println("배송 담당자: 고객님, 택배 왔습니다.");
        customer.setPackage(deliveryPackage, this);
    }

    public void payDeliveryCost(long cost) {
        salesCache += cost;
        System.out.printf("배송 담당자: 배송비 %d원을 결제하셨습니다.%n", cost);
    }
}
