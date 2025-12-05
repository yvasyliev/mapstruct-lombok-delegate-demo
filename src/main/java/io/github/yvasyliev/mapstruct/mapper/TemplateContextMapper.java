package io.github.yvasyliev.mapstruct.mapper;

import io.github.yvasyliev.mapstruct.model.EntityDTO;
import io.github.yvasyliev.mapstruct.model.TemplateContext;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface TemplateContextMapper {
    @Mapping(target = "template", constant = "processed_%s")
    @Mapping(target = "args", source = "name")
    TemplateContext map(EntityDTO entityDTO);

    default Object[] map(String name) {
        return new Object[]{name};
    }
}
