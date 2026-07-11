package com.infobyte.library.repository;

import com.infobyte.library.model.Reservation;
import com.infobyte.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUser(User user);
    List<Reservation> findByStatus(String status);
}
