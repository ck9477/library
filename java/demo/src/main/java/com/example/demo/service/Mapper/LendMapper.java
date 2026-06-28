package com.example.demo.service.Mapper;

import com.example.demo.dto.LendDTO;
import com.example.demo.model.Lend;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface LendMapper {

//    @Mapping(source="users.name",target="userName")
    @Mapping(source="book.title",target="bookName")
    @Mapping(source = "users.id",target = "userId")
    LendDTO todo(Lend l);

    Lend toLend(LendMapper lendMapper);

    List<LendDTO> LendToDTO(List<Lend> lendbyUsersId);
}
