package com.calculadora;

/**
 *
 * @author Bianca Parra
 */
public class ConvertidorGrados {
      public double convertidorCelciusAFarenheit(double celcius) {
        double farenheit;
        farenheit = (1.8 * celcius + 32);
        return farenheit;
    }

    public double convertidorFarenheitACelcius(int farenheit) {
        double celcius;
        celcius = ((farenheit - 32)/1.8);
        return celcius;
    }
}
