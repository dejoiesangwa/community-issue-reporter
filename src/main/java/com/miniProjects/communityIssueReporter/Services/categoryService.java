package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyExists;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class categoryService {
    private final categoryRepository categoryRepository;

    public categoryService(categoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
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

    public List<category> getAllIssues() {
        return categoryRepository.findAll();
    }
}
