package com.example.finaltest.Chat;

import com.example.finaltest.Category.Category;
import com.example.finaltest.Category.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    public String responseWhenMoreResponse(String question) {
        String chatResponse;

        if (question.length() < 100) {
            chatResponse = "Please be more correct with your question";
        } else {
            chatResponse = "Please ask your question with other words";
        }
        return chatResponse;
    }

    public String askGpt(int categoryId, String question, Model model) {
        Optional<Category> optionalCategory = categoryRepository.findById(categoryId);

        if (optionalCategory.isPresent()) {
            String chatResponse = "";

            Category category = optionalCategory.get();
            String categoryName = category.getName();

            List<Chat> chat = chatRepository.findByQuestionKeyWordsAndOneCategory(categoryName, question);

            if (chat.isEmpty()) {
                List<Chat> chatSearchedAllCategories = chatRepository.findByQuestionKeyWordsInAllCategories(question);
                if (chatSearchedAllCategories.isEmpty()) {
                    if (categoryName.equalsIgnoreCase("sport")) {
                        chatResponse = "We do not have this information, please search at https://dsport.bg";
                    } else if (categoryName.equalsIgnoreCase("art")) {
                        List<String> allKeyWordsForCategoryArt = chatRepository.allKeyWordsForCategoryArt();
                        chatResponse = "Please rephrase your question by trying to include any of the following words: " + allKeyWordsForCategoryArt;
                    }
                } else {
                    String responseSearchedAllCategories = chatSearchedAllCategories.get(0).getResponse();
                    chatResponse = "I guess that the response is: " + responseSearchedAllCategories;
                }

            } else if (chat.size() > 1) {
                chatResponse = responseWhenMoreResponse(question);
            } else {
                String response = chat.get(0).getResponse();
                chatResponse = "The response is: " + response;
            }

            model.addAttribute("chatResponse", chatResponse);
            return "chat/response";

        } else {
            model.addAttribute("categoryNotFound", "the category you entered was not found !");
            return "redirect:/chat/ask";

        }
    }

    public String teach(Model model) {
        model.addAttribute("chat", new Chat());
        model.addAttribute("allCategories", categoryRepository.findAll());
        return "chat/teach";
    }

    public String teachSubmit(Chat chat, RedirectAttributes redirectAttributes, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("allCategories", categoryRepository.findAll());
            return "chat/teach";
        } else {
            chatRepository.save(chat);
            redirectAttributes.addFlashAttribute("addedSuccessfully", "You taught ludorieGPT successfully !");
            return "redirect:/";
        }
    }

    public String askForm(Model model) {
        model.addAttribute("allCategories", categoryRepository.findAll());
        return "chat/ask-form";
    }
}
