package com.example.rowerytest.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BikeSummaryDemo {
    public static void main(String[] args) {
        List<BikeSummaryDto> bikes = List.of(
        new BikeSummaryDto(1l, new BigDecimal("20.00")),
        new BikeSummaryDto(2l, new BigDecimal("30.00")),
        new BikeSummaryDto(3l, new BigDecimal("40.00")));

       List<BikeSummaryDto> filteredBikes = filterByMaxPrice(bikes, new BigDecimal("30.00"));

        System.out.println("List have: " + filteredBikes.size() + " bikes");
        for(int i = 0; i < filteredBikes.size(); i++){
            System.out.println("bikeId-" + filteredBikes.get(i).getId() + ":" + filteredBikes.get(i).getPricePerHour()+ " zl");
        }
    }



    public static List<BikeSummaryDto> filterByMaxPrice(List<BikeSummaryDto> bikes, BigDecimal LimitPrice){

            List<BikeSummaryDto> filteredBikes = new ArrayList<>();

            for (BikeSummaryDto bike : bikes) {
                if(bike.getPricePerHour().compareTo(LimitPrice) <= 0 ){
                    filteredBikes.add(bike);
                }
            }
            return filteredBikes;
        }
    }