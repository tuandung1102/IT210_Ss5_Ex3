package com.example.ex3_ss5.controller;

import com.example.ex3_ss5.model.Dish;
import com.example.ex3_ss5.service.IDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ex3")
public class DishController {

    @Autowired
    private IDishService dishService;

    @GetMapping("/list")
    public String list(Model model) {

        model.addAttribute("dishes", dishService.findAll());
        return "list-dish";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable int id, Model model, RedirectAttributes ra) {
        Dish dish = dishService.findById(id);

        if (dish == null) {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/ex3/list";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Dish dish) {

        dishService.update(dish);
        return "redirect:/ex3/list";
    }
}