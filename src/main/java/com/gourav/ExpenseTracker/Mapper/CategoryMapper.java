package com.gourav.ExpenseTracker.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.gourav.ExpenseTracker.Domain.Dtos.CreateCategoryRequest;
import com.gourav.ExpenseTracker.Domain.Dtos.CategoryDto;
import com.gourav.ExpenseTracker.Domain.Entity.Category;

@Mapper(componentModel="spring", unmappedTargetPolicy= ReportingPolicy.IGNORE)
public interface CategoryMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);
    CategoryDto toDto(Category category);
    Category  toEntity(CreateCategoryRequest createCategoryRequest);    
}
