package fatec.poo.model;

/**
 *
 * @author thalesdemond
 */
public class Reserva {
    private final int codigo;
    private final String nomeHosp;
    private final Data dataEntrada;
    private Hotel hotel;
    private Data dataSaida;
    private double valorHosped;

    public Reserva(int codigo, String nomeHosp, Data dataEntrada) {
        this.codigo = codigo;
        this.nomeHosp = nomeHosp;
        this.dataEntrada = dataEntrada;
    }

    public Reserva(int codigo, String nomeHosp, Data dataEntrada, Data dataSaida, double valorHosped) {
        this.codigo = codigo;
        this.nomeHosp = nomeHosp;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorHosped = valorHosped;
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
    
    public double encerraReserva(Data saida)  {
        dataSaida = saida;
        valorHosped = hotel.getValorDiaria() * calcDiasHosped();
        hotel.addValorHospedagem(valorHosped);
        return (valorHosped);
    }
    
    public int calcDiasHosped() {
        if(dataSaida != null) {
            return dataSaida.subtrairDatas(dataEntrada);
        }
        return (0);
    }
    
}
