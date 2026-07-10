package com.nour.fooddelivery.repository;
import com.nour.fooddelivery.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// orderrepository responsible for talking to database by manipulating orders table
// id, customerName, restaurantName, items, totalPrice, status, createdAt, updatedAt
// JpaRepository class gives access to sql method such as save(order), findById(orderId), findAll(), deleteById(orderId),
// count(), existsbyId(id)

// marks this as a Spring component
// tells spring to manage it and make it available for injection elsewhere

//    Make it a databse component
    @Repository
    public interface OrderRepository extends JpaRepository<Order, Long> {
//        spring automatically generated sql query from the method name
//    find orders associated with the  name of customer; parameter
        List<Order> findByCustomerName(String customerName);
    }

