package com.api.orderservice.dto;

public class OrderDto {

    private Integer id;
    private String productName;
    private double price;
    private Integer customerId;
    private Object customerDetails;

    public OrderDto() {
    }

    public OrderDto(Integer id, String productName, double price, Integer customerId, Object customerDetails) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.customerId = customerId;
        this.customerDetails = customerDetails;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }


    public Object getCustomerDetails() {
        return customerDetails;
    }

    public void setCustomerDetails(Object customerDetails) {
        this.customerDetails = customerDetails;
    }
}
