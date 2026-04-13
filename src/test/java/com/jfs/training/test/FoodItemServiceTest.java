package com.jfs.training.test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import com.jfs.training.Application;
import com.jfs.training.bean.FoodItemBean;
import com.jfs.training.services.FoodItemServiceImpl;

/*
 * Following annotation is used to tell that Spring is used to run the tests.
 */
@ExtendWith(SpringExtension.class)

/*
 * Loads the complete Spring Boot application context.
 * Context will be cached and reused for all test cases.
 */
@SpringBootTest(classes = Application.class)

/*
 * Each test case runs inside a transaction.
 * By default, the transaction will be rolled back after test execution.
 */
@Transactional
public class FoodItemServiceTest {

    /* Autowired Service Under Test (SUT) */
    @Autowired
    private FoodItemServiceImpl foodItemServiceImpl;

    /**
     * To-Do Test Case 1:
     * Verify that a new food item can be added successfully.
     *
     * TODO:
     * -- Create a FoodItemBean object
     * -- Populate all mandatory fields
     * -- Invoke addFoodItem() method
     * -- Assert that no exception is thrown
     */
    @Test
    public void testAddFoodItem() {
        FoodItemBean fib = new FoodItemBean();
        fib.setId(1L);
        fib.setName("Pizza");
        fib.setCategory("Snacks");
        fib.setPrice(10.99);
        fib.setAvailable(true);

        Assertions.assertDoesNotThrow(() -> foodItemServiceImpl.addFoodItem(fib));

    }

    /**
     * To-Do Test Case 2:
     * Verify that fetching all food items returns a non-null list.
     *
     * TODO:
     * -- Invoke getAllFoodItems() method
     * -- Assert that the returned list is not null
     */
    @Test
    public void testGetAllFoodItems() throws Exception {
        List<FoodItemBean> listFoodItemBean = foodItemServiceImpl.getAllFoodItems();

        Assertions.assertNotNull(listFoodItemBean);
    }

    /**
     * To-Do Test Case 3:
     * Verify add and fetch flow together.
     *
     * TODO:
     * -- Add a new food item
     * -- Fetch all food items
     * -- Assert that the newly added food item exists in the list
     */
    @Test
    public void testAddAndFetchFoodItems() throws Exception {

        // TODO: Create and add FoodItemBean
        FoodItemBean fib = new FoodItemBean();
        fib.setName("Pizza");
        fib.setCategory("Snacks");
        fib.setPrice(10.99);
        fib.setAvailable(true);

        Assertions.assertDoesNotThrow(() -> foodItemServiceImpl.addFoodItem(fib));

        // TODO: Fetch all food items
        List<FoodItemBean> listFoodItemBeans = foodItemServiceImpl.getAllFoodItems();
        Assertions.assertNotNull(listFoodItemBeans);

        // TODO: Assert added item is present in the list
        Assertions.assertTrue(listFoodItemBeans.contains(fib));
    }
}