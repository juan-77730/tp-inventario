package com.inventory.smart.service;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.dto.*;
import com.inventory.smart.exception.*;
import com.inventory.smart.model.*;
import com.inventory.smart.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventarioServiceImpl implements InventarioService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MovimientoRepository movimientoRepository;
    private final StockConfig stockConfig;

    public InventarioServiceImpl(ProductoRepository productoRepository,
                                 CategoriaRepository categoriaRepository,
                                 MovimientoRepository movimientoRepository,
                                 StockConfig stockConfig) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.movimientoRepository = movimientoRepository;
        this.stockConfig = stockConfig;
    }

    @Override
    public CategoriaResponse crearCategoria(CategoriaRequest request) {
        Categoria nueva = new Categoria();
        nueva.setNombre(request.nombre());
        Categoria guardada = categoriaRepository.save(nueva);
        return new CategoriaResponse(guardada.getId(), guardada.getNombre());
    }

    @Override
    public List<CategoriaResponse> listarCategorias() {
        return categoriaRepository.findAll().stream()
                .map(c -> new CategoriaResponse(c.getId(), c.getNombre()))
                .toList();
    }

    @Override
    public CategoriaResponse obtenerCategoriaPorId(Long id) {
        Categoria c = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));
        return new CategoriaResponse(c.getId(), c.getNombre());
    }

    @Override
    public void eliminarCategoria(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Categoría no encontrada con ID: " + id);
        }
        List<Producto> productosAsociados = productoRepository.findByCategoria(id);
        if (!productosAsociados.isEmpty()) {
            throw new BusinessRuleException("No se puede eliminar la categoría porque contiene productos activos.");
        }
        categoriaRepository.deleteById(id);
    }

    @Override
    public ProductoResponse crearProducto(ProductoRequest request) {
        Categoria cat = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("La categoría especificada no existe"));

        Producto p = new Producto();
        p.setNombre(request.nombre());
        p.setDescripcion(request.descripcion());
        p.setPrecio(request.precio());
        p.setStockInicial(request.stockInicial());
        p.setCategoria(cat);

        Producto guardado = productoRepository.save(p);
        return mapToProductoResponse(guardado);
    }

    @Override
    public List<ProductoResponse> listarProductos() {
        return productoRepository.findAll().stream().map(this::mapToProductoResponse).toList();
    }

    @Override
    public ProductoResponse obtenerProductoPorId(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        return mapToProductoResponse(p);
    }

    @Override
    public ProductoResponse actualizarProducto(Long id, ProductoRequest request) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        
        Categoria cat = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("La categoría especificada no existe"));

        p.setNombre(request.nombre());
        p.setDescripcion(request.descripcion());
        p.setPrecio(request.precio());
        p.setCategoria(cat);

        Producto actualizado = productoRepository.save(p);
        return mapToProductoResponse(actualizado);
    }

    @Override
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con ID: " + id);
        }
        productoRepository.deleteById(id);
    }

    @Override
    public List<ProductoResponse> buscarProductosPorNombre(String nombre) {
        return productoRepository.buscarPorNombre(nombre).stream().map(this::mapToProductoResponse).toList();
    }

    @Override
    public MovimientoResponse registrarMovimiento(MovimientoRequest request) {
        Producto prod = productoRepository.findById(request.productoId())
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        TipoMovimiento tipo;
        try {
            tipo = TipoMovimiento.valueOf(request.tipo().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessRuleException("Tipo de movimiento inválido. Use ENTRADA o SALIDA");
        }

        int stockResultante;
        if (tipo == TipoMovimiento.ENTRADA) {
            stockResultante = prod.incrementarStock(request.cantidad());
        } else {
            if (prod.getStock() < request.cantidad()) {
                throw new InsufficientStockException("Stock insuficiente para realizar la salida", prod.getId(), prod.getStock());
            }
            stockResultante = prod.decrementarStock(request.cantidad());
        }

        MovimientoInventario mov = new MovimientoInventario();
        mov.setProductoId(prod.getId());
        mov.setTipo(tipo);
        mov.setCantidad(request.cantidad());
        mov.setStockResultante(stockResultante);
        mov.setMotivo(request.motivo());
        mov.setFecha(LocalDateTime.now());

        MovimientoInventario guardado = movimientoRepository.save(mov);
        productoRepository.save(prod);

        return new MovimientoResponse(
                guardado.getId(), guardado.getProductoId(), guardado.getTipo().name(),
                guardado.getCantidad(), guardado.getStockResultante(), guardado.getMotivo(), guardado.getFecha()
        );
    }

    @Override
    public List<MovimientoResponse> obtenerHistorialProducto(Long productoId) {
        if (!productoRepository.existsById(productoId)) {
            throw new ResourceNotFoundException("Producto no encontrado");
        }
        return movimientoRepository.findByProductoId(productoId).stream()
                .map(m -> new MovimientoResponse(m.getId(), m.getProductoId(), m.getTipo().name(), m.getCantidad(), m.getStockResultante(), m.getMotivo(), m.getFecha()))
                .toList();
    }

    @Override
    public List<AlertaStockResponse> verificarAlertasStock() {
        return productoRepository.findAll().stream()
                .filter(p -> p.getStock() <= stockConfig.minimo())
                .map(p -> {
                    String nivel = (p.getStock() <= stockConfig.critico()) ? "CRITICO" : "BAJO";
                    return new AlertaStockResponse(p.getId(), p.getNombre(), p.getStock(), nivel);
                })
                .toList();
    }

    private ProductoResponse mapToProductoResponse(Producto p) {
        CategoriaResponse catResp = p.getCategoria() != null ? 
                new CategoriaResponse(p.getCategoria().getId(), p.getCategoria().getNombre()) : null;
        return new ProductoResponse(p.getId(), p.getNombre(), p.getDescripcion(), p.getPrecio(), p.getStock(), catResp);
    }
}