package org.example.reservationservice.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class CreateReservationRequest {

    @NotNull(message = "Client ID is required")
    private Long clientId;

    @NotNull(message = "Hotel ID is required")
    private Long hotelId;

    @NotNull(message = "Chambre ID is required")
    private Long chambreId;

    @NotNull(message = "Date debut is required")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin is required")
    private LocalDate dateFin;

    // Constructeurs
    public CreateReservationRequest() {
    }

    public CreateReservationRequest(Long clientId, Long hotelId, Long chambreId,
                                    LocalDate dateDebut, LocalDate dateFin) {
        this.clientId = clientId;
        this.hotelId = hotelId;
        this.chambreId = chambreId;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    // Getters et Setters
    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public Long getChambreId() {
        return chambreId;
    }

    public void setChambreId(Long chambreId) {
        this.chambreId = chambreId;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }
}