package com.javaricci.GoogleMapsSpringBoot.Repository;

import com.javaricci.GoogleMapsSpringBoot.Model.GoogleMaps;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class GoogleMapsRowMapper implements RowMapper<GoogleMaps> {

    @Override
    public GoogleMaps mapRow(ResultSet rs, int rowNum) throws SQLException {
        GoogleMaps g = new GoogleMaps();
        g.setId(rs.getLong("id"));
        g.setNomeCliente(rs.getString("nome_cliente"));
        g.setEndereco(rs.getString("endereco"));
        g.setNumeroEndereco(rs.getString("numero_endereco"));
        g.setBairro(rs.getString("bairro"));
        g.setCep(rs.getString("cep"));
        g.setCidade(rs.getString("cidade"));
        g.setUf(rs.getString("uf"));
        g.setUrlEndereco(rs.getString("url_endereco"));
        g.setLatitude(rs.getString("latitude"));
        g.setLongitude(rs.getString("longitude"));
        return g;
    }
}
