public class Animal {
    //ATRIBUTOS DE LA CLASE


    private String nombre;
    private String especie;
    private Double tamano;
    private String genero;

    //COMSTRUCTOR VACIO
    public Animal() {
    }
    //CONSTRUCTOR CON PARAMETROS


    public Animal(String nombre, String especie, Double tamano, String genero) {
        this.nombre = nombre;
        this.especie = especie;
        this.tamano = tamano;
        this.genero = genero;
    }
// CONSTRUCTOR CON NOMBRE Y GENERO

    public Animal(String nombre, String genero) {
        this.nombre = nombre;
        this.genero = genero;
    }


    // GETTER - SETTER

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public Double getTamano() {
        return tamano;
    }

    public void setTamano(Double tamano) {
        this.tamano = tamano;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    //METODO TOSTRING

    @Override
    public String toString() {
        return "Animal{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", tamano=" + tamano +
                ", genero='" + genero + '\'' +
                '}';
    }

    // METODOS PRIPIOS

    public String calcularTamano(double t){
        if (t>5) {
            return "ANIMAL GRANDE";
        } else if (t<=54 && t>=3) {
            return "ANIMAL MEDIANO";
        } else if (t<3) {
            return "ANIMAL PEQUEÑO";
        }
        return null;
    }
}
