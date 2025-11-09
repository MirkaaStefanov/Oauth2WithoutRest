package com.example.finaltest.Chat;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends CrudRepository<Chat, Integer> {
    @Query("SELECT c FROM Chat c JOIN c.category ctg WHERE ctg.name = :categoryName AND c.questionKeyWords LIKE %:questionKeyWords%")
    List<Chat> findByQuestionKeyWordsAndOneCategory(@Param("categoryName") String categoryName, @Param("questionKeyWords") String questionKeyWords);

    @Query("SELECT c FROM Chat c WHERE c.questionKeyWords LIKE %:questionKeyWords%")
    List<Chat> findByQuestionKeyWordsInAllCategories(@Param("questionKeyWords") String questionKeyWords);
    @Query("SELECT c.questionKeyWords FROM Chat c WHERE c.category.name = 'Art'")
    List<String> allKeyWordsForCategoryArt();
}
