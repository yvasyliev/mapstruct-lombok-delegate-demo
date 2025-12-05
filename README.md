# MapStruct Lombok Delegate Demo

This is a MCVE (Minimal, Complete, and Verifiable Example) demonstrating a bug when using MapStruct with Lombok's
`@Delegate` annotation.

## TL;DR

```java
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
```

## Quickstart

1. Clone this repository
   ```shell
   git clone https://github.com/yvasyliev/mapstruct-lombok-delegate-demo.git
   ```
2. Navigate to the project directory and build the project using Gradle Wrapper:
   ```shell
   ./gradlew build
   ```
