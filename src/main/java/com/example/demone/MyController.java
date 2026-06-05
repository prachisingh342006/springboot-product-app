package com.example.demone;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class MyController {

    @Autowired
    ProductService service;

    // Display page and all products
    @GetMapping("/show")
    public String showData(Model model) {

        List<Product> products = service.showData();

        model.addAttribute("products", products);

        return "index";
    }

    // Save product from form
    @PostMapping("/add")
    public String add(Product p, Model model) {

        service.saveMyData(p);

        model.addAttribute(
                "message",
                "Product Added Successfully");

        List<Product> products = service.showData();

        model.addAttribute("products", products);

        return "index";
    }
}