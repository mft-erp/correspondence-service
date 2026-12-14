package com.mftplus.correspondence.controller;


import com.mftplus.correspondence.model.LetterCategory;
import com.mftplus.correspondence.service.LetterCategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/letter-category")
public class LetterCategoryControllerThymleaf {
    private final LetterCategoryService letterCategoryService;

    public LetterCategoryControllerThymleaf(LetterCategoryService letterCategoryService) {
        this.letterCategoryService = letterCategoryService;
    }


    @GetMapping
    public String find(Model model){
        model.addAttribute("letterCategories", letterCategoryService.findAll());
        return "correspondence/letter-category";
    }

    @GetMapping("/new")
    public String add(Model model){
        model.addAttribute("letterCategory", new LetterCategory());
        return "correspondence/create-letter-category";
    }

    @PostMapping
    public String create(@ModelAttribute("letterCategory") LetterCategory letterCategory) {
        letterCategoryService.create(letterCategory);
        return "redirect:/letter-category";
    }

    @PutMapping
    public String update(){
        return "index";
    }

    @DeleteMapping
    public String delete(){
        return "index";
    }
}
