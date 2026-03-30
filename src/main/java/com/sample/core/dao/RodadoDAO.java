package com.sample.core.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sample.core.util.Conexion;
import com.sample.core.domain.Rodado;
import com.sample.core.enums.Consumo;
import com.sample.core.enums.EstadoEnum;
import com.sample.core.enums.caja;
import com.sample.core.enums.tipoVehiculo;

@SuppressWarnings("unused")
public class RodadoDAO {


    public void insertar(Rodado r) {

        String sql = "INSERT INTO rodado (patente, color, transmision, estado, motor, tipoVehiculo) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, r.getPatente());
            ps.setString(2, r.getColor());
            ps.setString(3, r.getCaja().name());
            ps.setString(4, r.getEstadoEnum().name());
            ps.setString(5, r.getConsumo().name());
            ps.setString(6, r.getTipoVehiculo().name());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Rodado> listar() {

        List<Rodado> lista = new ArrayList<>();
        String sql = "SELECT * FROM rodado";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Rodado r = new Rodado(0, sql, sql, null, null, null, null);

                r.setId(rs.getInt("id"));
                r.setPatente(rs.getString("patente"));
                r.setColor(rs.getString("color"));

                r.setCaja(null);
                r.setEstadoEnum(EstadoEnum.valueOf(rs.getString("estado")));
                r.setConsumo(null);
                r.setTipoVehiculo(tipoVehiculo.valueOf(rs.getString("tipoVehiculo")));

                lista.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}