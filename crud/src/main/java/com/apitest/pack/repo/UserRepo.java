package com.apitest.pack.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.apitest.pack.model.User;
public interface UserRepo extends JpaRepository<User,Long> {

}
