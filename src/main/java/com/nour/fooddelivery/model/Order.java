package com.nour.fooddelivery.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

//order class will map to a database table
// entity tells spring that this class willl map to a table in database
@Entity
// table name in database is orders
@Table(name= "orders")
// generates all getters and setters
@Data
// generate empty constructor for jpa for sql operations
@NoArgsConstructor
public class Order {
//    id is primary key in table
    @Id
//    increment id automatically  when inserating new orders jpa takes care of insertion
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customerName;
    private String restaurantName;
    private String items;
    private Double totalPrice;
//    tells jpa to store enum as a String
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
//    tracks when order was created and last updated
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
