package com.example.cupcakeapp.UIClass;

public class Order {

    private String OrderId;
    private  String CupcakeId;
    private  int Quantity;
    private  int Total;

    public Order (){}

    public Order (String orderId,String cupcakeId,int quantity, int total){
        OrderId=orderId;
        CupcakeId=cupcakeId;
        Quantity=quantity;
        Total=total;
    }

    public String getOrderId() {
        return OrderId;
    }

    public void setOrderId(String orderId) {
        OrderId = orderId;

    }

    public String getCupcakeId() {
        return CupcakeId;
    }

    public void setCupcakeId(String cupcakeId) {
        CupcakeId = cupcakeId;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }

    public int getTotal() {
        return Total;
    }

    public void setTotal(int total) {
        Total = total;
    }
}
