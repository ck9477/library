package com.example.demo.service.Repository;

import com.example.demo.dto.LendDTO;
import com.example.demo.model.Comment;
import com.example.demo.model.Lend;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LendRepository extends JpaRepository<Lend,Long> {



//    List<Lend> getLendbyUsersId(long id);

    List<Lend> getLendByUsersId(Long usersId);
}


