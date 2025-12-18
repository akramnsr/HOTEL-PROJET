package org.example.reservationservice.client;

public class ChambreDto {

    private Long id;
    private String type;
    private double prix;
    private boolean disponible;
    private Long hotelId;

    // Constructeurs
    public ChambreDto() {
    }

    public ChambreDto(Long id, String type, double prix, boolean disponible, Long hotelId) {
        this.id = id;
        this.type = type;
        this.prix = prix;
        this.disponible = disponible;
        this.hotelId = hotelId;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }
}