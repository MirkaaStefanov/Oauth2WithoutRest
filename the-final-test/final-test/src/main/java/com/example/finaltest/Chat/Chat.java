package com.example.finaltest.Chat;

import com.example.finaltest.Category.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;

@Entity
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    @NotEmpty
    private String questionKeyWords;
    @NotEmpty
    private String response;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getQuestionKeyWords() {
        return questionKeyWords;
    }

    public void setQuestionKeyWords(String questionKeyWords) {
        this.questionKeyWords = questionKeyWords;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
