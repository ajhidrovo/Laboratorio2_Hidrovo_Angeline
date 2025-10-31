package com.company.main;

/**
 * Representa un producto electrónico dentro del inventario.
 * Hereda atributos generales  y añade
 * un atributo correspondiente a los meses de garantía.
 */
public class ProductoElectronico extends Producto {

    private int MesesDeGarantia;

    /**
     * Constructor para inicializar un producto electrónico.
     *
     * @param MesesDeGarantia Cantidad de meses que cubre la garantía (no puede ser negativo)
     * @param codigo Código único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad disponible en inventario
     */
    public ProductoElectronico(int MesesDeGarantia, String codigo, String nombre, double precio, int stock) {
        super(codigo, nombre, precio, stock);
        this.MesesDeGarantia = MesesDeGarantia;
    }

    /**
     * @return Cantidad de meses de garantía del producto electrónico
     */
    public int getMesesDeGarantia() {
        return MesesDeGarantia;
    }

    /**
     * Establece los meses de garantía del producto electrónico.
     *
     * @param MesesDeGarantia Meses de garantía (no puede ser negativo)
     * @throws IllegalArgumentException Si los meses son menores a 0
     */
    public void setMesesDeGarantia(int MesesDeGarantia) {
        if (MesesDeGarantia < 0) {
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        }
        this.MesesDeGarantia = MesesDeGarantia;
    }

    /**
     * Representación del producto electrónico como texto, incluyendo garantía.
     *
     * @return Cadena con detalles del producto
     */
    @Override
    public String toString() {
        return getDetalleBase() + ", Meses de Garantia: " + getMesesDeGarantia();
    }
}
