package com.javaricci.GoogleMapsSpringBoot.Repository;

import com.javaricci.GoogleMapsSpringBoot.Model.GoogleMaps;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GoogleMapsRepository {

    private final JdbcTemplate jdbcTemplate;

    public GoogleMapsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 🔹 CONSULTAR TODOS
    public List<GoogleMaps> findAll() {
        return jdbcTemplate.query(
            "SELECT * FROM googlemaps",
            new GoogleMapsRowMapper()
        );
    }

    // 🔹 CONSULTAR POR ID
    public GoogleMaps findById(Long id) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM googlemaps WHERE id = ?",
            new GoogleMapsRowMapper(),
            id
        );
    }

    // 🔹 INCLUIR
    public void inserir(GoogleMaps g) {
        String sql =
            "INSERT INTO googlemaps " +
            "(nome_cliente, endereco, numero_endereco, bairro, cep, cidade, uf, url_endereco, latitude, longitude) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?)";

        jdbcTemplate.update(sql,
            g.getNomeCliente(),
            g.getEndereco(),
            g.getNumeroEndereco(),
            g.getBairro(),
            g.getCep(),
            g.getCidade(),
            g.getUf(),
            g.getUrlEndereco(),
            g.getLatitude(),
            g.getLongitude()
        );
    }

    // 🔹 ALTERAR
    public void alterar(GoogleMaps g) {
        String sql =
            "UPDATE googlemaps SET " +
            "nome_cliente = ?, " +
            "endereco = ?, " +
            "numero_endereco = ?, " +
            "bairro = ?, " +
            "cep = ?, " +
            "cidade = ?, " +
            "uf = ?, " +
            "url_endereco = ?, " +
            "latitude = ?, " +
            "longitude = ? " +
            "WHERE id = ?";

        jdbcTemplate.update(sql,
            g.getNomeCliente(),
            g.getEndereco(),
            g.getNumeroEndereco(),
            g.getBairro(),
            g.getCep(),
            g.getCidade(),
            g.getUf(),
            g.getUrlEndereco(),
            g.getLatitude(),
            g.getLongitude(),
            g.getId()
        );
    }

    // 🔹 DELETAR
    public void deletar(Long id) {
        jdbcTemplate.update("DELETE FROM googlemaps WHERE id = ?", id);
    }
}
