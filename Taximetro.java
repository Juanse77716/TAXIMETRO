import java.util.Scanner;
public class Taximetro {
    public static void main(String[] args) {
        System.out.println("Ingrese el tipo de vehiuculo (1 para motocarro, 2 para automovil y 3 para camioneta 4x4)");
        Scanner sc=new Scanner(System.in);//todo lo del sc que se va a leer y guardar en una variable
        //todos llevan un if para validar que lo que se ingresa es correcto, si no es correcto se le dice al usuario que ingrese un valor valido
        int V=sc.nextInt();
        int Tar = 0;
        if (V == 1) {
            System.out.println("El tipo de vehiculo es motocarro, la tarifa por km es de $1200 pesos y la tarifa minima es de $5000 pesos");
            Tar = 1200;
        } else if (V == 2) {
            System.out.println("El tipo de vehiculo es automovil, la tarifa por km es de $2000 pesos y la tarifa minima es de $8000 pesos");
            Tar = 2000;
        } else if (V == 3) {
            System.out.println("El tipo de vehiculo es camioneta 4x4, la tarifa por km es de $2800 pesos y la tarifa minima es de $12000 pesos");
            Tar = 2800;
        } else {
            System.out.println("Tipo de vehiculo no valido, por favor ingrese un numero entre el 1 y el 3");
        }
        System.out.println("Bien, ahora ingrese la distancia recorrida en km");
        float Km=sc.nextFloat();
        if (Km <= 0) {
            System.out.println("Distancia no valida, por favor ingrese un numero mayor a 0");
        }
        System.out.println("Perfecto, ahora ingrese la hora d einicio de viaje (un numero entre el 0 y el 23)");
        int hora=sc.nextInt();
        if (hora < 0 || hora > 23) {
            System.out.println("Hora invalida, por favor ingrese un numero entre el 0 y el 23");
        }
        System.out.println("El  viaje se realiza un domingo o festivo? (una letra s para si y n para no)");
        char D=sc.next().charAt(0);
        if (D != 's' && D != 'n') {
            System.out.println("Respuesta no valida, por favor ingrese una letra s para si y n para no");
        }
        System.out.println("Hay lluvia fuerte en la via? (una letra s para si y n para no)");
        char L=sc.next().charAt(0);
        if (L != 's' && L != 'n') {
            System.out.println("Respuesta no valida, por favor ingrese una letra s para si y n para no");
        }
        System.out.println("¿El viaje es rural?(fuera del casco urbano) (una letra s para si y n para no)");
        char R=sc.next().charAt(0);
        if (R != 's' && R != 'n') {
            System.out.println("Respuesta no valida, por favor ingrese una letra s para si y n para no");
        }
        System.out.println("¿Que tipo de pasajero es? (1 para pasajero frecuente (>=20 viajes previos), 2 para estudiante con carnet vigente, 3 para Adulto mayor (edad>=60) y 4 para pasajero ocasional)");
        int P=sc.nextInt();
        if (P < 1 || P > 4) {
            System.out.println("Tipo de pasajero no valido, por favor ingrese un numero entre el 1 y el 4");
        }
        System.out.println("para terminar, ahora ingrese la edad del pasajero");
        int edad=sc.nextInt();
        if (edad < 0 || edad >= 120) {
            System.out.println("Edad no valida, por favor ingrese un numero mayor o igual a 0 y menor a 120");
        }
//ya se pidio todos los datos, ahora se procede a calcular el valor del viaje
//parte de descuentos y recargos
        if (hora >=22 || hora < 5) {    
            System.out.println("El viaje se realiza en horario nocturno, se le aplicara un recargo del 20%");
            float Rec= 20;
        } else {if (D=='s') {
            System.out.println("El viaje se realiza en domingo o festivo, se le aplicara un recargo del 15%");
            float Rec= 15;
        } else if (L=='s') {
            System.out.println("Hay lluvia fuerte en la via, se le aplicara un recargo del 10%");
            float Rec= 10;
        } else if (R=='s') {
            System.out.println("El viaje es rural, se le aplicara un recargo del 25%");
            float Rec= 25;
        }
        if (P ==1) {
            System.out.println("El pasajero es frecuente, se le aplicara un descuento del 10%");
            float Des= 10;
        } else if (P==2) {
            System.out.println("El pasajero es estudiante, se le aplicara un descuento del 8%");
            float Des= 8;
        } else if (P==3) {
            System.out.println("El pasajero es adulto mayor, se le aplicara un descuento del 12%");
            float Des= 12;
        } else if (edad < 60 && P==3) {
            System.out.println("Inconsistencia, edad no encontrada, el pasajero es ocasional, no se le aplicara ningun descuento");
            float Des= 0;
        }else if (P==4) {
            System.out.println("El pasajero es ocasional, no se le aplicara ningun descuento");
            float Des= 0;
        }
        float TotBrut= Tar*Km;
        if (R=='n'&&V==1&&TotBrut<5000) {//tarifa solidaria minima
            System.out.println("Se aplicara la tarifa solidaria minima");
            int tarSol= 5000;
        }else if (R=='n'&&V==2&&TotBrut<8000) {
            System.out.println("Se aplicara la tarifa solidaria minima");
            int tarSol= 8000;
        } else if (R=='n'&&V==3&&TotBrut<12000) {
            System.out.println("Se aplicara la tarifa solidaria minima");
            int tarSol= 12000;
        }
        //aqui se aplican los recargos y descuentos al valor bruto del viaje
        float Rec = 0;
        float Des = 0;
        float TotRec= TotBrut*(Rec/100);
        float TotDes= TotBrut*(Des/100);
        float TotNet= TotBrut+TotRec-TotDes;
        System.out.println("===========================================\n"+
                           "             FACTURA DE VIAJE\n"+
                           "==========================================="
        );
        if (V==1) {
            System.out.println("El tipo de vehiculo es motocarro, la distancia recorrida es de "+Km+" km");
        }else if (V==2) {
            System.out.println("El tipo de vehiculo es automovil, la distancia recorrida es de "+Km+" km");
        } else if (V==3) {
            System.out.println("El tipo de vehiculo es camioneta 4x4, la distancia recorrida es de "+Km+" km");
        }
        System.out.println("El subtotal por tarifa base  es de $"+TotBrut);
        System.out.println("Indicacion de recargos aplicados: "+Rec+"%");
        System.out.println(" Porcentaje total de recargo aplicado y valor del recargo en pesos: "+Rec+"% ($"+TotRec+")");
        System.out.println("Valor con recargos incluido: $"+(TotBrut+TotRec));
        System.out.println("Tipo de pasajero, porcentaje de descuento aplicado y valor del descuento en pesos: "+P+" ("+Des+"% - $"+TotDes+")");
        System.out.println("Valor total a pagar por el viaje: $"+TotNet);
        if (R=='n'&& V == 1 && TotBrut <5000 || R=='n'&&V==2&&TotBrut<8000 || R=='n'&&V==3&&TotBrut<12000) {
            System.out.println("Se aplica tarifa solidaria");
        }
        System.out.println("===========================================\n"+
                           "Gracias por usar nuestro servicio de taximetro\n"+
                           "==========================================="
        );


        sc.close();
    }
}
}