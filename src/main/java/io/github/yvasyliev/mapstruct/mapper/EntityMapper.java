package io.github.yvasyliev.mapstruct.mapper;

import io.github.yvasyliev.mapstruct.model.Entity;
import io.github.yvasyliev.mapstruct.model.EntityDTO;
import io.github.yvasyliev.mapstruct.service.ExplicitDelegatingTemplateProcessor;
import io.github.yvasyliev.mapstruct.service.LombokDelegatingTemplateProcessor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(uses = {
        ExplicitDelegatingTemplateProcessor.class,
        LombokDelegatingTemplateProcessor.class,
        TemplateContextMapper.class
})
public interface EntityMapper {

    @Mapping(target = "name", source = ".", qualifiedByName = ExplicitDelegatingTemplateProcessor.NAME) // <-- COMPILES
//    @Mapping(target = "name", source = ".", qualifiedByName = LombokDelegatingTemplateProcessor.NAME) // <-- DOES NOT COMPILE
    Entity map(EntityDTO entityDTO);
}
