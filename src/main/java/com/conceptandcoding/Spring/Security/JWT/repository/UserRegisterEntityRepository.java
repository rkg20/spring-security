package com.conceptandcoding.Spring.Security.JWT.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.conceptandcoding.Spring.Security.JWT.entity.UserRegisterEntity;
import java.util.Optional;


public interface UserRegisterEntityRepository extends JpaRepository<UserRegisterEntity,Long>  {

    /*~~(class org.openrewrite.java.tree.J$Erroneous cannot be cast to class org.openrewrite.java.tree.J$Assignment (org.openrewrite.java.tree.J$Erroneous and org.openrewrite.java.tree.J$Assignment are in unnamed module of loader 'app'))~~>*/@Query("SELECT u FROM UserRegisterEntity u WHERE u.username = :username")
    Optional<UserRegisterEntity> findByUsername(String username);
    
}
