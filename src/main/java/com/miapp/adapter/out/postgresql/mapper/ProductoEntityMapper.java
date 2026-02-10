package com.miapp.adapter.out.postgresql.mapper;

import com.miapp.adapter.out.postgresql.entity.ProductoEntity;
import com.miapp.domain.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "cdi")
public interface ProductoEntityMapper {

    ProductoEntityMapper INSTANCE = Mappers.getMapper(ProductoEntityMapper.class);

    Producto toDomain(ProductoEntity entity);

    ProductoEntity toEntity(Producto domain);

    void updateEntity(Producto domain, @MappingTarget ProductoEntity entity);
}
