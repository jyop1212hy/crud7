package com.crud7;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByIdAndDeletedAtIsNull(Long userId);

    Page<User> findByDeletedAtIsNull(PageRequest pageRequest);
}
