package PaqGC05.mediBot;
import java.util.Random;

//Información de cada medicamento.

    //int numIdentificacion;
    //String[] indicaciones = new String[100];
    //String[] farmaceutica= new String[20];
    //Boolean necesitaReceta;

    //Medicamento[][] matriMedicamentoz = new Medicamento[maxMedicamentos][maxTipos];
//Constructor

public class Medicamento {
    private int id;
    private String indicaciones;
    private String nombreFarmaceutica;

    private String nombre;
    private boolean necesitaReceta;

    // Array de nombres de empresas farmacéuticas para elegir aleatoriamente
    private static String[] NOMBRES_FARMACEUTICAS = {
            "F01", "F02", "F03", "F04", "F05", "F06", "F07", "F08", "F09", "F10",
            "F11", "F12", "F13", "F14", "F15", "F16", "F17", "F18", "F19", "F20",
    };

    // Array de nombres de medicamentos para elegir aleatoriamente
    private static String[] NOM_MEDICAMENTOS = {
            "M01", "M02", "M03", "M04", "M05",
            "M06", "M07", "M08", "M09", "M10",
            "M11", "M12", "M13", "M14", "M15",
            "M16", "M17", "M18", "M19", "M20",
            "M21", "M22", "M23", "M24", "M25",
            "M26", "M27", "M28", "M29", "M30",
            "M31", "M32", "M33", "M34", "M35",
            "M36", "M37", "M38", "M39", "M40"

    };


    // numMed Número de medicamentos distintos que tengo
    public static int numMed = NOM_MEDICAMENTOS.length;

    // me crea un objeto de un tipo de medicamenteo indicado por cod
    // resto de datos aleatorios
    public Medicamento(int cod) {
        Random rand = new Random();
        this.nombre = NOM_MEDICAMENTOS[cod];
        this.id = rand.nextInt(100) + 1; // ID aleatorio entre 1 y 100
        this.indicaciones = "Tomar cada " + (rand.nextInt(12) + 1) * 2 + " horas"; // Frase de indicaciones aleatoria
        this.nombreFarmaceutica = NOMBRES_FARMACEUTICAS[rand.nextInt(NOMBRES_FARMACEUTICAS.length)]; // Nombre de farmacéutica aleatorio
        this.necesitaReceta = rand.nextBoolean(); // Estado de receta aleatorio

    }

    public Medicamento(String nombre) {
        Random rand = new Random();
        this.nombre = nombre;
        this.id = rand.nextInt(100) + 1; // ID aleatorio entre 1 y 100
        this.indicaciones = "Tomar cada " + (rand.nextInt(12) + 1) * 2 + " horas"; // Frase de indicaciones aleatoria
        this.nombreFarmaceutica = NOMBRES_FARMACEUTICAS[rand.nextInt(NOMBRES_FARMACEUTICAS.length)]; // Nombre de farmacéutica aleatorio
        this.necesitaReceta = rand.nextBoolean(); // Estado de receta aleatorio

    }

        // Getters y setters

    public int getId() {
            return id;
        }

    public String getNombreFarmaceutica() {
            return nombreFarmaceutica;
        }

    public String getNombre() {
            return nombre;
        }

    @Override
    public String toString() {
        return "[" +
                nombre + '-' + //
                id + '-' +
                nombreFarmaceutica + //
                ']';
    }


}

