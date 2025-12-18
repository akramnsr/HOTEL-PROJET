package org.example.reservationservice.repositories;

import org.example.reservationservice.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Trouver toutes les réservations d'un client
    List<Reservation> findByClient_IdClient(Long clientId);

    // Trouver les réservations par statut
    List<Reservation> findByStatut(String statut);

    // Trouver les réservations d'un hôtel
    List<Reservation> findByHotelId(Long hotelId);

    // Trouver les réservations d'une chambre
    List<Reservation> findByChambreId(Long chambreId);
}