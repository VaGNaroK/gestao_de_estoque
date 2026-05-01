package com.vagnarok.gestaoestoque.repository;

import com.vagnarok.gestaoestoque.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    // Método atualizado para incluir o filtro de preço máximo
    @Query("SELECT v FROM Veiculo v WHERE " +
            "(:marca IS NULL OR v.marca.nome = :marca) AND " +
            "(:modelo IS NULL OR v.modelo.nome = :modelo) AND " +
            "(:ano IS NULL OR v.ano = :ano) AND " +
            "(:status IS NULL OR v.status = :status) AND " +
            "(:precoMaximo IS NULL OR v.preco <= :precoMaximo)")
    List<Veiculo> filtrarVeiculos(@Param("marca") String marca,
                                  @Param("modelo") String modelo,
                                  @Param("ano") Integer ano,
                                  @Param("status") String status,
                                  @Param("precoMaximo") Double precoMaximo);
}