package com.projetstage.event.Repository;

import com.projetstage.event.Model.Space;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpaceView extends JpaRepository<Space,Long> {
}
