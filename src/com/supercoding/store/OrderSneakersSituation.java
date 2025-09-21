package com.supercoding.store;

import java.util.ArrayList;
import java.util.List;

public class OrderSneakersSituation {

    public static void main(String[] args){
        // 변수 변경 가능
        // Customer 의 잔액, DeliveryManager 매상, Staff 매상은 모두 10만원 시작 입니다.

        boolean isCustomerLikeDelivery = false; // 고객의 배송 주문 선호 여부

        String nikeSneakersFeature = "안정감"; // 안정감 | 편안함 | 가벼움 등 신발 특징
        long nikeSneakersPrice = 50_000;
        boolean havingNikeSneakersInStore = false; // 매장 Nike sneakers 재고 여부

        int daysForDeliver = 3;
        int costForDeliver = 15_000;

        // 객체 생성
        List<Sneakers> sneakersList = new ArrayList<>();
        sneakersList.add(new Sneakers("Nike", nikeSneakersFeature, nikeSneakersPrice, havingNikeSneakersInStore));

        Customer customer = new Customer(100_000L, isCustomerLikeDelivery);
        DeliveryManager deliveryManager = new DeliveryManager(daysForDeliver, costForDeliver);
        Staff staff = new Staff("ABC 마트", sneakersList, deliveryManager);


        // 시나리오 프로세스
        Sneakers salesItem = customer.askNikeSneakers(staff);
        boolean canOrder = customer.orderSneakers(salesItem.getPrice());
        if (!canOrder) {
            return;
        }

        havingNikeSneakersInStore = staff.checkingStock(salesItem);
        if (havingNikeSneakersInStore) {
            customer.paySneakersPrice(staff, salesItem);
            return;
        }

        if(!customer.isCustomerLikeDelivery()) {
            customer.sayGoodbye();
            return;
        }

        customer.requestDelivery(staff, salesItem);
    }
}