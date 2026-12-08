package ar.edu.utn.frc.tup.piii;

import java.util.Scanner;

/**
 * Sub-Strings!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        int start = in.nextInt();
        int end = in.nextInt();

        //el metodo substring de string que lo que hace es cortarme la cadena con el parametro que
        //yo le di, desde el incio hasta el final sin incluirlo.
        String resultado = s.substring(start, end);
        System.out.println(resultado);

    }
}
