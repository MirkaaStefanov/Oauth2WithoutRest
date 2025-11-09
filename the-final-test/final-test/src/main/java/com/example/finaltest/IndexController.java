package com.example.finaltest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class IndexController {

    @GetMapping("/")
    public String allActivitiesHome(Model model, @ModelAttribute("addedSuccessfully")String message){
        model.addAttribute("addedSuccessfully", message);
        return "index";
    }


}
