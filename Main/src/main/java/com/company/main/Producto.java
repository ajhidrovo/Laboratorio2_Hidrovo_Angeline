package com.company.main;

/**
 * Clase abstracta que representa un producto  del inventario.
 * Contiene información común como código, nombre, precio y stock.
 * También controla la cantidad de productos creados.
 */
public abstract class Producto {
    
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private static int contadorProductos = 0;

    /**
     * Constructor para inicializar un producto.
     *
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto (mayor que 0)
     * @param stock Stock inicial
     */
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        contadorProductos++;
    }

    /**
     * @return Código del producto
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece un nuevo código para el producto.
     *
     * @param codigo Código del producto
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * @return Nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece un nuevo nombre del producto.
     *
     * @param nombre Nombre del producto (no vacío)
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    /**
     * @return Precio del producto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     *
     * @param precio Nuevo precio del producto
     * @throws IllegalArgumentException si el precio es negativo o cero
     */
    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    /**
     * @return Número total de productos creados
     */
    public static int getContadorProductos() {
        return contadorProductos;
    }

    /**
     * @return Stock actual del producto
     */
    public int getStock() {
        return stock;
    }

    /**
     * Establece el stock del producto.
     *
     * @param stock Cantidad disponible
     * @throws StockInsuficienteException si el stock es 0 o menor
     */
    public void setStock(int stock) throws StockInsuficienteException {
        if (stock <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        this.stock = stock;
    }

    /**
     * Realiza la venta de una cantidad del producto.
     *
     * @param cantidad Cantidad solicitada
     * @throws IllegalArgumentException si la cantidad es negativa o cero
     * @throws StockInsuficienteException si la cantidad es mayor al stock disponible
     */
    public void Vender(int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (cantidad > getStock()) {
            throw new StockInsuficienteException(
                "Stock insuficiente para " + getNombre() + " Disponibles: " + getStock()
            );
        }
        this.stock -= cantidad;
    }

    /**
     * Muestra información detallada según categorías de precio.
     * Método orientado a refactorización futura.
     */
    public void mostrarInfoCompleja() {
        System.out.println("***********************");
        System.out.println("--- DETALLE PRODUCTO ---");
        System.out.println("ID: " + getCodigo());
        System.out.println("Nombre: " + getNombre());

        if (getPrecio() > 100) {
            System.out.println("PRECIO (ALTO): " + getPrecio());
        } else if (getPrecio() > 50 && getPrecio() <= 100) {
            System.out.println("PRECIO (MEDIO): " + getPrecio());
        } else {
            System.out.println("PRECIO (BAJO): " + getPrecio());
        }

        System.out.println("***********************");
    }

    /**
     * @return Información base del producto en una sola línea
     */
    protected String getDetalleBase() {
        return "Codigo: " + getCodigo() + ", Nombre: " + getNombre() +
               ", Precio: " + getPrecio() + "Stock:" + getStock();
    }

    /**
     * Representación en texto del producto.
     *
     * @return Cadena con los datos básicos del producto
     */
    @Override
    public String toString() {
        return getDetalleBase();
    }
}
