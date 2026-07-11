package com.infobyte.library.service;

import com.infobyte.library.model.Book;
import com.infobyte.library.model.Reservation;
import com.infobyte.library.model.User;
import com.infobyte.library.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public void reserveBook(User user, Book book) {
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setReservationDate(LocalDate.now());
        reservation.setStatus("PENDING");
        reservationRepository.save(reservation);
    }

    public List<Reservation> getReservationsByUser(User user) {
        return reservationRepository.findByUser(user);
    }
    
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
