package com.empresa.personas.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.empresa.personas.dto.PersonaResumenDTO;

public class PantallaService extends BaseService {

    public List<PersonaResumenDTO> obtenerCantidadPorTipoDocumento() throws Exception {
        List<PersonaResumenDTO> resultado = new ArrayList<>();
        String sql = "SELECT TIPO_DOCUMENTO, COUNT(*) AS CANTIDAD "
                    + "FROM PERSONAS GROUP BY TIPO_DOCUMENTO";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PersonaResumenDTO dto = new PersonaResumenDTO();
                dto.setTipoDocumento(rs.getString("TIPO_DOCUMENTO"));
                dto.setCantidad(rs.getLong("CANTIDAD"));
                resultado.add(dto);
            }
        }

        return resultado;
    }

    public List<PersonaResumenDTO> obtenerSalarioPromedioPorEstadoYTipo() throws Exception {
        List<PersonaResumenDTO> resultado = new ArrayList<>();
        String sql = "SELECT ESTADO, TIPO_DOCUMENTO, AVG(SALARIO) AS SALARIO_PROMEDIO "
                    + "FROM PERSONAS GROUP BY ESTADO, TIPO_DOCUMENTO";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PersonaResumenDTO dto = new PersonaResumenDTO();
                dto.setEstado(rs.getString("ESTADO"));
                dto.setTipoDocumento(rs.getString("TIPO_DOCUMENTO"));
                dto.setSalarioPromedio(rs.getDouble("SALARIO_PROMEDIO"));
                resultado.add(dto);
            }
        }

        return resultado;
    }

    public int actualizarSalarioSolterosNuip() throws Exception {
        String sql = "UPDATE PERSONAS SET SALARIO = SALARIO * 1.08 "
                    + "WHERE ESTADO = 'Soltero' AND TIPO_DOCUMENTO = 'NUIP'";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            int filas = ps.executeUpdate();
            con.commit();
            return filas;
        }
    }
}
