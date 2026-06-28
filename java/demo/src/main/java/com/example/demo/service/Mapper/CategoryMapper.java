package com.example.demo.service.Mapper;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface CategoryMapper {
    CategoryDTO todo(Category c);
    Category toCategory(CategoryDTO categoryDTO);
}
