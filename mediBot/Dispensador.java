package PaqGC05.mediBot;

import java.util.Random;

public class Dispensador {


    private Medicamento[][] medicamentos; //Matriz de objetos medicamentos

    private String[] NomMedicamentoColumna;
    // Array con un tamaño igual al número de columnas del dispensador que guarda sus nombres.

    private StringBuilder dispensador; //StringBuilder que devuelve el método mostrarDispensador.
    private static final int NUM_FILAS = 6; // Numero de envases por columna
    private static final int NUM_COLUMNAS = 6; // numero columnas dispensador



    public void rellena() { //Rellena secuencial sin repetición
        Random random = new Random();
        int numMed = Medicamento.numMed; // Número total de medicamentos disponibles
        int indMedInicio = random.nextInt(numMed); // Índice de inicio aleatorio

        for (int j = 0; j < medicamentos[0].length; j++) { // Recorre las columnas
            int indMed = (indMedInicio + j) % numMed; // Calcula el índice actual de forma secuencial

            Medicamento creado = new Medicamento(indMed); // Crea el medicamento con el índice calculado
            NomMedicamentoColumna[j] = creado.getNombre(); // Asigna el nombre del medicamento a la columna

            for (int i = 0; i < medicamentos.length; i++) { // Rellena todas las filas de la columna actual con el mismo medicamento
                medicamentos[i][j] = new Medicamento(indMed); // Asigna el medicamento a la posición actual
            }
        }
    }

    // Constructor que crea un Dispensador vacío.
    public Dispensador() {
        medicamentos=new Medicamento[NUM_FILAS][NUM_COLUMNAS];
        NomMedicamentoColumna = new String[NUM_COLUMNAS];
        // Array  tamaño igual al número de columnas del dispensador.
    }

    int a=0;

    public int buscaMedicamento(String nombreMedicamento) {
        int columna = -1; //Este valor no se actualiza si el bucle no se para en una columna.
        int j = 0; //Contador que recorre las columnas por incremento.

        while (j < NomMedicamentoColumna.length) {
            if (NomMedicamentoColumna[j].equals(nombreMedicamento)) {
                columna = j; //El contador se para en una columna si el nombre coincide.
            }
            j++; //Recorro todas las columnas
        }

        return columna;
    }

    public int enColumna(int columna) { //Cuenta el número de medicamentos en una columna
        int unidades=0;

        for (int i=0; i<medicamentos.length; i++) { //Recorro las filas
            if (medicamentos[i][columna]!=null){
                unidades++; //Sumo los medicamentos que no son nulos.
            }
        }

        return unidades;
    }


    public Medicamento dispensaMedicamento(String nombre){
        Medicamento sacado = null; //Creamos un medicamento por defecto para el caso en que no se encuentre uno.
        int columna = buscaMedicamento(nombre);

        if(columna!=-1 && enColumna(columna)>0){ //Tiene que haber al menos un medicamento

            sacado = medicamentos[0][columna];
            medicamentos[0][columna]=null; //Dejo en null la posición del medicamento sacado

            for (int i = 1; i <= NUM_FILAS-1; i++) { // Recorre las filas de la columna actual hasta la penúltima posición.
                medicamentos[i-1][columna]=medicamentos[i][columna]; //Desplazo los medicamentos.
            }

            medicamentos[NUM_FILAS-1][columna] = null; //Nos aseguramos de que el primer medicamento se haya desplazado.

        }

        return sacado;
    }

    int j=0;
    public boolean addMedicamento(int columna, int cantidad) { //cantidad a rellenar

        if (cantidad>0) { //Si se puede añadir un medicamento en una columna
            medicamentos[NUM_FILAS - cantidad][columna] = new Medicamento(NomMedicamentoColumna[columna]); //posición a rellenar
            return true;
        }

        else{
            return false;
        }
    }

    public void rellenaMed(int columna){

        int cantidad = NUM_FILAS - enColumna(columna); //cantidad a rellenar

        boolean añadido; //Graba el resultado de la última ejecución de addMedicamento().


        do {
            añadido = addMedicamento(columna, cantidad);
            cantidad--;
        } while (añadido == true); //Si se ha conseguido añadir un medicamento, se sigue con el proceso.


    }

    public void reponer(){
        for (int i=0; i<NomMedicamentoColumna.length; i++){
            rellenaMed(i);
        }
    }


    public StringBuilder mostrarDispensador() {

        dispensador = new StringBuilder();

        System.out.println();

        for (int i = medicamentos.length-1; i >=0; i--) { //Recorro las posiciones de la matriz
            for (int j = 0; j < medicamentos[i].length; j++) {
                Medicamento medicamento = medicamentos[i][j];
                if (medicamento == null)
                    dispensador.append(String.format("%5s", "----")); //Concateno los id de los medicamentos
                else
                    dispensador.append(String.format("%5d", medicamento.getId()));
            }

            dispensador.append("\n"); // Nueva línea para cada fila
        }
        for (String nombre : NomMedicamentoColumna) {
            dispensador.append(nombre != null ? String.format("%5s", nombre) : "       ");} //Concateno los nombres.
        dispensador.append("\n\n");

        return dispensador; //Devuelvo el StringBuilder
    }



}
