package com.projetstage.event.Repository;

import com.projetstage.event.Model.Client;
import com.projetstage.event.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthView extends JpaRepository <User ,Long>  {
    @Query("select user from User user  where user.email like :x and user.password like :y")
    public User login(@Param("x") String email, @Param("y") String password);

}
