package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyExists;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyInUse;
import com.miniProjects.communityIssueReporter.Exceptions.categoryDoesntExists;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class categoryService {
    private final categoryRepository categoryRepository;
    private final issueRepository issueRepository;

    public categoryService(categoryRepository categoryRepository,issueRepository issueRepository) {
        this.categoryRepository = categoryRepository;
        this.issueRepository = issueRepository;
    }

    public categoryCreationResponseDto create(categoryCreationRequestDto request) {

        if(categoryRepository.existsByTitle(request.title())){
            throw new categoryAlreadyExists("the category already exists");
        }
        category category = new category();
        category.setTitle(request.title());
        category.setDescription(request.description());
        category savedCategory = categoryRepository.save(category);
        return new categoryCreationResponseDto(
                savedCategory.getId(),
                savedCategory.getTitle(),
                savedCategory.getDescription()
        );
    }

    public List<category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void deleteById(long id) {
        category category = categoryRepository.findById(id)
                .orElseThrow(()-> new categoryDoesntExists("category not found"));
        if (issueRepository.existsByCategory_Id(id)) {
            throw new categoryAlreadyInUse(
                    "Cannot delete category because it has associated issues"
            );
        }

        categoryRepository.delete(category);
    }
}
