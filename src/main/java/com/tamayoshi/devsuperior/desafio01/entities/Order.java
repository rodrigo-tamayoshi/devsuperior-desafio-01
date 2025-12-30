package com.tamayoshi.devsuperior.desafio01.entities;

public class Order {

    private int code;
    private double basic;
    private double discount;

    public Order(double basic, int code, double discount) {
        this.basic = basic;
        this.code = code;
        this.discount = discount;
    }

    public double getBasic() {
        return basic;
    }

    public void setBasic(double basic) {
        this.basic = basic;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
