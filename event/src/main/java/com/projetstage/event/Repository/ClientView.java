package com.projetstage.event.Repository;

import com.projetstage.event.Model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientView extends JpaRepository<Client, Long> {
    @Query("select client from Client client where client.email like :x and client.password like :y")
    public Client login(@Param("x") String email, @Param("y") String password);
}
