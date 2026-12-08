package com.mftplus.correspondence.controller;


import com.mftplus.correspondence.service.LetterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/letters")
public class LetterController {

    private final LetterService letterService;

    public LetterController(LetterService letterService) {
        this.letterService = letterService;
    }

    @GetMapping
    public String find(Model model){
        model.addAttribute("letters", letterService.findAll());
        return "index";
    }

    @PostMapping
    public String create(Model model){
        return "index";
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
