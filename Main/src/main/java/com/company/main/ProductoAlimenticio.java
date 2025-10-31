package com.company.main;

/**
 * Representa un producto alimenticio dentro del inventario.
 * correspondiente a la fecha de caducidad del producto.
 */
public class ProductoAlimenticio extends Producto {

    private String FechaDeCaducidad;

    /**
     * Constructor para crear un producto alimenticio con todos los datos necesarios.
     *
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad disponible en inventario
     * @param FechaDeCaducidad Fecha de caducidad en formato YYYY-MM-DD
     */
    public ProductoAlimenticio(String codigo, String nombre, double precio, int stock, String FechaDeCaducidad) {
        super(codigo, nombre, precio, stock);
        this.FechaDeCaducidad = FechaDeCaducidad;
    }

    /**
     * @return Fecha de caducidad del producto
     */
    public String getFechaDeCaducidad() {
        return FechaDeCaducidad;
    }

    /**
     * Establece y valida la fecha de caducidad del producto.
     *
     * @param FechaDeCaducidad Nueva fecha en formato válido
     * @throws InventarioException Si la fecha indica que el producto está caducado
     * @throws IllegalArgumentException Si la fecha es nula o vacía
     */
    public void setFechaDeCaducidad(String FechaDeCaducidad) throws InventarioException {
        if (FechaDeCaducidad == null || FechaDeCaducidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha de caducidad no puede estar vacía.");
        }
        if (FechaDeCaducidad.compareTo("2024-12-20") < 0) {
            throw new InventarioException("El producto está caducado");
        }
        this.FechaDeCaducidad = FechaDeCaducidad;
    }

    /**
     * Representación del producto alimenticio incluyendo su fecha de caducidad.
     *
     * @return Cadena con información detallada del producto
     */
    @Override
    public String toString() {
        return getDetalleBase() + ", Fecha de Caducidad: " + getFechaDeCaducidad();
    }
}
