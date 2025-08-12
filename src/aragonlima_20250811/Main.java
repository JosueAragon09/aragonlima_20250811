/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aragonlima_20250811;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    
    
    //VARIABLES GLOBALES
    
    public static int HorasEnUnDia = 24;
    public static int SegundosEnUnaHora = 3600;
    public static int SegundosEnUnMinuto = 60;
    
    //FIN VARIABLES LOCALES
    
    
    
    public static void main(String[] args) {
        int SegundosTotales = 91111;
        
        int dias = CalcularDias(SegundosTotales);
        int SegundosRestantesDespuesDeExtraerDias= ObtenerSegundosRestantesDespuesDeExtraerDias(SegundosTotales);
        
        int horas = CalcularHoras(SegundosRestantesDespuesDeExtraerDias);
        int SegundosRestantesDespuesDeExtraerHoras = ObtenerSegundosRestantesDespuesDeExtraerHoras(SegundosRestantesDespuesDeExtraerDias);
        
        int minutos = CalcularMinutos(SegundosRestantesDespuesDeExtraerHoras);
        int SegundosFinales = ObtenerSegundosRestantesDespuesDeExtraerMinutos(SegundosRestantesDespuesDeExtraerHoras);
                
        // SALIDA AL USUARIO
        System.out.println("Usted ha solicitado calcular los dias, horas, minutos y segundos a partir de un numero mayor a 86400");
        System.out.println("Usted ha indicado el valor actual de segundos como: " +SegundosTotales);
        System.out.println("Dias: " +dias);
        System.out.println("Horas: " +horas);
        System.out.println("Minutos: " +minutos);
        System.out.println("Segundos: " +SegundosFinales);
    }
    
    
    //MODULO PARA CALCULAR LOS DIAS
    public static int CalcularDias(int SegundosTotales){
        
        return SegundosTotales/(Main.HorasEnUnDia * Main.SegundosEnUnaHora);
        
    }
    
    //MODULO PARA CALCULAR LOS SEGUNDOS RESTANTES DESPUES DE EXTRAER LOS DIAS
    public static int ObtenerSegundosRestantesDespuesDeExtraerDias(int SegundosTotales){
        
        return SegundosTotales % (Main.HorasEnUnDia * Main.SegundosEnUnaHora);
        
    }
    
    
    //MODULO PARA CALCULAR LAS HORAS
    public static int CalcularHoras( int SegundosRestantes){
        
        return SegundosRestantes / Main.SegundosEnUnaHora;
    }
    
    
    // MODULO PARA CALCULAR LOS SEGUNDOS RESTANTES DESPUES DE EXTRAER HORAS
    
    public static int ObtenerSegundosRestantesDespuesDeExtraerHoras(int SegundosRestantes){
        
        return SegundosRestantes % Main.SegundosEnUnaHora; 
    }
    
    
    //MODULO PARA CALCULAR LOS MINUTOS
    
    public static int CalcularMinutos(int SegundosRestantes){
        
        return SegundosRestantes/Main.SegundosEnUnMinuto;
    }
    
    
    //MODULO PARA OBTENER SEGUNDOS RESTANTES DESPUES DE EXTRAER LOS MINUTOS
    
    public static int ObtenerSegundosRestantesDespuesDeExtraerMinutos(int SegundosRestantes){
        
        return SegundosRestantes % Main.SegundosEnUnMinuto;
        
    }
}
