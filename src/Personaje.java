public class Personaje {
    String nombre;
    String apellido;
    private int vida;
    boolean esta_vivo = true;
    private int edad;
    public void validarNombre(String nombre ){
        nombre = nombre.toUpperCase();
        if (nombre.length() < 1) {
            System.out.print("El nombre del personaje no puede quedar vacio");
        }
        switch (nombre) {
            case "WEON":
                this.nombre = "****";
                break;
            case "ESTUPIDO":
                this.nombre = "****";
                break;
            case "SOPENKO":
                this.nombre = "****";
                break;
            case "SOPENCO":
                this.nombre = "****";
                break;
            case "IDIOTA":
                this.nombre = "****";
                break;
        
            default:
                this.nombre = nombre;
                break;
        }
    }
    public String mostrarNombre(){
        return this.nombre;
    }


    public void ingresaredad(int edad){
        if (edad < 0){
            System.out.println("la edad no puede ser negativo , tendra 18 ");
            this.edad = 18;
        }else{
            this.edad = edad;
        }

    }
    public void setearVida(int vida){
        if (vida < 0){
            this.vida = 0;
        }else{
            this.vida = vida;
        }
    }
    public int verVida(){
        return this.vida;
    } 

   public void trabajar(){

    System.out.println("chambeando");
   }
}