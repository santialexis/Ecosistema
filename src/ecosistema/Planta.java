package ecosistema;

import java.util.Scanner;

public class Planta extends SerVivo{
    private int crecimiento;
    private final TipoPlanta tipoPlanta;

    /*============================================================================================*/
    //CONSTRUCTOR
    public Planta(TipoPlanta tipoPlanta, String nombre){
        super(nombre);
        this.crecimiento = 0;
        this.tipoPlanta = tipoPlanta;
    }
    /*============================================================================================*/
    //METODOS DE PLANTAS
    @Override
    public void vivirUnDia(Ecosistema eco){
        energia += (eco.getLuzSolar() / 10);

        //luz solar y humedad
        if(eco.getHumedad() < 40 || eco.getLuzSolar() < 30){
            energia -= 5;
        } else {
            crecimiento++;
        }

        //temperatura
        if(eco.getTemperatura() < 10 || eco.getTemperatura() > 36){
            energia -= 10;
        } else {
            energia += 5;
        }

        //chequear energia
        if(energia <= 0){
            vivo = false;
            String name = this.nombreOTipo();
            System.out.println("\n" + name + " ha muerto (" + this.edad + " año/s).");
        }

        //reproducirse
        if(energia >= 50 && crecimiento >= 2 && seReproduce(5 + (energia / 1.5))){
            reproducirse(eco);
        }

        //envejecer
        if((eco.getDiaActual() - diaNacimiento) / 5 > edad){
            envejecer();
        }
    }

    public void reproducirse(Ecosistema eco){
        String nombrePlant = nombreOTipo();
        System.out.println("\n" + nombrePlant + " ha tenido un brote!");
        System.out.print("Te gustaria ponerle un nombre? (s/n) -> ");

        String resp = pedirResp();
        String nombreBrote = null;

        if(resp.equals("s")){
            Scanner scan = new Scanner(System.in);
            System.out.print("Nombre del brote: ");
            nombreBrote = scan.nextLine();
        }

        eco.agregarPlanta(this.tipoPlanta,nombreBrote);
        energia -= 45;
        crecimiento -= 2;
    }
    /*============================================================================================*/
    //GETTERS
    public String nombreOTipo(){
        return getNombre().equals(tipoPlanta.toString()) ? getNombre() : getNombre() + " (" + tipoPlanta + ")";
    }

    @Override
    protected String getNombre(){
        return nombre == null ? tipoPlanta.toString() : nombre;
    }

    public TipoPlanta getTipoPlanta(){
        return tipoPlanta;
    }

    @Override
    protected int getMaxEdad(){
        return 20;
    }
    /*============================================================================================*/
}
