package io.github.yvasyliev.mapstruct;

import io.github.yvasyliev.mapstruct.mapper.EntityMapper;
import io.github.yvasyliev.mapstruct.model.EntityDTO;
import org.mapstruct.factory.Mappers;

public class Main {
    public static void main(String[] args) {
        var entityDTO = new EntityDTO("Original Entity Name");
        var entityMapper = Mappers.getMapper(EntityMapper.class);
        var entity = entityMapper.map(entityDTO);

        System.out.println("Original EntityDTO: " + entityDTO);
        System.out.println("Mapped Entity: " + entity);
    }
}