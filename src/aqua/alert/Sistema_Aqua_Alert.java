package aqua.alert;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Sistema_Aqua_Alert {
    public static void main(String[] args) throws SQLException {
        
        Scanner sc = new Scanner(System.in);
        Example_Query_AquaAlert dao = new Example_Query_AquaAlert();

        // ── AGRICULTOR ──────────────────────────────────────
        System.out.println("=== REGISTRO DE AGRICULTOR ===");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt(); sc.nextLine();
        System.out.print("Cultivo: ");
        String cultivo = sc.nextLine();
        System.out.print("Hectáreas: ");
        double hectareas = sc.nextDouble(); sc.nextLine();

        Agricultor agricultor1 = new Agricultor(nombre, edad, cultivo, hectareas, true);
        agricultor1.monitorearCultivo();
        agricultor1.recibirAlerta();
        System.out.println(agricultor1);
        dao.insertarAgricultor(agricultor1); // ← guarda en BD

        // ── SENSOR ──────────────────────────────────────────
        System.out.println("\n=== REGISTRO DE SENSOR ===");
        System.out.print("Tipo de sensor: ");
        String tipo = sc.nextLine();
        System.out.print("Valor de pH detectado: ");
        double ph = sc.nextDouble(); sc.nextLine();

        Sensor_Ph sensor1 = new Sensor_Ph(tipo, true, ph);
        System.out.println("Tipo: " + sensor1.getTipo());
        System.out.println("Valor detectado: " + sensor1.getValorDetectado());

        // ── TANQUE ──────────────────────────────────────────
        System.out.println("\n=== REGISTRO DE TANQUE ===");
        System.out.print("Capacidad máxima (litros): ");
        double capacidad = sc.nextDouble();
        System.out.print("Nivel actual (litros): ");
        double nivel = sc.nextDouble();
        System.out.print("Radio (metros): ");
        double radio = sc.nextDouble();
        System.out.print("Altura (metros): ");
        double altura = sc.nextDouble(); sc.nextLine();

        Tanque tanque1 = new Tanque(capacidad, nivel, radio, altura);
        System.out.println("Capacidad: " + tanque1.getCapacidadMaximaLitros() + " L");
        System.out.println("Nivel actual: " + tanque1.getNivelActualLitros() + " L");

        // ── AGUA ─────────────────────────────────────────────
        Agua agua1 = new Agua(nivel);
        System.out.println("Agua para llenar tanque: " + 
            agua1.CalcularAguaParaLlenar(tanque1) + " L");

        // ── ALERTA ───────────────────────────────────────────
        System.out.println("\n=== REGISTRO DE ALERTA ===");
        System.out.print("Tipo de alerta: ");
        String tipoAlerta = sc.nextLine();
        System.out.print("Ubicación: ");
        String ubicacion = sc.nextLine();

        Alerta alerta1 = new Alerta(tipoAlerta, ubicacion, false);
        alerta1.activar();
        alerta1.mostrarInformacion();

        // ── CONEXIÓN ─────────────────────────────────────────
        Connection con = Conexion.conectar();
        if (con != null) {
            System.out.println("\n✅ Base de datos conectada y lista");
        } else {
            System.out.println("\n❌ Falló la conexión");
        }

        sc.close();
    }
}