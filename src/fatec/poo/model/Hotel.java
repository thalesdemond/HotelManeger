/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.model;

import java.util.ArrayList;

/**
 *
 * @author thalesdemond
 */
public class Hotel {
    private int codigo;
    private String nome;
    private String endereco;
    private String telefone;
    private double valorDiaria;
    private double totalFaturamento;
    private ArrayList<Reserva> reservas;

    public Hotel(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        reservas = new ArrayList<>();
    }

    public Hotel(int codigo, String nome, String endereco, String telefone, double valorDiaria, double totalFaturamento) {
        this.codigo = codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.valorDiaria = valorDiaria;
        this.totalFaturamento = totalFaturamento;
        reservas = new ArrayList<>();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public double getTotalFaturamento() {
        return totalFaturamento;
    }
    public void addValorHospedagem(double valor) {
        totalFaturamento += valor;
    }
    
    public void addReserva(Reserva r) {
        reservas.add(r);
    }
}
