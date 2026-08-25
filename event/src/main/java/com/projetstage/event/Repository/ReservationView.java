package com.projetstage.event.Repository;

import com.projetstage.event.Model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationView extends JpaRepository<Reservation,Long> {
}
