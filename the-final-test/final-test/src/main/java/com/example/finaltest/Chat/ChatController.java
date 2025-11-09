package com.example.finaltest.Chat;

import com.example.finaltest.Category.Category;
import com.example.finaltest.Category.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/chat")
public class ChatController {
    @Autowired
    private ChatService chatService;

    @GetMapping("/teach")
    public String teach(Model model) {
       return chatService.teach(model);
    }

    @PostMapping("/teach")
    public String teachSubmit(@Valid @ModelAttribute Chat chat, RedirectAttributes redirectAttributes, BindingResult bindingResult, Model model) {
       return chatService.teachSubmit(chat, redirectAttributes, bindingResult, model);
    }

    @GetMapping("/ask-question")
    public String askForm(Model model) {
        return chatService.askForm(model);
    }

    @GetMapping("/ask")
    public String askGpt(@RequestParam("category") int categoryId, @RequestParam("question") String question, Model model) {
        return chatService.askGpt(categoryId, question, model);
    }


}
