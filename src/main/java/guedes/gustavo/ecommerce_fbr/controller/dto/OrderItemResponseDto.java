package guedes.gustavo.ecommerce_fbr.controller.dto;

import guedes.gustavo.ecommerce_fbr.entities.OrderItemEntity;

import java.math.BigDecimal;

public record OrderItemResponseDto(BigDecimal salePrice,
                                   Integer quantity,
                                   ProductResponseDto product) {
    public static OrderItemResponseDto fromEntity(OrderItemEntity orderItemEntity) {
        return new OrderItemResponseDto(
                orderItemEntity.getSalePrice(),
                orderItemEntity.getQuantity(),
                ProductResponseDto.fromEntity(orderItemEntity.getId().getProduct())

        );
    }
}
