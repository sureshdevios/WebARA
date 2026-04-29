package com.example.ARACHATBOT.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.UserChatEntity;

@Repository
public interface UserChatRepository extends	JpaRepository<UserChatEntity, Integer>{

}
