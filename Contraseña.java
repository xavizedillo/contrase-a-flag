import java.util.Scanner;

public class Contraseña {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        boolean bandera = false;
        String usuario = "TACOS DE BIRRIA";
        int contraseña = 243524;

        System.out.println("Ingrese el usuario:");
        String pruebaUsuario = sc.nextLine();

         System.out.println("Ingrese la contraseña:");
        int pruebaContraseña = sc.nextInt();

        if (usuario.equals(pruebaUsuario) && contraseña == pruebaContraseña){
            bandera = true;
        }

        if (bandera == true){
            System.out.println("Acceso permitido");
        } else{
             System.out.println("Acceso no permitido");
        }
        


    }
}