package me.basel.bankmanagementsystem.Controller;

import me.basel.bankmanagementsystem.Api.ApiResponse;
import me.basel.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final List<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public List<Customer> getAllCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer) {
        if (customers.isEmpty()) {
            return new ApiResponse("Customers list is empty");
        }

        if (index < 0 || index > customers.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (customers.size() - 1));
        }

        customers.set(index, customer);
        return new ApiResponse("Customer updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index) {
        if (customers.isEmpty()) {
            return new ApiResponse("Customers list is empty");
        }

        if (index < 0 || index > customers.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (customers.size() - 1));
        }

        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PutMapping("/deposit/{index}/{money}")
    public ApiResponse depositMoney(@PathVariable int index, @PathVariable double money) {
        if (customers.isEmpty()) {
            return new ApiResponse("Customers list is empty");
        }

        if (index < 0 || index > customers.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (customers.size() - 1));
        }

        if (money <= 0) {
            return new ApiResponse("Deposit money should be above 0");
        }

        Customer customer = customers.get(index);
        customer.setBalance(customer.getBalance() + money);
        return new ApiResponse("Deposited " + money + " successfully");
    }

    @PutMapping("/withdraw/{index}/{money}")
    public ApiResponse withdrawMoney(@PathVariable int index, @PathVariable double money) {
        if (customers.isEmpty()) {
            return new ApiResponse("Customers list is empty");
        }

        if (index < 0 || index > customers.size() - 1) {
            return new ApiResponse("Index must be between 0 and " + (customers.size() - 1));
        }

        if (money <= 0) {
            return new ApiResponse("Withdrawal money should be above 0");
        }

        Customer customer = customers.get(index);

        if (money > customer.getBalance()) {
            return new ApiResponse("Insufficient funds");
        }

        customer.setBalance(customer.getBalance() - money);
        return new ApiResponse("Withdrew " + money + " successfully");
    }
}
