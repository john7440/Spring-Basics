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
    @DisplayName("getAllArticles() - should return all articles")
    void getAllArticles_ShouldReturnAllArticles() {
        List<Article> articles = Arrays.asList(article);

        when(articleRepository.findAll()).thenReturn(articles);

        List<Article> result = shopService.getAllArticles();

        assertEquals(1, result.size());
        verify(articleRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAllArticlesByPage() - should return articles by page")
    void getAllArticlesByPage_ShouldReturnArticlesByPage() {
        Page<Article> page = new PageImpl<>(List.of(article));

        when(articleRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<Article> result = shopService.getAllArticlesByPage(0,5);

        assertEquals(1, result.getTotalElements());
        verify(articleRepository).findAll(any(Pageable.class));
    }

    @Test
    @DisplayName("getArticleById() - should return article by id if found")
    void getArticleById_ShouldReturnArticleById() {
        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));

        Article result = shopService.getArticleById(1L);

        assertThat(result).isNotNull();
        assertEquals("PC", result.getDescription());
    }

    @Test
    @DisplayName("getArticleById() - should return null null when article is not found")
    void getArticleById_ShouldReturnNullWhenArticleIsNotFound() {
        when(articleRepository.findById(1L)).thenReturn(Optional.empty());

        Article result = shopService.getArticleById(1L);
        assertThat(result).isNull();
    }

    @Test
    @DisplayName("saveArticle() - should save an article when found")
    void saveArticle_ShouldSaveArticle() {
        when(articleRepository.save(article)).thenReturn(article);

        Article result = shopService.saveArticle(article);

        assertThat(result).isNotNull();
        assertEquals(article.getDescription(), result.getDescription());

        verify(articleRepository).save(article);
    }

    @Test
    @DisplayName("deleteArticleById() - should delete an article if id is provided")
    void deleteArticleById_ShouldDeleteArticle() {
        when(articleRepository.existsById(1L)).thenReturn(true);

        boolean result =  shopService.deleteArticleById(1L);

        assertThat(result).isTrue();
        verify(articleRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteArticleById() - should not delete if the article not exists")
    void deleteArticleById_ShouldNotDeleteArticleIfNotExists() {
        when(articleRepository.existsById(1L)).thenReturn(false);

        boolean result =  shopService.deleteArticleById(1L);

        assertThat(result).isFalse();
        verify(articleRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("getArticlesByCategory() - should return articles by category")
    void getArticlesByCategory_ShouldReturnArticlesByCategory() {
        List<Article> articles = Arrays.asList(article);

        when(articleRepository.findByCategoryId(1L)).thenReturn(articles);

        List<Article> result = shopService.getArticlesByCategory(1L);

        assertEquals(1, result.size());
        verify(articleRepository).findByCategoryId(1L);
    }

    //---------------------tests for categories-----------------------------

    @Test
    @DisplayName("getAllCategories() - should return all categories")
    void getAllCategories_ShouldReturnAllCategories() {
        List<Category> categories = Arrays.asList(category);
        when(categoryRepository.findAll()).thenReturn(categories);

        List<Category> result = shopService.getAllCategories();

        assertEquals(1, result.size());
        verify(categoryRepository).findAll();
    }

    @Test
    @DisplayName("getCategoryById() - should return category by id")
    void getCategoryById_ShouldReturnCategoryById() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        Category result = shopService.getCategoryById(1L);

        assertThat(result).isNotNull();
        assertEquals("Informatique", result.getName());
    }

    @Test
    @DisplayName("getCategoryById() - should return null when category not found")
    void getCategoryById_shouldReturnNullWhenCategoryNotFound() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        Category result = shopService.getCategoryById(1L);

        assertThat(result).isNull();
    }

    @Test
    @DisplayName("saveCategory() - should save category")
    void saveCategory_shouldSaveCategory() {
        when(categoryRepository.save(category)).thenReturn(category);

        Category result = shopService.saveCategory(category);

        assertThat(result).isNotNull();
        assertEquals("Informatique", result.getName());

        verify(categoryRepository).save(category);
    }

    @Test
    @DisplayName("deleteCategory() - should delete category")
    void deleteCategory_shouldDeleteCategory() {
        when(categoryRepository.existsById(1L)).thenReturn(true);

        boolean result = shopService.deleteCategoryById(1L);

        assertThat(result).isTrue();
        verify(categoryRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteCategoryById() - should delete delete category if not exists")
    void shouldNotDeleteCategoryIfNotExists() {
        when(categoryRepository.existsById(1L)).thenReturn(false);

        boolean result = shopService.deleteCategoryById(1L);

        assertThat(result).isFalse();
        verify(categoryRepository, never()).deleteById(anyLong());
    }
}