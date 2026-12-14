//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    String Escuadron;
    int opcion = 0;

    do {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Crear escuadron.");
        System.out.println("2. Crear y Asignar piloto a un escuadrón.");
        System.out.println("3. Mostrar el número total de personal de la flota.");
        System.out.println("4. Mostrar información de un escuadrón (por código)");
        System.out.println("5. Mostrar información de todos los escuadrones.");
        System.out.println("6. Mostrar información de toda la flota. ");
        System.out.println("7. Mostrar estadísticas de la flota.");
        System.out.println("8. Promocionar a un piloto");
        System.out.println("9. Mover un piloto a la reserva.");
        System.out.println("10.  Salir de la aplicación.");
        System.out.print("Elige opcion: ");


        switch (opcion) {
            case 1 -> {
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Pilotos: ");
                String pilotos = sc.nextLine();
                Escuadron = String.valueOf(new Escuadron(nombre, pilotos));
            }
            case 2 ->{}
            case 3 ->{}
            case 4 ->{}
            case 5 ->{}
            case 6 ->{}
            case 7 ->{}
            case 8 ->{}
            case 9 ->{}
            case 10 -> System.out.println("Saliendo...");
        }

    }while (opcion != 10) ;

    sc.close();
}

