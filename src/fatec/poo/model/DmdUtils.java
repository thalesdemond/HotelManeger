/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatec.poo.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.Locale;

/**
 *
 * @author thalesdemond
 */
public class DmdUtils {
    private static final Locale BRASIL = new Locale("pt", "br");
    private static final DecimalFormatSymbols DFS = new DecimalFormatSymbols(BRASIL);
    private static final DecimalFormat DF = new DecimalFormat("#,##0.00", DFS);
    
    public static boolean isNumeric(String s) {
        try {
            DF.parse(s);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    
    public static String format(int n) {
        return DF.format(n);
    }
    
    public static String format(double n) {
        return DF.format(n);
    }

    public static double parseDouble(String s) throws ParseException {
        return DF.parse(s).doubleValue();
    }

    public static double parseDoubleDefault(String s, Double d){
        try {
            return DF.parse(s).doubleValue();
        } catch (ParseException e) {
            return (d);
        }
    }

    public static int parseInt(String s) throws ParseException {
        return DF.parse(s).intValue();
    }

    public static int parseIntDefault(String s, int d){
        try {
            return DF.parse(s).intValue();
        } catch (ParseException e) {
            return (d);
        }
    }
    
    public static Data parseData(String s) throws ParseException {
        
        String[] data = s.split("/");
        if(data.length == 3) {
            int dia = parseInt(data[0]);
            int mes = parseInt(data[1]);
            int ano = parseInt(data[2]);
            return new Data(dia, mes, ano);
        }
        return (Data) null;
    }
}
