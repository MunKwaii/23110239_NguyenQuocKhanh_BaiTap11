package vn.iostar.controller;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductPageController {

    @Data
    public static class ProductForm {
        private Long id;
        @NotBlank(message = "Name must be not empty")
        private String title;
        @DecimalMin(value = "0.0", inclusive = true, message = "Price must be not negative")
        private Double price;
        @Min(value = 0, message = "Quantity must be not negative ")
        private Integer quantity;
        private String desc;
        private String imageUrl;
    }
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("product") ProductForm form) {
        return "redirect:/";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        return "redirect:/";
    }

    @GetMapping("/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new ProductForm());
        return "new_product"; // templates/new_product.html
    }

    @PostMapping
    public String create(@ModelAttribute("product") ProductForm form) {
        return "redirect:/";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        ProductForm p = new ProductForm();
        p.setId(id);
        p.setTitle("Sản phẩm #" + id);
        p.setPrice(199000.0);
        p.setQuantity(5);
        p.setDesc("Mô tả ngắn...");
        p.setImageUrl("https://example.com/img.png");
        model.addAttribute("product", p);
        return "edit_product";
    }


}