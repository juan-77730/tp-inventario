package com.inventory.smart.service;

import com.inventory.smart.dto.*;
import java.util.List;

public interface InventarioService {
    // Categorías
    CategoriaResponse crearCategoria(CategoriaRequest request);
    List<CategoriaResponse> listarCategorias();
    CategoriaResponse obtenerCategoriaPorId(Long id);
    void eliminarCategoria(Long id);

    // Productos
    ProductoResponse crearProducto(ProductoRequest request);
    List<ProductoResponse> listarProductos();
    ProductoResponse obtenerProductoPorId(Long id);
    ProductoResponse actualizarProducto(Long id, ProductoRequest request);
    void eliminarProducto(Long id);
    List<ProductoResponse> buscarProductosPorNombre(String nombre);

    // Movimientos y Reportes
    MovimientoResponse registrarMovimiento(MovimientoRequest request);
    List<MovimientoResponse> obtenerHistorialProducto(Long productoId);
    List<AlertaStockResponse> verificarAlertasStock();
}
