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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ShopServiceTest {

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
    @DisplayName("should return all articles")
    void shouldReturnAllArticles() {
        List<Article> articles = Arrays.asList(article);

        when(articleRepository.findAll()).thenReturn(articles);

        List<Article> result = shopService.getAllArticles();

        assertEquals(1, result.size());
        verify(articleRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("should return articles by page")
    void shouldReturnArticlesByPage() {
        Page<Article> page = new PageImpl<>(List.of(article));

        when(articleRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<Article> result = shopService.getAllArticlesByPage(0,5);

        assertEquals(1, result.getTotalElements());
        verify(articleRepository).findAll(any(Pageable.class));
    }

    @Test
    @DisplayName("should return article by id")
    void shouldReturnArticleById() {
        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));

        Article result = shopService.getArticleById(1L);

        assertThat(result).isNotNull();
        assertEquals("PC", result.getDescription());
    }

    @Test
    @DisplayName("should return null null when article is not found")
    void shouldReturnNullWhenArticleIsNotFound() {
        when(articleRepository.findById(1L)).thenReturn(Optional.empty());

        Article result = shopService.getArticleById(1L);
        assertThat(result).isNull();
    }

    @Test
    @DisplayName("should save an article")
    void shouldSaveArticle() {
        when(articleRepository.save(article)).thenReturn(article);

        Article result = shopService.saveArticle(article);

        assertThat(result).isNotNull();
        assertEquals(article.getDescription(), result.getDescription());

        verify(articleRepository).save(article);
    }
}