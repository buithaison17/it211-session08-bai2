package com.example.bai2.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TicketDTO {
    @NotBlank(message = "Mã số chuyến bay không được để trống")
    private String flightNumber;
    @NotBlank(message = "Tên hành khách không được để trống")
    private String passengerName;
}
