package com.efarmkart.app.repository.adminRepo;

import java.lang.foreign.Linker.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.efarmkart.app.model.adminModel.AdminUser;

@Repository
public interface AdminUserRepo extends JpaRepository<AdminUser, Long> {
	Optional<AdminUser> findByUsername(String username);
}
