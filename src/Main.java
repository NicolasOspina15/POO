//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //CONSTRUCTOR VACIO
        Animal a1 = new Animal();

        a1.setNombre("LULU");
        a1.setEspecie("MAMIFERO");
        a1.setTamano(2.8);
        a1.setGenero("FEMENINO");

        System.out.println(a1.toString());
        System.out.println(a1.calcularTamano(a1.getTamano()));


        Animal a2 = new Animal("NICOLAS", "CARNIVORO", 1.8, "MASCULINO");
        System.out.println(a2.toString());
        System.out.println(a2.calcularTamano(a2.getTamano()));


        Animal a3 = new Animal("SANTIAGO", "MASCULINO");
        System.out.println(a3.toString());





        System.out.println("LOS NOMBRES DE LOS ANIMALES SON: ");
        System.out.println(a1.getNombre());
        System.out.println(a2.getNombre());
        System.out.println(a3.getNombre());

    }
}