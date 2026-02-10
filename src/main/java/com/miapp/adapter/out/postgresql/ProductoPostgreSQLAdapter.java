package com.miapp.adapter.out.postgresql;

import com.miapp.adapter.out.postgresql.entity.ProductoEntity;
import com.miapp.adapter.out.postgresql.mapper.ProductoEntityMapper;
import com.miapp.domain.model.Page;
import com.miapp.domain.model.Producto;
import com.miapp.domain.port.out.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductoPostgreSQLAdapter implements ProductoRepository {

    @Inject
    EntityManager em;

    @Inject
    ProductoEntityMapper mapper;

    @Override
    public Producto guardar(Producto producto) {
        ProductoEntity entity = em.find(ProductoEntity.class, producto.getCodigo());

        if (entity != null) {
            mapper.updateEntity(producto, entity);
            em.merge(entity);
        } else {
            entity = mapper.toEntity(producto);
            em.persist(entity);
        }

        return mapper.toDomain(entity);
    }

    @Override
    public Optional<Producto> buscarPorCodigo(String codigo) {
        ProductoEntity entity = em.find(ProductoEntity.class, codigo);
        return Optional.ofNullable(entity).map(mapper::toDomain);
    }

    @Override
    public Page<Producto> listar(int page, int size, String nombre) {
        String whereClause = "";
        if (nombre != null && !nombre.isBlank()) {
            whereClause = " WHERE UPPER(p.nombre) LIKE UPPER(:nombre)";
        }

        String countSql = "SELECT COUNT(p) FROM ProductoEntity p" + whereClause;
        var countQuery = em.createQuery(countSql, Long.class);
        if (nombre != null && !nombre.isBlank()) {
            countQuery.setParameter("nombre", "%" + nombre + "%");
        }
        long total = countQuery.getSingleResult();

        String listSql = "FROM ProductoEntity p" + whereClause + " ORDER BY p.codigo ASC";
        var listQuery = em.createQuery(listSql, ProductoEntity.class);
        if (nombre != null && !nombre.isBlank()) {
            listQuery.setParameter("nombre", "%" + nombre + "%");
        }
        listQuery.setFirstResult(page * size);
        listQuery.setMaxResults(size);

        List<Producto> productos = listQuery.getResultList().stream()
                .map(mapper::toDomain)
                .toList();

        return new Page<>(productos, page, size, total);
    }

    @Override
    public void eliminar(String codigo) {
        ProductoEntity entity = em.find(ProductoEntity.class, codigo);
        if (entity != null) {
            em.remove(entity);
        }
    }

    @Override
    public String generarCodigo() {
        Object result = em.createNativeQuery("SELECT nextval('seq_producto')")
                .getSingleResult();
        return "P" + String.format("%02d", ((Number) result).longValue());
    }

    @Override
    public boolean existePorCodigo(String codigo) {
        Long count = em.createQuery(
                        "SELECT COUNT(p) FROM ProductoEntity p WHERE p.codigo = :codigo", Long.class)
                .setParameter("codigo", codigo)
                .getSingleResult();
        return count > 0;
    }
}
