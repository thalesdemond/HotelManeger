/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.model;

import java.time.Year;

/**
 *
 * @author thalesdemond
 */
public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }
    
    public String obterData() {
        return (String.format("%02d/%02d/%04d", dia, mes, ano));
    }
    
    public int calcDiasCorridos() {
        return (int)(((ano - 1) - 1900)*365.25 + diasAcumulados() + dia);
    }
    
    public int subtrairDatas(Data other) {
        return (calcDiasCorridos() - other.calcDiasCorridos());
    }
    
    private int diasAcumulados() {
        final int[][] dias = {{31,28,31,30,31,30,31,31,30,31,30,31},
                              {31,29,31,30,31,30,31,31,30,31,30,31}};
        int sum = 0;
        for(int i = 0; i < mes-1; i++) {
            if(Year.isLeap(ano)) {
                sum += dias[1][i];
            }else {
                sum += dias[0][i];
            }
        }
        return (sum);
    }
}
