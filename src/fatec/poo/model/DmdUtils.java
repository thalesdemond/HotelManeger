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
    private static final Locale brasil = Locale.of("pt", "BR");
    private static final DecimalFormatSymbols dfs = new DecimalFormatSymbols(brasil);
    private static final DecimalFormat ds = new DecimalFormat("#,##0.00", dfs);
    
    public static boolean isNumeric(String s) {
        try {
            ds.parse(s);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    
    public static String format(double n) {
        return ds.format(n);
    }
    
    public static double parseDouble(String s) throws ParseException {
        return ds.parse(s).doubleValue();
    }

    public static int parseInt(String s) throws ParseException {
        return ds.parse(s).intValue();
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
