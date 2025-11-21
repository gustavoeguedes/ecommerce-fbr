package guedes.gustavo.ecommerce_fbr.controller.dto;

import guedes.gustavo.ecommerce_fbr.entities.TagEntity;

public record TagResposeDto(Long tagId,
                            String name) {
    public static TagResposeDto fromEntity(TagEntity tagEntity) {
        return new TagResposeDto(
                tagEntity.getTagId(),
                tagEntity.getName()
        );
    }
}
