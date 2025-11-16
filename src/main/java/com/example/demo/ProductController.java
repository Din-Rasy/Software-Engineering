package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/")
    public String getTemplate(Model model) {
        List<Product> products = new ArrayList<Product>();
        products.add(new Product("Naruto 1"));
        products.add(new Product("Naruto 2"));

        model.addAttribute("product_name", "naruto toy");
        model.addAttribute("products", products);

        return "product";
    }

    @GetMapping("/redirectTodo")
    public String getMethodName(Model model) {
        return "redirect:/todo";
    }

    @GetMapping("/todo")
    public String getTodo(Model model) {
        return "todo/todos";
    }
}
