/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import POJOs.CitaMedica;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import procedimientoparcial.Conexion;

/**
 *
 * @author Jorge
 */
public class CrudCitaMedica {
     public void guardar(CitaMedica citamedica) {
        String sql = "INSERT INTO cita_medica_99 (NOMBRE_99, ESTADO_99,DIRECCION_99, PUESTO_99) "
                   + "VALUES (?, ?, ?, ?)";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, citamedica.getNombre99());
            ps.setBoolean(2, citamedica.isEstado99());
            ps.setString(3, citamedica.getDireccion99());
            ps.setString(4, citamedica.getPuesto99());

            ps.executeUpdate();
            System.out.println("Registro guardado");

        } catch (SQLException e) {
            System.out.println("Error guardar: " + e);
        }
    }

    // b. MODIFICAR
    public void modificar(CitaMedica citamedica) {
        String sql = "UPDATE cita_medica_99 SET NOMBRE_99=?,DIRECCION_99=?, PUESTO_99=? "
                   + "WHERE ID_CITA_MEDICA_99=?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, citamedica.getNombre99());
            ps.setString(2, citamedica.getDireccion99());
            ps.setString(3, citamedica.getPuesto99());
            ps.setInt(4, citamedica.getIdCitaMedica99());

            ps.executeUpdate();
            System.out.println("Registro modificado");

        } catch (SQLException e) {
            System.out.println("Error modificar: " + e);
        }
    }

    // c. ANULAR
    public void anular(int id) {
        String sql = "UPDATE cita_medica_99 SET ESTADO_99=0 WHERE ID_CITA_MEDICA_99=?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Registro anulado");

        } catch (SQLException e) {
            System.out.println("Error anular: " + e);
        }
    }

    // d. ELIMINAR
    public void eliminar(int id) {
        String sql = "DELETE FROM cita_medica_99 WHERE ID_CITA_MEDICA_99=?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Registro eliminado");

        } catch (SQLException e) {
            System.out.println("Error eliminar: " + e);
        }
    }

    // e. MOSTRAR TODO
    public ArrayList<CitaMedica> mostrarTodo() {
        ArrayList<CitaMedica> lista = new ArrayList<>();
        String sql = "SELECT * FROM cita_medica_99";
        try (Connection c = Conexion.getConexion();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                CitaMedica ctm = new CitaMedica();
                ctm.setIdCitaMedica99(rs.getInt("ID_CITA_MEDICA_99"));
                ctm.setEstado99(rs.getBoolean("ESTADO_99"));
                ctm.setNombre99(rs.getString("NOMBRE_99"));
                ctm.setDireccion99(rs.getString("DIRECCION_99"));
                ctm.setPuesto99(rs.getString("PUESTO_99"));
                lista.add(ctm);
            }

        } catch (SQLException e) {
            System.out.println("Error mostrarTodo: " + e);
        }
        return lista;
    }
}
    

