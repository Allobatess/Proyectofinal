package mundo;

import juego.LogicaJuego;

public class Ciudad {

    private final String nombre;
    private final String color;
    // Un contador por color, en el orden de LogicaJuego.COLORES.
    private final int[] cubos = new int[LogicaJuego.COLORES.length];
    private boolean tieneCentroDeInvestigacion;

    private final Ciudad[] vecinos;
    private int numVecinos;

    private final Personaje[] personajes;
    private int numPersonajes;

    public Ciudad(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
        this.tieneCentroDeInvestigacion = false;
        this.vecinos = new Ciudad[10];
        this.numVecinos = 0;
        this.personajes = new Personaje[7];
        this.numPersonajes = 0;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public String obtenerColor() {
        return color;
    }

    /** Total de cubos de todos los colores. */
    public int obtenerCubosDeInfeccion() {
        int total = 0;
        for (int cantidad : cubos) {
            total += cantidad;
        }
        return total;
    }

    public int obtenerCubos(int color) {
        return cubos[color];
    }

    /**
     * Agrega 1 cubo del color dado. Si ya tiene 3 de ese color, retorna true para detonar un brote.
     */
    public boolean agregarCubo(int color) {
        if (cubos[color] < 3) {
            cubos[color]++;
            return false;
        }
        return true;
    }

    public void quitarCubo(int color) {
        if (cubos[color] > 0) {
            cubos[color]--;
        }
    }

    public boolean tenerCentroDeInvestigacion() {
        return tieneCentroDeInvestigacion;
    }

    public void construirCentroDeInvestigacion() {
        this.tieneCentroDeInvestigacion = true;
    }

    public void removerCentroDeInvestigacion() {
        this.tieneCentroDeInvestigacion = false;
    }

    public void agregarVecino(Ciudad vecino) {
        if (vecino != null && !esVecino(vecino) && numVecinos < vecinos.length) {
            vecinos[numVecinos++] = vecino;
        }
    }

    public void establecerVecinos(Ciudad[] listaVecinos) {
        if (listaVecinos == null) return;
        for (Ciudad v : listaVecinos) {
            agregarVecino(v);
        }
    }

    public Ciudad[] obtenerVecinos() {
        Ciudad[] resultado = new Ciudad[numVecinos];
        for (int i = 0; i < numVecinos; i++) {
            resultado[i] = vecinos[i];
        }
        return resultado;
    }

    public boolean esVecino(Ciudad ciudad) {
        if (ciudad == null) return false;
        for (int i = 0; i < numVecinos; i++) {
            if (vecinos[i] == ciudad) {
                return true;
            }
        }
        return false;
    }

    public void agregarPersonaje(Personaje personaje) {
        if (personaje != null && numPersonajes < personajes.length) {
            personajes[numPersonajes++] = personaje;
        }
    }

    public void removerPersonaje(Personaje personaje) {
        for (int i = 0; i < numPersonajes; i++) {
            if (personajes[i] == personaje) {
                for (int j = i; j < numPersonajes - 1; j++) {
                    personajes[j] = personajes[j + 1];
                }
                personajes[--numPersonajes] = null;
                return;
            }
        }
    }

    public Personaje[] obtenerPersonajes() {
        Personaje[] resultado = new Personaje[numPersonajes];
        for (int i = 0; i < numPersonajes; i++) {
            resultado[i] = personajes[i];
        }
        return resultado;
    }
}