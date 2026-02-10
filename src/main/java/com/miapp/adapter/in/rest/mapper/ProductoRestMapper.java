package com.miapp.adapter.in.rest.mapper;

import com.miapp.adapter.in.rest.generated.dto.ProductoPageResponse;
import com.miapp.adapter.in.rest.generated.dto.ProductoResponse;
import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "cdi")
public interface ProductoRestMapper {

    ProductoResponse toResponse(Producto producto);

    List<ProductoResponse> toResponseList(List<Producto> productos);

    @Mapping(target = "content", source = "content")
    @Mapping(target = "page", source = "page")
    @Mapping(target = "size", source = "size")
    @Mapping(target = "totalElements", source = "totalElements")
    @Mapping(target = "totalPages", source = "totalPages")
    ProductoPageResponse toPageResponse(Page<Producto> page);
}
