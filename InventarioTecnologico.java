
import java.util.Scanner;

public class InventarioTecnologico {

    Scanner sc = new Scanner(System.in);

    final int MAX = 100;

    String[] codigos = new String[MAX];
    String[] nombres = new String[MAX];
    String[][] detalles = new String[MAX][3];
    String[] estados = new String[MAX];

    int total = 0;

    public static void main(String[] args) {

        InventarioTecnologico sistema = new InventarioTecnologico();

        int opcion;

        do {

            System.out.println(" SISTEMA DE INVENTARIO TECNOLOGICO");
System.out.println("1. Registrar equipo");
System.out.println("2. Mostrar inventario");
System.out.println("3. Buscar equipo por codigo");
System.out.println("4. Actualizar estado");
System.out.println("5. Contar equipos por estado");
System.out.println("6. Eliminar equipo");
System.out.println("7. Salir");

opcion = sistema.leerOpcion();

switch (opcion) {

    case 1:
        sistema.registrarEquipo();
        break;

    case 2:
        sistema.mostrarInventario();
        break;

    case 3:
        sistema.buscarEquipo();
        break;

    case 4:
        sistema.actualizarEstado();
        break;

    case 5:
        sistema.contarPorEstado();
        break;

    case 6:
        sistema.eliminarEquipo();
        break;

    case 7:
        System.out.println("Gracias por utilizar el sistema.");
        break;

    default:
        System.out.println("Opcion no valida.");
}

        } while (opcion != 7);

        sistema.sc.close();
    }

    
    public void registrarEquipo() {

        if (total >= MAX) {
            System.out.println("El inventario esta lleno.");
            return;
        }

        System.out.println(" REGISTRO DE EQUIPO ");

        String codigo;

        do {
            codigo = leerTexto("Ingrese el codigo: ");

            if (buscarIndice(codigo) != -1) {
                System.out.println("Error: el codigo ya existe.");
            }

        } while (buscarIndice(codigo) != -1);

        codigos[total] = codigo;

        nombres[total] = leerTexto("Nombre del equipo: ");

        detalles[total][0] = leerTexto("Tipo de equipo: ");

        detalles[total][1] = leerTexto("Marca: ");

        detalles[total][2] = leerTexto("Ubicacion: ");

        estados[total] = seleccionarEstado();

        total++;

        System.out.println("Equipo registrado correctamente.");
    }

    
    public void mostrarInventario() {

        System.out.println(" INVENTARIO TECNOLOGICO ");

        if (total == 0) {
            System.out.println("No hay equipos registrados.");
            return;
        }

        for (int i = 0; i < total; i++) {

            System.out.println("Equipo #" + (i + 1));
            System.out.println("Codigo: " + codigos[i]);
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Tipo: " + detalles[i][0]);
            System.out.println("Marca: " + detalles[i][1]);
            System.out.println("Ubicacion: " + detalles[i][2]);
            System.out.println("Estado: " + estados[i]);
        }
    }

    
    public void buscarEquipo() {

        System.out.println(" BUSCAR EQUIPO ");

        String codigo = leerTexto("Ingrese el codigo del equipo: ");

        int indice = buscarIndice(codigo);

        if (indice == -1) {
            System.out.println("Equipo no encontrado.");
        } else {

            System.out.println("Equipo encontrado:");
            System.out.println("Codigo: " + codigos[indice]);
            System.out.println("Nombre: " + nombres[indice]);
            System.out.println("Tipo: " + detalles[indice][0]);
            System.out.println("Marca: " + detalles[indice][1]);
            System.out.println("Ubicacion: " + detalles[indice][2]);
            System.out.println("Estado: " + estados[indice]);
        }
    }

    
    public void actualizarEstado() {

        System.out.println(" ACTUALIZAR ESTADO ");

        String codigo = leerTexto("Ingrese el codigo del equipo: ");

        int indice = buscarIndice(codigo);

        if (indice == -1) {
            System.out.println("Equipo no encontrado.");
            return;
        }

        System.out.println("Estado actual: " + estados[indice]);

        estados[indice] = seleccionarEstado();

        System.out.println("Estado actualizado correctamente.");
    }

    
    public void contarPorEstado() {

        int disponibles = 0;
        int mantenimiento = 0;
        int danados = 0;

        for (int i = 0; i < total; i++) {

            if (estados[i].equals("DISPONIBLE")) {
                disponibles++;
            } else if (estados[i].equals("EN MANTENIMIENTO")) {
                mantenimiento++;
            } else if (estados[i].equals("DANADO")) {
                danados++;
            }
        }

        System.out.println(" RESUMEN DEL INVENTARIO ");
        System.out.println("Total de equipos: " + total);
        System.out.println("Disponibles: " + disponibles);
        System.out.println("En mantenimiento: " + mantenimiento);
        System.out.println("Danados: " + danados);
    }

    public void eliminarEquipo() {

    System.out.println(" ELIMINAR EQUIPO ");

    if (total == 0) {
        System.out.println("No hay equipos registrados.");
        return;
    }

    String codigo = leerTexto("Ingrese el codigo del equipo: ");

    int indice = buscarIndice(codigo);

    if (indice == -1) {
        System.out.println("Equipo no encontrado.");
        return;
    }

    for (int i = indice; i < total - 1; i++) {

        codigos[i] = codigos[i + 1];

        nombres[i] = nombres[i + 1];

        detalles[i][0] = detalles[i + 1][0];
        detalles[i][1] = detalles[i + 1][1];
        detalles[i][2] = detalles[i + 1][2];

        estados[i] = estados[i + 1];
    }

    total--;

    System.out.println("Equipo eliminado correctamente.");
}

    
    public int buscarIndice(String codigo) {

        for (int i = 0; i < total; i++) {

            if (codigos[i].equalsIgnoreCase(codigo)) {
                return i;
            }
        }

        return -1;
    }

    
    public String seleccionarEstado() {

        int opcion;

        do {
            System.out.println("Seleccione el estado:");
            System.out.println("1. DISPONIBLE");
            System.out.println("2. EN MANTENIMIENTO");
            System.out.println("3. DANADO");

            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    return "DISPONIBLE";

                case 2:
                    return "EN MANTENIMIENTO";

                case 3:
                    return "DANADO";

                default:
                    System.out.println("Estado no valido.");
            }

        } while (true);
    }

    
    public String leerTexto(String mensaje) {

        String texto;

        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Este campo no puede estar vacio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

   
    public int leerOpcion() {

        while (true) {

            System.out.print("Seleccione una opcion: ");

            String entrada = sc.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}

    

