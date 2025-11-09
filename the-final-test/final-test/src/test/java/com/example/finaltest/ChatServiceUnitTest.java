package com.example.finaltest;

import com.example.finaltest.Category.CategoryRepository;
import com.example.finaltest.Chat.ChatRepository;
import com.example.finaltest.Chat.ChatService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

@ExtendWith(MockitoExtension.class)
public class ChatServiceUnitTest {

    @InjectMocks
    ChatService chatService;

    @Mock
    private ChatRepository chatRepository;
    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private Model model;

    @Test
    void testAskGptWhenQuestionIsSportAndExist(){

    }

    @Test
    void testResponseWhenMoreResponseWhenQuestionSizeIsBiggerThen100() {
        String question = "smallerThan100";
        String response= chatService.responseWhenMoreResponse(question);

    }
}
