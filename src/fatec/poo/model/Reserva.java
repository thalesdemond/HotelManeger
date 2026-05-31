/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.model;

/**
 *
 * @author thalesdemond
 */
public class Reserva {
    private final int codigo;
    private final String nomeHosp;
    private final Data dataEntrada;
    private Data dataSaida;
    private double valorHosped;
    private Hotel hotel;

    public Reserva(int codigo, String nomeHosp, Data dataEntrada) {
        this.codigo = codigo;
        this.nomeHosp = nomeHosp;
        this.dataEntrada = dataEntrada;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomeHosp() {
        return nomeHosp;
    }

    public Data getDataEntrada() {
        return dataEntrada;
    }

    public Data getDataSaida() {
        return dataSaida;
    }

    public double getValorHosped() {
        return valorHosped;
    }
    
    public void setHotel(Hotel h) {
        hotel = h;
        hotel.addReserva(this);
    }
    
    public Hotel getHotel() {
        return (hotel);
    }
    
    public double encerraReserva(Data saida) {
        dataSaida = saida;
        valorHosped = hotel.getValorDiaria() 
                * dataSaida.subtrairDatas(dataEntrada);
        hotel.addValorHospedagem(valorHosped);
        return (valorHosped);
    }
}
