package PaqGC05.mediBot;

import java.util.ArrayList;

public class MediBot {
    private ArrayList<Dispensador> dispensadores = new ArrayList<>(); //ArrayList de dispensadores

    private ArrayList<Medicamento> sacados =  new ArrayList<>(); //ArrayList de medicamentos dispensados por un cliente

    private ArrayList<Medicamento> acumulados =  new ArrayList<>(); // //ArrayList de medicamentos dispensados en total
    public MediBot(int numDisp){

        //Crear e inicializar 4 dispensadores.

        for(int i = 0; i < numDisp; i++){

            dispensadores.add(new Dispensador()); // añado Dispensador
            dispensadores.get(i).rellena(); // lo relleno
        }
    }


    public void dameMedicamento (String nombreMedicamento, int cantidad){

        int i;
        int columna;
        Medicamento dispensado;

        for(i=0; i< dispensadores.size(); i++) {

                columna = dispensadores.get(i).buscaMedicamento(nombreMedicamento);

                if (columna!=-1){

                    while (cantidad>0 && dispensadores.get(i).enColumna(columna)>0) { //Se comprueba que haya al menos una unidad en la columna del dispensador.
                        dispensado = dispensadores.get(i).dispensaMedicamento(nombreMedicamento);
                        sacados.add(dispensado); //Mientras haya una unidad disponible, se van sacando medicamentos y restando las unidades solicitadas.
                        acumulados.add(dispensado);
                        cantidad--;
                    }
                }

        }


    }


    public void reponer() {
        for (int i=0; i< dispensadores.size(); i++) {
            dispensadores.get(i).reponer();
        }
    }

    public StringBuilder muestraDispensador (int n){
        if (0<=n && n<=3){ //me aseguro un número válido
            return dispensadores.get(n).mostrarDispensador();
        }

        else{
            System.out.println("Dispensador no encontrado");
            return null;
        }
    }

    public StringBuilder muestraDispensadores (){
        StringBuilder todos = dispensadores.getFirst().mostrarDispensador();

        for (int i=1; i<dispensadores.size(); i++){ //recorro los dispensadores
            todos.append(dispensadores.get(i).mostrarDispensador()); //los concateno
        }

        return todos;
    }

    public void resetSacados (){ //Resetea el ArrayList de los pedidos.
        sacados.clear();
    }

    public String muestraSacados(){
        StringBuilder lista = new StringBuilder();

        for (int i = 0; i < sacados.size(); i++) {
            lista.append(sacados.get(i).toString() + "\n"); // Agregar el medicamento y un salto de línea
        }

        return lista.toString();
    }

    public String muestraAcumulados(){
        StringBuilder lista = new StringBuilder();

        for (int i = 0; i < acumulados.size(); i++) {
            lista.append(acumulados.get(i).toString() + "\n"); // Agregar el medicamento y un salto de línea
        }

        return lista.toString();
    }

}
/* Métodos Importantes:
*add(elemento): Agrega un elemento al final del ArrayList.
*add(posición, elemento): Inserta un elemento en una posición específica.
*size(): Devuelve el número de elementos en el ArrayList.
*get(posición): Obtiene el elemento en una posición dada.
*contains(elemento): Verifica si el ArrayList contiene un elemento específico.
*indexOf(elemento): Devuelve la posición de la primera ocurrencia del elemento.
*lastIndexOf(elemento): Devuelve la posición de la última ocurrencia del elemento.
*remove(posición): Elimina el elemento en una posición dada.
*remove(elemento): Elimina la primera ocurrencia del elemento.
*clear(): Borra todos los elementos del ArrayList.
*isEmpty(): Verifica si el ArrayList está vacío.
*clone(): Crea una copia del ArrayList.
*toArray(): Convierte el ArrayList en un arreglo.
* */