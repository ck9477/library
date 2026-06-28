package com.example.demo.service.Mapper;

import com.example.demo.dto.CommentDTO;
import com.example.demo.model.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface CommentMapper {
   @Mapping(source="users.id",target="id")
    @Mapping(source="book.id",target="bookid")
    CommentDTO todo(Comment c);

    Comment toComment(CommentDTO commentDTO);

    List<CommentDTO> toDtos(List<Comment> comments);
}
