package com.addison.global.repositories;

import com.addison.global.entities.UserId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserIdRepository extends JpaRepository<UserId, String> {
}
