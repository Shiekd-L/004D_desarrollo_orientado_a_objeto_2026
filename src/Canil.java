public class Canil {

    public static void main(String[] args) {
        System.out.println("*****Bienvenido al Canil******");

        Perro perro_del_profe = new Perro();
        perro_del_profe.nombre = "gibli";
        perro_del_profe.edad = 6;
        perro_del_profe.peso = 40;
        perro_del_profe.tiene_vacuna = false;

        Perro perro_de_mi_casa = new Perro();
        perro_de_mi_casa.nombre = "Katana";
        perro_de_mi_casa.edad = 4;
        perro_de_mi_casa.peso = 20;
        perro_de_mi_casa.tiene_vacuna = false;

        if (perro_del_profe.edad > 2){
            System.out.println("es mayor de 2 años");
        }
        else {
            System.out.println("es menor de 2");
        }


        System.out.println("Gracias por su visita");
    }


}
