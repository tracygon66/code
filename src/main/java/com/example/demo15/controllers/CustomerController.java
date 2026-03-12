package com.example.demo15.controllers;


import com.example.demo15.model.Customer;
import com.example.demo15.request.CreateCustomerRequest;
import com.example.demo15.service.ICustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collection;
import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/customers")
public class CustomerController {

    private final ICustomerService customerService;

    public CustomerController(ICustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public String showInformation(@PathVariable Long id, Model model) throws Exception {
        // Không cần try-catch nữa, nếu lỗi, GlobalExceptionHandler sẽ bắt lấy!
        Customer customer = customerService.findOne(id);
        model.addAttribute("customer", customer);
        return "customers/index";
    }
    @GetMapping("")
    public String index(Model model) throws Exception {
        List<Customer> customerList = customerService.findAll();
        System.out.printf(String.valueOf(customerList.size()));
        model.addAttribute("customers", customerList);
        return "customers/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("customer", new CreateCustomerRequest());
        return "customers/create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("customer") CreateCustomerRequest customer,
                       RedirectAttributes redirect) {
        System.out.printf(customer.getEmail());
        // Gọi service để lưu xuống database thông qua JPA
        Customer c = new Customer();
        c.setName(customer.getName());
        c.setAddress(customer.getAddress());
        c.setEmail(customer.getEmail());
        customerService.save(c);

        // Thêm thông báo thành công (tùy chọn)
        redirect.addFlashAttribute("success", "Save successed Customer!");

        // Redirect về danh sách để hiển thị dữ liệu mới
        return "redirect:/customers";
    }
    @GetMapping("/{id}/edit")
    public String update(@PathVariable int id, Model model) {
        model.addAttribute("customer", customerService.findById(id));
        return "customers/update";
    }
    @PostMapping("/update")
    public String update(@ModelAttribute("customer") CreateCustomerRequest customerRequest,
                         RedirectAttributes redirect) {
        // 1. Kiểm tra ID nhận được từ Form ẩn
        System.out.println("Update Customer with ID: " + customerRequest.getId());

        // 2. Ánh xạ dữ liệu sang Entity Customer
        Customer customer = new Customer();
        customer.setId((long) customerRequest.getId()); // Cực kỳ quan trọng để JPA thực hiện UPDATE
        customer.setName(customerRequest.getName());
        customer.setEmail(customerRequest.getEmail());
        customer.setAddress(customerRequest.getAddress());

        // 3. Lưu vào DB
        customerService.save(customer);

        redirect.addFlashAttribute("success", "Updated customer successfully!");
        return "redirect:/customers";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        customerService.remove(id);
        return "redirect:/customers";
    }
//    @PostMapping("/delete")
//    public String delete(Customer customer, RedirectAttributes redirect) {
//        customerService.remove(customer.getId());
//        redirect.addFlashAttribute("success", "Removed customer successfully!");
//        return "redirect:/customers";
//    }

    @GetMapping("/{id}/view")
    public String view(@PathVariable int id, Model model) {
        model.addAttribute("customer", customerService.findById(id));
        return "customers/view";
    }

    @GetMapping("{id}/transactions")
    public String showListTransactionOfCustomer(@PathVariable int id, Model model) {
        Optional<Customer> customer = customerService.findById(id);
        Collection<Object> transactions = customer.get().getTransactions();
        model.addAttribute("customer", customer);
        model.addAttribute("transaction", transactions);
        System.out.println(customer.get().getTransactions().size());
        return "customers/transactions/list";
    }
}
