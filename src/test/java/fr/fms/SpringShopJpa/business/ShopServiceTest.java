package fr.fms.SpringShopJpa.business;

import fr.fms.business.ShopService;
import fr.fms.dao.ArticleRepository;
import fr.fms.dao.CategoryRepository;
import fr.fms.entities.Article;
import fr.fms.entities.Category;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class ShopServiceTest {

    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private ArticleRepository articleRepository;
    @InjectMocks
    private ShopService shopService;

    private Category category;
    private Article article;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("Informatique");

        article = new Article();
        article.setId(1L);
        article.setDescription("PC");
        article.setPrice(999.99);
        article.setCategory(category);
    }

    //---------------------------- tests for articles--------------------
    @Test
    @DisplayName("should returns all articles")
    void shouldReturnAllArticles() {
        List<Article> articles = Arrays.asList(article);

        when(articleRepository.findAll()).thenReturn(articles);

        List<Article> result = shopService.getAllArticles();

        assertEquals(1, result.size());
        verify(articleRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("should returns articles by page")
    void shouldReturnArticlesByPage() {
        Page<Article> page = new PageImpl<>(List.of(article));

        when(articleRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<Article> result = shopService.getAllArticlesByPage(0,5);

        assertEquals(1, result.getTotalElements());
        verify(articleRepository).findAll(any(Pageable.class));
    }

}