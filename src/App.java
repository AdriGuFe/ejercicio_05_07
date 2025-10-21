public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la clave de la caja fuerte ");
        int intentos = 0;
        int clave = 0;
        do {
            try {
                clave = Integer.parseInt(System.console().readLine());
                intentos += 1;
                if (clave != 8888) {
                    System.out.println("Clave incorrecta");
                } else {
                    System.out.println("Ha abierto la caja fuerte");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error. Entrada no válida.");
            } catch (Exception e) {
                System.out.println("Error inesperado.");
            }
        } while (clave != 8888 && intentos < 4);
        if (clave != 8888)
            System.out.println("Lo siento, ha agotado las 4 oportunidades");
    }
}

