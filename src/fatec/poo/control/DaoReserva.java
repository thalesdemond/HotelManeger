/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.control;

import fatec.poo.model.DmdUtils;
import fatec.poo.model.Hotel;
import fatec.poo.model.Reserva;
import java.sql.*;
import java.text.ParseException;

/**
 *
 * @author thalesdemond
 */
public class DaoReserva {
    Connection connection;

    public DaoReserva(Connection connection) {
        this.connection = connection;
    }
    
    public boolean exist(int codReserva) {
        try {
            PreparedStatement ps;
            ps = connection.prepareStatement("SELECT * FROM tblReserva WHERE Codigo_Res = ?;");
            ps.setInt(1, codReserva);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
        return false;
    }
    
    public Reserva consultar(int codReserva, Hotel hotel) {
        try {
            assert(hotel != null);
            PreparedStatement ps;
            ps = connection.prepareStatement(
                    "SELECT * FROM tblReserva WHERE Codigo_Res = ? AND Codigo_Hot = ?;");
            ps.setInt(1, codReserva);
            ps.setInt(2, hotel.getCodigo());
            ResultSet rs = ps.executeQuery();
            if(rs.next() == true) {
                Reserva r = new Reserva(
                        codReserva, 
                        rs.getString("NomeHosp_Res"),
                        DmdUtils.parseData(rs.getString("DataEntrada_Res")));
                r.setHotel(hotel);

                String dataSaida = rs.getString("DataSaida_Res");
                if(dataSaida.compareTo("") != 0) {
                    r.encerraReserva(DmdUtils.parseData(dataSaida));
                }
                return (r);
            }
        } catch (ParseException | SQLException e) {
            System.err.println(e.toString());
        }
        return (Reserva) null;
    }
    
    public void insert(Reserva r) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement(
                            "INSERT INTO tblReserva VALUE (?,?,?,?,?,?)");
               ps.setInt(1, r.getCodigo());
            ps.setString(2, r.getNomeHosp());
            ps.setString(3, r.getDataEntrada().obterData());
            if(r.getDataSaida() != null) {
                ps.setString(4, r.getDataSaida().obterData());
            } else {
                ps.setString(4, "");
            }
            ps.setDouble(5, r.getValorHosped());
               ps.setInt(6, r.getHotel().getCodigo());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
    
    public void alterar(Reserva r) {
        try {
            PreparedStatement ps;
            ps = connection.prepareStatement(
                "UPDATE tblReserva SET NomeHosp_Res = ?, DataEntrada_Res = ?, DataSaida_Res = ?, ValorHosped_Res = ? WHERE Codigo_Res = ? AND Codigo_Hot = ?;");
            ps.setString(1, r.getNomeHosp());
            ps.setString(2, r.getDataEntrada().obterData());
            ps.setString(3, r.getDataSaida().obterData());
            ps.setDouble(4, r.getValorHosped());
               ps.setInt(5, r.getCodigo());
               ps.setInt(6, r.getHotel().getCodigo());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
    
    public void excluir(Reserva r) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement("DELETE FROM tblReserva WHERE Codigo_Res = ? AND Codigo_Hot = ?;");
            ps.setInt   (1, r.getCodigo());
            ps.setInt   (2, r.getHotel().getCodigo());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
}

