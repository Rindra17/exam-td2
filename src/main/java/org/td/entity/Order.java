package org.td.entity;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

public class Order {
    private Integer id;
    private String reference;
    private Instant creationDatetime;
    private List<DishOrder> dishOrders;
    private RestaurantTable table;
    private Instant seatDatetime;
    private Instant leaveDatetime;

    public Order(Integer id, String reference, Instant creationDatetime, List<DishOrder> dishOrders) {
        this.id = id;
        this.reference = reference;
        this.creationDatetime = creationDatetime;
        this.dishOrders = dishOrders;
    }
    public Order() {
    }

    public Order(Integer id, String reference, Instant creationDatetime, RestaurantTable table, Instant seatDatetime) {
        this.id = id;
        this.reference = reference;
        this.creationDatetime = creationDatetime;
        this.table = table;
        this.seatDatetime = seatDatetime;
    }

    public Order(Integer id, String reference, Instant creationDatetime, List<DishOrder> dishOrders, RestaurantTable table, Instant seatDatetime, Instant leaveDatetime) {
        this.id = id;
        this.reference = reference;
        this.creationDatetime = creationDatetime;
        this.dishOrders = dishOrders;
        this.table = table;
        this.seatDatetime = seatDatetime;
        this.leaveDatetime = leaveDatetime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Instant getCreationDatetime() {
        return creationDatetime;
    }

    public void setCreationDatetime(Instant creationDatetime) {
        this.creationDatetime = creationDatetime;
    }

    public List<DishOrder> getDishOrders() {
        return dishOrders;
    }

    public void setDishOrders(List<DishOrder> dishOrders) {
        this.dishOrders = dishOrders;
    }

    public RestaurantTable getTable() {
        return table;
    }

    public void setTable(RestaurantTable table) {
        this.table = table;
    }

    public Instant getSeatDatetime() {
        return seatDatetime;
    }

    public void setSeatDatetime(Instant seatDatetime) {
        this.seatDatetime = seatDatetime;
    }

    public Instant getLeaveDatetime() {
        return leaveDatetime;
    }

    public void setLeaveDatetime(Instant leaveDatetime) {
        this.leaveDatetime = leaveDatetime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id) && Objects.equals(reference, order.reference) && Objects.equals(creationDatetime, order.creationDatetime) && Objects.equals(dishOrders, order.dishOrders) && Objects.equals(table, order.table) && Objects.equals(seatDatetime, order.seatDatetime) && Objects.equals(leaveDatetime, order.leaveDatetime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, creationDatetime, dishOrders, table, seatDatetime, leaveDatetime);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", creationDatetime=" + creationDatetime +
                ", dishOrders=" + dishOrders +
                ", table=" + table +
                ", seatDatetime=" + seatDatetime +
                ", leaveDatetime=" + leaveDatetime +
                '}';
    }

    /* Amount calcul */
    public Double getTotalAmountWithoutVAT(){
        double totalAmount = 0;
        for (DishOrder dishOrder : dishOrders) {
            totalAmount += dishOrder.getDish().getPrice() * dishOrder.getQuantity();
        }
        return totalAmount;
    }

    public Double getTotalAmountWithVAT(){
        return getTotalAmountWithoutVAT() + (getTotalAmountWithoutVAT() * 0.2);
    }
}
