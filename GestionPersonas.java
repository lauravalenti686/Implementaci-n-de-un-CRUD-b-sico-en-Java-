import java.util.Scanner;
public class GestionPersonas {
 

    static final int CAPACIDAD = 100;
    static Persona[] personas  = new Persona[CAPACIDAD];
    static int       total     = 0;     
    static Scanner   sc        = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        System.out.println(" SISTEMA DE GESTIÓN DE PERSONAS");
        
        do {
            mostrarMenu();
            opcion = leerEntero("  Seleccione una opción: ");
 
            switch (opcion) {
                case 1 -> registrarPersona();
                case 2 -> consultarPersona();
                case 3 -> actualizarPersona();
                case 4 -> eliminarPersona();
                case 5 -> listarPersonas();
                case 0 -> System.out.println("\n  ¡Hasta luego!\n");
                default -> System.out.println("\n Opción no válida. Intente de nuevo.\n");
            }
 
        } while (opcion != 0);
 
        sc.close();
    }
    
    static void mostrarMenu() {
        System.out.println("\n");
        System.out.println("             MENÚ PRINCIPAL           ");
        System.out.println("");
        System.out.println(" 1. Registrar persona                ");
        System.out.println(" 2. Consultar persona                ");
        System.out.println(" 3. Actualizar persona               ");
        System.out.println(" 4. Eliminar persona                 ");
        System.out.println(" 5. Listar todas las personas        ");
        System.out.println(" 0. Salir                            ");
        System.out.println("");
    }
 
    
    //  Registrar
    static void registrarPersona() {
        System.out.println("\n REGISTRAR PERSONA");
 
        if (total >= CAPACIDAD) {
            System.out.println("No se pueden registrar más personas.");
            return;
        }
        String doc = leerTexto("  Documento de identidad : ");
        if (buscarIndice(doc) != -1) {
            System.out.println(" Ya existe una persona con ese documento.");
            return;
        }
 
        String nombre = leerTexto("  Nombre completo        : ");
        int    edad   = leerEntero("  Edad                   : ");
        double sueldo = leerDouble("  Sueldo                  : ");
        char   sexo   = leerSexo();
 
        personas[total] = new Persona(nombre, edad, sueldo, doc, sexo);
        total++;
 
        System.out.println("\n  Persona registrada exitosamente.");
    }
 
    //  Buscar persona por documento
    static void consultarPersona() {
        System.out.println("\n CONSULTAR PERSONA ");
 
        String doc   = leerTexto("  Ingrese el documento a buscar: ");
        int    index = buscarIndice(doc);
 
        if (index == -1) {
            System.out.println(" No se encontró ninguna persona con ese documento.");
        } else {
          
            System.out.println(personas[index]);
         
        }
    }

    //   Actualizar  persona
    static void actualizarPersona() {
        System.out.println("\n ACTUALIZAR PERSONA");
 
        String doc   = leerTexto("  Ingrese el documento a actualizar: ");
        int    index = buscarIndice(doc);
 
        if (index == -1) {
            System.out.println("No se encontró ninguna persona con ese documento.");
            return;
        }
 
        Persona p = personas[index];
        System.out.println("\n  Datos actuales:");
        System.out.println(p);
        System.out.println("\n  (Deje el campo en blanco para conservar el valor actual)");
 
        // Nombre
        System.out.print("  Nuevo nombre [" + p.getNombre() + "]: ");
        String nombre = sc.nextLine().trim();
        if (!nombre.isEmpty()) p.setNombre(nombre);
 
        // Edad
        System.out.print("  Nueva edad [" + p.getEdad() + "]: ");
        String edadStr = sc.nextLine().trim();
        if (!edadStr.isEmpty()) {
            try { p.setEdad(Integer.parseInt(edadStr)); }
            catch (NumberFormatException e) { System.out.println(" Edad no válida."); }
        }
 
        // Sueldo
        System.out.print("  Nuevo sueldo [" + p.getSueldo() + "]: ");
        String sueldoStr = sc.nextLine().trim();
        if (!sueldoStr.isEmpty()) {
            try { p.setSueldo(Double.parseDouble(sueldoStr)); }
            catch (NumberFormatException e) { System.out.println("Sueldo no válido."); }
        }
 
        // Sexo
        System.out.print("  Nuevo sexo M/F [" + p.getSexo() + "]: ");
        String sexoStr = sc.nextLine().trim().toUpperCase();
        if (!sexoStr.isEmpty()) {
            if (sexoStr.equals("M") || sexoStr.equals("F")) {
                p.setSexo(sexoStr.charAt(0));
            } else {
                System.out.println(" Sexo no válido.");
            }
        }
 
        System.out.println("\n  Persona actualizada exitosamente.");
    }
    // Eliminar
    static void eliminarPersona() {
        System.out.println("\n ELIMINAR PERSONA");
 
        String doc   = leerTexto("  Ingrese el documento a eliminar: ");
        int    index = buscarIndice(doc);
 
        if (index == -1) {
            System.out.println(" No se encontró ninguna persona con ese documento.");
            return;
        }
        System.out.println("\n  Se eliminará el siguiente registro:");
        System.out.println(personas[index]);
        System.out.print("\n  ¿Confirma la eliminación? (S/N): ");
        String confirm = sc.nextLine().trim().toUpperCase();
 
        if (!confirm.equals("S")) {
            System.out.println("  Operación cancelada.");
            return;
        }
        for (int i = index; i < total - 1; i++) {
            personas[i] = personas[i + 1];
        }
        personas[total - 1] = null; 
        total--;
 
        System.out.println("\n Persona eliminada exitosamente.");
    }
    //Registros almacenados
    static void listarPersonas() {
        System.out.println("\n LISTADO DE PERSONAS");
 
        if (total == 0) {
            System.out.println("No hay personas registradas.");
            return;
        }
 
        System.out.println("Total registrado:" + total + " / " + CAPACIDAD);
 
        for (int i = 0; i < total; i++) {
            System.out.println("\n  ┌─ Registro #" + (i + 1) + " " + "─".repeat(25));
            System.out.println(personas[i]);
            System.out.println("  └" + "─".repeat(30));
        }
    }
    static int buscarIndice(String documento) {
        for (int i = 0; i < total; i++) {
            if (personas[i].getDocumento().equalsIgnoreCase(documento)) {
                return i;
            }
        }
        return -1;
    }
    static String leerTexto(String mensaje) {
        String valor;
        do {
            System.out.print(mensaje);
            valor = sc.nextLine().trim();
            if (valor.isEmpty()) System.out.println("El campo no puede estar vacío.");
        } while (valor.isEmpty());
        return valor;
    }
    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = Integer.parseInt(sc.nextLine().trim());
                if (valor < 0) { System.out.println("Ingrese un número positivo."); continue; }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(" Ingrese un número entero válido.");
            }
        }
    }
    static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(sc.nextLine().trim());
                if (valor < 0) { System.out.println("Ingrese un valor positivo."); continue; }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un valor numérico válido (use punto decimal).");
            }
        }
    }
    static char leerSexo() {
        while (true) {
            System.out.print("  Sexo (M/F)  : ");
            String entrada = sc.nextLine().trim().toUpperCase();
            if (entrada.equals("M") || entrada.equals("F")) return entrada.charAt(0);
            System.out.println(" Ingrese M para Masculino o F para Femenino.");
        }
    }
}