package com.projetstage.event.Repository;

import com.projetstage.event.Model.Client;
import com.projetstage.event.Model.Gerant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GerantView extends JpaRepository<Gerant,Long> {
    @Query("select gerant from Gerant gerant where gerant.email like :x and gerant.password like :y")
    public Gerant login(@Param("x") String email, @Param("y") String password);
}
