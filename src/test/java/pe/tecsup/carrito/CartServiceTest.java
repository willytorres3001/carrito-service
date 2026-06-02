package pe.tecsup.carrito;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CartService - Reglas de Negocio del Carrito")
class CartServiceTest {

    private CartService cart;

    @BeforeEach
    void setUp() {
        cart = new CartService(); // Garantiza un estado limpio y aislado antes de cada prueba
    }

    @Test
    @DisplayName("R1: Carrito vacío tiene total = 0.0")
    void getTotal_carritoVacio_retornaCero() {
        // Arrange
        // Act
        double total = cart.getTotal();
        // Assert
        assertEquals(0.0, total, 0.001);
    }

    @Test
    @DisplayName("R2: Agregar un producto suma su precio al total")
    void addProduct_unProducto_totalIgualAlPrecio() {
        // Arrange
        Product laptop = new Product("Laptop", 850.0);
        // Act
        cart.addProduct(laptop);
        // Assert
        assertEquals(850.0, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("R3: Agregar el mismo producto dos veces duplica su contribución")
    void addProduct_mismoProductoDosVeces_totalEsDoble() {
        // Arrange
        Product mouse = new Product("Mouse", 25.0);
        // Act
        cart.addProduct(mouse);
        cart.addProduct(mouse);
        // Assert
        assertEquals(50.0, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("R4: No se puede agregar un producto con precio negativo")
    void addProduct_precioNegativo_lanzaIllegalArgumentException() {
        // Arrange
        Product invalido = new Product("Item inválido", -10.0);
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct(invalido));
    }

    @Test
    @DisplayName("R5: No se puede agregar un producto nulo")
    void addProduct_productoNulo_lanzaNullPointerException() {
        // Arrange & Act & Assert
        assertThrows(NullPointerException.class, () -> cart.addProduct(null));
    }

    @Test
    @DisplayName("R6: Aplicar descuento del 10% si el total supera 100.0")
    void getTotalWithDiscount_totalMayorACien_aplicaDescuento() {
        // Arrange
        cart.addProduct(new Product("TV", 120.0));
        // Act
        double totalConDescuento = cart.getTotalWithDiscount();
        // Assert
        assertEquals(108.0, totalConDescuento, 0.001);
    }

    @Test
    @DisplayName("R7: El descuento no aplica si el total es exactamente 100.0")
    void getTotalWithDiscount_totalExactamenteCien_sinDescuento() {
        // Arrange
        cart.addProduct(new Product("Audífonos", 100.0));
        // Act
        double totalConDescuento = cart.getTotalWithDiscount();
        // Assert
        assertEquals(100.0, totalConDescuento, 0.001);
    }

    @Test
    @DisplayName("R8: Eliminar un producto existente reduce el total correctamente")
    void removeProduct_productoExistente_totalSeReduce() {
        // Arrange
        Product libro = new Product("Libro", 40.0);
        cart.addProduct(libro);
        cart.addProduct(new Product("Cuaderno", 15.0));
        // Act
        cart.removeProduct(libro);
        // Assert
        assertEquals(15.0, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("R9: Eliminar un producto que no existe no lanza excepción")
    void removeProduct_productoNoExiste_sinExcepcion() {
        // Arrange
        Product fantasma = new Product("Fantasma", 99.0);
        // Act & Assert
        assertDoesNotThrow(() -> cart.removeProduct(fantasma));
    }

    // --- RETOS ADICIONALES (Reglas R10, R11 y R12 para nota de excelencia) ---

    @Test
    @DisplayName("R10: El carrito no puede tener más de 10 productos distintos")
    void addProduct_masDeDiezProductosDistintos_lanzaIllegalStateException() {
        // Arrange
        for (int i = 1; i <= 10; i++) {
            cart.addProduct(new Product("Producto " + i, 10.0));
        }
        Product undecimo = new Product("Producto 11", 10.0);
        // Act & Assert
        assertThrows(IllegalStateException.class, () -> cart.addProduct(undecimo));
    }

    @Test
    @DisplayName("R11: Retorna la cantidad de productos totales en el carrito")
    void getProductCount_conProductos_retornaCantidadCorrecta() {
        // Arrange
        cart.addProduct(new Product("Item 1", 10.0));
        cart.addProduct(new Product("Item 1", 10.0));
        // Act
        int count = cart.getProductCount();
        // Assert
        assertEquals(2, count);
    }

    @Test
    @DisplayName("R12: Vaciar el carrito deja los productos en cero y el total en 0.0")
    void clear_carritoConProductos_vaciaCarritoYTotalCero() {
        // Arrange
        cart.addProduct(new Product("Item", 50.0));
        // Act
        cart.clear();
        // Assert
        assertAll(
                () -> assertEquals(0.0, cart.getTotal(), 0.001),
                () -> assertEquals(0, cart.getProductCount()));
    }
}