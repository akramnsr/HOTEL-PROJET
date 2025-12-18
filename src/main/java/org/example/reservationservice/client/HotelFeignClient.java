package org.example.reservationservice.client;

import org.example.reservationservice.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "hotel-service",
        url = "http://localhost:8081",
        configuration = FeignClientConfig.class  // ← AJOUT
)
public interface HotelFeignClient {

    @GetMapping("/chambres/{id}")
    ChambreDto getChambre(@PathVariable("id") Long id);
}