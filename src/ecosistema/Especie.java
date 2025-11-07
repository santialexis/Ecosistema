package ecosistema;

public enum Especie {
    Lobo(true),
    Oso(true),
    Perro(true),
    Caballo(false),
    Conejo(false),
    Ciervo(false);

    private final boolean depredador;

    Especie(boolean depredador){
        this.depredador = depredador;
    }

    public boolean esDepredador(){
        return depredador;
    }
}
