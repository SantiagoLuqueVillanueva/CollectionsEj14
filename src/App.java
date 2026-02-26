import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<String, Double> productos = new HashMap<>();

        productos.put("Avena", 2.21);
        productos.put("Garbanzo", 2.39);
        productos.put("Tomate", 1.59);
        productos.put("Jengibre", 3.13);
        productos.put("Quinoa", 4.50);
        productos.put("Guisantes", 1.60);

        ArrayList<String> productosComprados = new ArrayList<>();
        ArrayList<Integer> cantidadComprada = new ArrayList<>();

        String productoEntrada;

        while (true) {
            productoEntrada = System.console().readLine("Producto: ").toLowerCase();

            if (productoEntrada.equals("fin")) {
                break;
            }

            int cantidad = Integer.parseInt(System.console().readLine("Cantidad: "));

            productosComprados.add(productoEntrada);
            cantidadComprada.add(cantidad);
        }

        double totalSuma = 0.0;

        for (int i = 0; i < productosComprados.size(); i++) {
            String prod = productosComprados.get(i);
            int cant = cantidadComprada.get(i);

            double precioUnidad = productos.get(prod);

            double subtotal = precioUnidad * cant;
            totalSuma += subtotal;

        }


    }
}
