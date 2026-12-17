package com.trading.mcp.operations.dto;

import java.time.Instant;
import java.math.BigDecimal;
import java.util.UUID;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;   
import lombok.NoArgsConstructor;

import com.trading.mcp.operations.model.OrderSide;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor 
public class OperationDto {
    @NotNull
    private UUID id;
    @NotBlank
    private String symbol;
    @NotNull
    private OrderSide side;
    @NotNull
    @Positive
    private BigDecimal quantity;
    @NotNull
    @Positive
    private BigDecimal price;
    @NotNull
    private Instant timestamp;

}