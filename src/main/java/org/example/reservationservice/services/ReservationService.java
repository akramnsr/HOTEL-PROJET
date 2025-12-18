package org.example.reservationservice.services;

import org.example.reservationservice.client.ChambreDto;
import org.example.reservationservice.client.HotelFeignClient;
import org.example.reservationservice.entities.Client;
import org.example.reservationservice.entities.Reservation;
import org.example.reservationservice.repositories.ClientRepository;
import org.example.reservationservice.repositories.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private HotelFeignClient hotelFeignClient;

    // Créer une réservation
    public Reservation createReservation(Long clientId, Long hotelId, Long chambreId,
                                         LocalDate dateDebut, LocalDate dateFin) {

        // 1. Vérifier que le client existe
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + clientId));

        // 2. Appeler hotel-service pour récupérer les infos de la chambre
        ChambreDto chambre = hotelFeignClient.getChambre(chambreId);

        if (chambre == null) {
            throw new RuntimeException("Chambre not found with id: " + chambreId);
        }

        // 3. Calculer le montant (nombre de nuits * prix de la chambre)
        long nombreNuits = ChronoUnit.DAYS.between(dateDebut, dateFin);
        double montant = nombreNuits * chambre.getPrix();

        // 4. Créer la réservation
        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setHotelId(hotelId);
        reservation.setChambreId(chambreId);
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut("CONFIRMEE");
        reservation.setMontant(montant);

        return reservationRepository.save(reservation);
    }

    // Récupérer toutes les réservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Récupérer une réservation par ID
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
    }

    // Récupérer les réservations d'un client
    public List<Reservation> getReservationsByClient(Long clientId) {
        return reservationRepository.findByClient_IdClient(clientId);
    }

    // Annuler une réservation
    public void cancelReservation(Long id) {
        Reservation reservation = getReservationById(id);
        reservation.setStatut("ANNULEE");
        reservationRepository.save(reservation);
    }

    // Mettre à jour le statut
    public Reservation updateStatus(Long id, String status) {
        Reservation reservation = getReservationById(id);
        reservation.setStatut(status);
        return reservationRepository.save(reservation);
    }
}