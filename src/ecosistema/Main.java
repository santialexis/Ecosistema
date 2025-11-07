package ecosistema;

public class Main {
    public static void main(String[] args) {
        Ecosistema eco = new Ecosistema();
        eco.cargarEco();

        boolean hayAnimales = true;
        boolean hayPlantas = true;

        while(!eco.getSeres().isEmpty() && hayAnimales){
            if(eco.getAnimales().isEmpty()){
                hayAnimales = false;
                System.out.println("\nEL ECOSISTEMA SE HA QUEDADO SIN ANIMALES!!!");
            }
            if(eco.getPlantas().isEmpty() && hayPlantas){
                hayPlantas = false;
                System.out.println("\nEL ECOSISTEMA SE HA QUEDADO SIN PLANTAS!!!");
            }
            eco.avanzarDia();
        }
    }
}