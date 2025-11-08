package ecosistema;

import java.util.*;
import java.util.stream.Collectors;

public class Ecosistema {
    private int diaActual;
    private int temperatura;
    private int luzSolar;
    private int humedad;
    private List<SerVivo> seres;
    private List<SerVivo> pendientesAgregar;
    private Scanner scanner;

    /*============================================================================================*/
    //CONSTRUCTOR
    public Ecosistema(){
        this.diaActual = 0;
        this.seres = new ArrayList<>();
        this.pendientesAgregar = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    /*============================================================================================*/
    //METODOS DE ECOSISTEMA
    public void agregarAnimal(Especie especie, String nombre){
        SerVivo animal = new Animal(especie, nombre);
        animal.setDiaNacimiento(diaActual);
        agregarPendiente(animal);
    }

    public void agregarPlanta(TipoPlanta tipoPlanta, String nombre){
        SerVivo planta = new Planta(tipoPlanta, nombre);
        planta.setDiaNacimiento(diaActual);
        agregarPendiente(planta);
    }

    public void avanzarDia(){
        diaActual++;
        Random rand = new Random();
        luzSolar = rand.nextInt(1,100);
        humedad = rand.nextInt(1,100);
        temperatura = rand.nextInt(0,42);

        System.out.println("\n\n=============== DIA " + diaActual + " ===============");
        System.out.println("| Temperatura: " + temperatura + "ºC");
        System.out.println("| Humedad: " + humedad + "%");
        System.out.println("| Luz solar: " + luzSolar + "%");
        System.out.println("-------------------------------------");

        for(SerVivo s : seres){
            if(s.estaVivo()){
                s.vivirUnDia(this);
            }
        }
        if(!pendientesAgregar.isEmpty()){
            seres.addAll(pendientesAgregar);
            pendientesAgregar.clear();
        }
        seres.removeIf(s -> !s.estaVivo());
        System.out.println("\n-------------------------------------");
        System.out.println("| Animales del ecosistema: " + getAnimales().size());
        System.out.println("  (Carnivoros: " + getCarnivoros().size() + " \\ Herbivoros: " + getHerbivoros().size() + ")");
        System.out.println("| Plantas del ecosistema: " + getPlantas().size());
        System.out.println("| Habitantes del ecosistema: " + seres.size());
        System.out.println("======================================");
        System.out.print("\n-> Presione ENTER para continuar... <-");
        scanner.nextLine();
    }

    public void agregarPendiente(SerVivo ser){
        pendientesAgregar.add(ser);
        Collections.shuffle(pendientesAgregar);
    }

    /*============================================================================================*/
    //GETTERS
    public int getTemperatura(){
        return temperatura;
    }

    public int getLuzSolar(){
        return luzSolar;
    }

    public int getHumedad(){
        return humedad;
    }

    public List<SerVivo> getSeres(){
        return seres;
    }

    public List<Animal> getAnimales(){
        return seres.stream()
                .filter(ser -> ser instanceof Animal)
                .map(ser -> (Animal) ser)
                .collect(Collectors.toList());
    }

    public List<Planta> getPlantas(){
        return seres.stream()
                .filter(ser -> ser instanceof Planta)
                .map(ser -> (Planta) ser)
                .collect(Collectors.toList());
    }

    public List<Animal> getCarnivoros(){
        return getAnimales().stream()
                .filter(ani -> ani.getEspecie().esDepredador())
                .toList();
    }

    public List<Animal> getHerbivoros(){
        return getAnimales().stream()
                .filter(ani -> !ani.getEspecie().esDepredador())
                .toList();
    }

    public int getDiaActual() { return diaActual; }

    /*============================================================================================*/
    //CARGAR ECOSISTEMA
    public void cargarEco(){
        //animales (3 de cada carnivoro y 4 de cada herbivoro)
        agregarAnimal(Especie.Lobo,"Lobovich");
        agregarAnimal(Especie.Lobo,null);
        agregarAnimal(Especie.Conejo,"Bogsbony");
        agregarAnimal(Especie.Conejo,null);
        agregarAnimal(Especie.Conejo,null);
        agregarAnimal(Especie.Conejo,null);
        agregarAnimal(Especie.Caballo,"Juan");
        agregarAnimal(Especie.Caballo,null);
        agregarAnimal(Especie.Caballo,null);
        agregarAnimal(Especie.Ciervo,"Bambi");
        agregarAnimal(Especie.Ciervo,null);
        agregarAnimal(Especie.Ciervo,null);
        agregarAnimal(Especie.Ciervo,null);
        agregarAnimal(Especie.Oso,"Winipu");
        agregarAnimal(Especie.Oso,null);
        agregarAnimal(Especie.Perro,"Macondo");
        agregarAnimal(Especie.Perro,null);
        //plantas (4 de cada una)
        agregarPlanta(TipoPlanta.Flor,"Floresta");
        agregarPlanta(TipoPlanta.Flor,null);
        agregarPlanta(TipoPlanta.Flor,null);
        agregarPlanta(TipoPlanta.Cactus,"Cocktus");
        agregarPlanta(TipoPlanta.Cactus,null);
        agregarPlanta(TipoPlanta.Cactus,null);
        agregarPlanta(TipoPlanta.Fruta,"Manzana");
        agregarPlanta(TipoPlanta.Fruta,null);
        agregarPlanta(TipoPlanta.Fruta,null);

        seres.addAll(pendientesAgregar);
        pendientesAgregar.clear();
    }
    /*============================================================================================*/
}
