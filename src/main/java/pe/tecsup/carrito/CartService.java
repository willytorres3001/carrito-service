package pe.tecsup.carrito;

import java.util.ArrayList;
import java.util.List;

public class CartService {
    private final List<Product> products = new ArrayList<>();

    // Constantes técnicas para evitar "números mágicos" (Fase de Refactorización)
    private static final double DISCOUNT_RATE = 0.10;
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final int MAX_DISTINCT_PRODUCTS = 10;

    public double getTotal() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new NullPointerException("No se puede agregar un producto nulo");
        }
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo: " + product.getPrice());
        }

        // Regla R10: Controlar volumen de ítems diferentes antes del almacenamiento
        boolean yaExiste = products.contains(product);
        long productosDistintos = products.stream().distinct().count();

        if (!yaExiste && productosDistintos >= MAX_DISTINCT_PRODUCTS) {
            throw new IllegalStateException(
                    "El carrito no puede tener más de " + MAX_DISTINCT_PRODUCTS + " productos distintos.");
        }

        products.add(product);
    }

    public double getTotalWithDiscount() {
        double total = getTotal();
        if (total > DISCOUNT_THRESHOLD) {
            return total * (1 - DISCOUNT_RATE);
        }
        return total;
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    // Regla R11: Cantidad global en el arreglo
    public int getProductCount() {
        return products.size();
    }

    // Regla R12: Reset del estado interno
    public void clear() {
        products.clear();
    }
}