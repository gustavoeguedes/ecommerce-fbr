package guedes.gustavo.ecommerce_fbr.controller.dto;

import guedes.gustavo.ecommerce_fbr.entities.ProductEntity;
import guedes.gustavo.ecommerce_fbr.entities.TagEntity;

import java.util.List;

public record ProductResponseDto(Long productId,
                                 String productName,
                                 List<TagResposeDto> tags) {
    public static ProductResponseDto fromEntity(ProductEntity product) {
        return new ProductResponseDto(
                product.getProductId(),
                product.getProductName(),
                getTags(product.getTags())
        );
    }

    private static List<TagResposeDto> getTags(List<TagEntity> tags) {
        return tags.stream()
                .map(TagResposeDto::fromEntity)
                .toList();
    }
}
