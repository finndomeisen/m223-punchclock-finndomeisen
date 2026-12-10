package ch.zli.m223.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ch.zli.m223.model.Category;
import ch.zli.m223.repository.CategoryRepository;

@ApplicationScoped
public class CategoryService {

    @Inject
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
      return categoryRepository.listAll();
    }

    @Transactional
    public Category createCategory(Category category) {
      categoryRepository.persist(category);
      return category;
    }

    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    @Transactional
    public void updateCategory(Long id, Category updatedCategory) {
        Category existing = categoryRepository.findById(id);
        if (existing != null) {
          existing.setTitle(updatedCategory.getTitle());
      }
    }

}
