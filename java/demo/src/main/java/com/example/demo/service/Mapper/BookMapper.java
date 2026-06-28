package com.example.demo.service.Mapper;

import com.example.demo.dto.BookDTO;
import com.example.demo.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface BookMapper {
    @Mapping(source="category.name",target="CategoryName")
    BookDTO todo(Book b);
    Book toBook(BookDTO bookDTO);

    List<BookDTO> toBookDto(List<Book> books);

}
