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

    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer(@PathVariable String id, @RequestBody Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                customers.set(i, customer);
                return new ApiResponse("Customer updated successfully");
            }
        }

        return new ApiResponse("Customer with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCustomer(@PathVariable String id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                customers.remove(i);
                return new ApiResponse("Customer deleted successfully");
            }
        }

        return new ApiResponse("Customer with that id not found");
    }

    @PutMapping("/deposit/{id}/{money}")
    public ApiResponse depositMoney(@PathVariable String id, @PathVariable double money) {
        if (money <= 0) {
            return new ApiResponse("Deposit money should be above 0");
        }

        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                customer.setBalance(customer.getBalance() + money);
                return new ApiResponse("Deposited " + money + " successfully");
            }
        }

        return new ApiResponse("Customer with that id not found");
    }

    @PutMapping("/withdraw/{id}/{money}")
    public ApiResponse withdrawMoney(@PathVariable String id, @PathVariable double money) {
        if (money <= 0) {
            return new ApiResponse("Withdrawal money should be above 0");
        }

        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                if (money > customer.getBalance()) {
                    return new ApiResponse("Insufficient funds");
                }

                customer.setBalance(customer.getBalance() - money);
                return new ApiResponse("Withdrew " + money + " successfully");
            }
        }

        return new ApiResponse("Customer with that id not found");
    }
}
