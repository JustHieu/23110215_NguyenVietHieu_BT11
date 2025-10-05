package vn.iostar.springsecurity.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/products/new")
    public String newProduct() { return "new_product"; }

    @GetMapping("/products/edit")
    public String editProduct() { return "edit_product"; }
}
