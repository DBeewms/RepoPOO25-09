package dao;

import interfaces.IVisit;
import models.Visita;
import org.postgresql.core.ConnectionFactory;
import util.Conexion;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class VisitDao implements IVisit {

    @Override
    public void agregar(Visita visita) {
        String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?,?,?,?,?)";
        try (Connection conn = Conexion.get(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, visita.getVisitorName());
            ps.setString(2, visita.getVisitorDocument());
            ps.setString(3, visita.getVisitorEmail());
            ps.setString(4, visita.getHostName());
            ps.setString(5, visita.getReason());
            ps.executeUpdate();
            ps.close();
            System.out.println("Registro Agregado");
        }catch(Exception e){
            System.out.println("Error al Agregar");
        }
    }

    @Override
    public ArrayList<Visita> listaVisitas() {
        ArrayList<Visita> visitas = new ArrayList<>();
        String sql = "SELECT * FROM visit ORDER BY visitor_name ASC";
        try (Connection conn = Conexion.get(); PreparedStatement ps = conn.prepareStatement(sql)){
            var rs = ps.executeQuery();
            while(rs.next()){
                Visita visitaTemp = new Visita();
                visitaTemp.setId(rs.getLong("id"));
                visitaTemp.setVisitorName(rs.getString("visitor_name"));
                visitaTemp.setVisitorDocument(rs.getString("visitor_document"));
                visitaTemp.setVisitorEmail(rs.getString("visitor_email"));
                visitaTemp.setHostName(rs.getString("host_name"));
                visitaTemp.setReason(rs.getString("reason"));
                visitas.add(visitaTemp);
            }

        }catch (SQLException ex){
            System.out.println("Error al obtener visitas: " + ex.getMessage());

        }
        return  visitas;

    }
}
