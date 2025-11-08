package ecosistema;

import java.util.Random;
import java.util.Scanner;

public class Animal extends SerVivo{
    private int hambre;
    private final boolean esMacho;
    private final Especie especie;
    private final boolean esDepredador;
    private Random randomizer = new Random();

    /*============================================================================================*/
    //CONSTRUCTOR
    public Animal(Especie especie, String nombre){
        super(nombre);
        this.hambre = hambreInicial();
        this.esMacho = seraMacho();
        this.especie = especie;
        this.esDepredador = especie.esDepredador();
    }

    private int hambreInicial(){
        return randomizer.nextInt(0,15);
    }

    private boolean seraMacho(){
        return randomizer.nextBoolean();
    }
    /*============================================================================================*/
    //METODOS DE ANIMAL
    @Override
    public void vivirUnDia(Ecosistema eco){
        energia -= 5;
        hambre += 10;

        //calcular cumpleaños
        if((eco.getDiaActual() - diaNacimiento) / 5 > edad){
            envejecer();
        }

        //calcular si puede reproducirse
        double chance;
        if(esDepredador){
            chance = 5 + (energia / 4.0);
        } else {
            chance = 15 + (energia /2.5);
        }

        if(energia > 70 && seReproduce(chance)){
            reproducirse(eco);
        }

        //calcular si muere de hambre o cansancio
        if(energia <= 0 || hambre >= 100){
            vivo = false;
            String name = this.nombreOEspecie();
            if(energia <= 0){
                System.out.println("\n" + name + " ha muerto por cansancio (" + this.edad + " año/s).");
            } else {
                System.out.println("\n" + name + " ha muerto de hambre (" + this.edad + " año/s).");
            }
        }

        //comer para depredadores
        if(esDepredador && hambre >= 65) {
            cazar(eco);
        }

        //comer para herbivoros
        if(!esDepredador && hambre >= 65){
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
                this.energia += 60;
                this.hambre -= 50;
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
                this.energia += 50;
                this.hambre -= 55;
                break;
            }
        }
    }

    public void reproducirse(Ecosistema eco){
        for(Animal ani : eco.getAnimales()){
            if(ani.estaVivo() && (ani.especie.equals(this.especie)) && (this.esMacho != ani.esMacho) && ani.energia >= 70){
                System.out.println("\nHa nacido una cria de " + this.getEspecie() + "!");
                System.out.print("Te gustaria ponerle un nombre? (s/n) -> ");

                String resp = pedirResp();
                String nombreCria = null;

                if(resp.equals("s")){
                    Scanner scan = new Scanner(System.in);
                    System.out.print("Nombre de la cria: ");
                    nombreCria = scan.nextLine();
                }

                eco.agregarAnimal(this.especie,nombreCria);
                this.energia -= 40;
                ani.energia -= 40;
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