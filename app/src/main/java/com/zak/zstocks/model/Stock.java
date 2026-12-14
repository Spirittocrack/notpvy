// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.zak.zstocks.model;

public class Stock {

    private String name;
    private int price;

    public Stock(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
