package fr.fms.SpringShopJpa.business;

import fr.fms.business.ShopService;
import fr.fms.dao.ArticleRepository;
import fr.fms.dao.CategoryRepository;
import fr.fms.entities.Article;
import fr.fms.entities.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
}
