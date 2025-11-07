package ecosistema;

import java.util.Scanner;

public abstract class SerVivo {
    protected String nombre;
    protected int energia;
    protected int edad;
    protected int diaNacimiento;
    protected boolean vivo;

    /*============================================================================================*/
    //CONSTRUCTOR
    public SerVivo(String nombre){
        this.nombre = nombre;
        this.energia = energiaInicial();
        this.edad = 0;
        this.vivo = true;
    }

    public int energiaInicial(){
        int energia = 0;
        if(this instanceof Animal){
            energia = 80;
        } else if(this instanceof Planta){
            energia = 60;
        }
        return energia;
    }

    public void setDiaNacimiento(int diaNacimiento){
        this.diaNacimiento = diaNacimiento;
    }
    /*============================================================================================*/
    //GETTERS
    protected abstract int getMaxEdad();

    protected abstract String getNombre();

    public boolean estaVivo(){ return vivo; }

    /*============================================================================================*/
    //METODOS DE SER VIVO
    public abstract void vivirUnDia(Ecosistema eco);

    public void envejecer(){
        edad++;
        if(edad > getMaxEdad()){
            System.out.println("\n" +this.nombre + " ha muerto (" + this.edad + " año/s).");
            vivo = false;
        }
    }

    public static boolean seReproduce(double chance){
        return Math.random() < chance / 100.0;
    }

    //validar respuesta de dar nombre a ser vivo
    public static String pedirResp(){
        Scanner scan = new Scanner(System.in);
        String resp = scan.nextLine();

        while(!resp.equalsIgnoreCase("s") && !resp.equalsIgnoreCase("n")){
            System.out.println("Digite una respuesta valida! -> ");
            resp = scan.nextLine();
        }
        return resp.toLowerCase();
    }
    /*============================================================================================*/
}
