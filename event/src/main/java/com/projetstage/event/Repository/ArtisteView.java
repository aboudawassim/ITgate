package com.projetstage.event.Repository;

import com.projetstage.event.Model.Artiste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtisteView extends JpaRepository<Artiste,Long> {
}
