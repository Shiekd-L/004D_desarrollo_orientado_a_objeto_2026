public class Personaje {
    String nombre;
    String apellido;
    private int vida;
    boolean esta_vivo = true;
    private int edad;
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

}