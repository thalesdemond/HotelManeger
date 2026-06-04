/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.control;

import java.sql.*;
import fatec.poo.model.Hotel;

/**
 *
 * @author thalesdemond
 */
public class DaoHotel {
    private Connection connection;

    public DaoHotel(Connection connection) {
        this.connection = connection;
    }
    
    public Hotel consultar(int codHotel) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement("Select * from tblHotel where Codigo_Hot = " + String.valueOf(codHotel) + ";");
            ResultSet rs = ps.executeQuery();
            if(rs.next() == true) {
//                Hotel h = new Hotel(codHotel, rs.getString("Nome_Hot"));
//                       h.setEndereco(rs.getString("Endereco_Hot"));
//                       h.setTelefone(rs.getString("Telefone_Hot"));
//                    h.setValorDiaria(rs.getDouble("ValorDiaria_Hot"));
//                h.addValorHospedagem(rs.getDouble("TotalFaturamento_Hot"));
                
                Hotel h = new Hotel(
                    codHotel,
                    rs.getString("Nome_Hot"),
                    rs.getString("Endereco_Hot"),
                    rs.getString("Telefone_Hot"),
                    rs.getDouble("ValorDiaria_Hot"),
                    rs.getDouble("TotalFaturamento_Hot"));
                
                return (h);
            }
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
        return (null);
    }
    
    public void inserir(Hotel h) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement("INSERT INTO tblHotel VALUE (?,?,?,?,?,?)");
               ps.setInt(1, h.getCodigo());
            ps.setString(2, h.getNome());
            ps.setString(3, h.getEndereco());
            ps.setString(4, h.getTelefone());
            ps.setDouble(5, h.getValorDiaria());
            ps.setDouble(6, h.getTotalFaturamento());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
    
    public void alterar(Hotel h) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement("UPDATE tblHotel SET "
                            + "Nome_Hot = ?,"
                            + "Endereco_Hot = ?,"
                            + "Telefone_Hot = ?,"
                            + "ValorDIaria_Hot = ?,"
                            + "TotalFaturamento_Hot = ?"
                            + "WHERE Codigo_Hot = ?");
            ps.setString(1, h.getNome());
            ps.setString(2, h.getEndereco());
            ps.setString(3, h.getTelefone());
            ps.setDouble(4, h.getValorDiaria());
            ps.setDouble(5, h.getTotalFaturamento());
            ps.setInt   (6, h.getCodigo());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
    
    public void excluir(Hotel h) {
        try {
            PreparedStatement ps = 
                    connection.prepareStatement("DELETE FROM tblHotel "
                            +"WHERE Codigo_Hot = ?");
            ps.setInt   (1, h.getCodigo());
            ps.execute();
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }
}
