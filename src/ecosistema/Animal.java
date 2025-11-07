package ecosistema;

import java.util.Random;
import java.util.Scanner;

public class Animal extends SerVivo{
    private int hambre;
    private final boolean esMacho;
    private final Especie especie;
    private final boolean esDepredador;

    /*============================================================================================*/
    //CONSTRUCTOR
    public Animal(Especie especie, String nombre){
        super(nombre);
        this.hambre = 0;
        this.esMacho = seraMacho();
        this.especie = especie;
        this.esDepredador = especie.esDepredador();
    }

    private boolean seraMacho(){
        Random rand = new Random();
        return rand.nextBoolean();
    }
    /*============================================================================================*/
    //METODOS DE ANIMAL
    @Override
    public void vivirUnDia(Ecosistema eco){
        energia -= 10;
        hambre += 10;

        //calcular cumpleaños
        if((eco.getDiaActual() - diaNacimiento) / 5 > edad){
            envejecer();
        }

        //calcular si puede reproducirse
        double chance;
        if(esDepredador){
            chance = 5 + (energia / 3.0);
        } else {
            chance = 10 + (energia / 2.0);
        }

        if(energia > 70 && seReproduce(chance)){
            reproducirse(eco);
        }

        //calcular si muere de hambre o cansancio
        if(energia <= 0 || hambre >= 100){
            vivo = false;
            String name = this.nombreOEspecie();
            System.out.println("\n" + name + " ha muerto (" + this.edad + " años).");
        }

        //comer para depredadores
        if(esDepredador && hambre >= 60) {
            cazar(eco);
        }

        //comer para herbivoros
        if(!esDepredador && hambre >= 50){
            comerPlanta(eco);
        }
    }

    private void cazar(Ecosistema eco){
        for(Animal ani : eco.getAnimales()){
            if(this.estaVivo() && !ani.esDepredador && ani.estaVivo()){
                String nombreThis = this.nombreOEspecie();
                String nombreAni = ani.nombreOEspecie();
                System.out.println("\n" + nombreThis + " ha cazado a " + nombreAni + ".");

                ani.vivo = false;
                this.energia += 50;
                this.hambre -= 60;
                break;
            }
        }
    }

    private void comerPlanta(Ecosistema eco){
        for(Planta plant : eco.getPlantas()){
            if(this.estaVivo() && plant.estaVivo()){
                String nombreThis = this.nombreOEspecie();
                String nombrePlant = plant.nombreOTipo();
                System.out.println("\n" + nombreThis + " ha comido a " + nombrePlant + ".");

                plant.vivo = false;
                this.energia += 30;
                this.hambre = 0;
                break;
            }
        }
    }

    public void reproducirse(Ecosistema eco){
        for(Animal ani : eco.getAnimales()){
            if(ani.estaVivo() && (ani.especie.equals(this.especie)) && (this.esMacho != ani.esMacho) && ani.energia >= 70){
                System.out.println("\nHa nacido una cria de " + this.getEspecie() + "!!!");
                System.out.print("Te gustaria ponerle un nombre? (s/n) -> ");

                String resp = pedirResp();
                String nombreCria = null;

                if(resp.equals("s")){
                    Scanner scan = new Scanner(System.in);
                    System.out.print("Nombre de la cria: ");
                    nombreCria = scan.nextLine();
                }

                eco.agregarAnimal(this.especie,nombreCria);
                this.energia -= 20;
                ani.energia -= 20;
            }
        }
    }
    /*============================================================================================*/
    //GETTERS
    private String nombreOEspecie(){
        return getNombre().equals(especie.toString()) ? getNombre() : getNombre() + " (" + especie + ")";
    }

    @Override
    protected String getNombre(){
        return nombre == null ? especie.toString() : nombre;
    }

    public Especie getEspecie(){
        return especie;
    }

    @Override
    protected int getMaxEdad(){
        return 17;
    }
    /*============================================================================================*/
}