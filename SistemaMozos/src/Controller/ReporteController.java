package Controller;

import Model.Producto;
import dao.ProductoDAO;
import dao.impl.ProductoDAOImpl;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import javax.swing.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReporteController {

    // ==========================================
    // REPORTE 1: INVENTARIO DE PRODUCTOS
    // ==========================================
    public void generarReporteInventario() {
        try {
            // 1. OBTENER DATOS DE ORACLE
            ProductoDAO productoDAO = new ProductoDAOImpl();
            List<Producto> listaProductos = productoDAO.listarTodos();

            if (listaProductos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay productos en la base de datos para generar el reporte.");
                return;
            }

            // 2. CARGAR EL MOLDE .jrxml
            String rutaReporte = "C:\\Users\\Sebastian\\Documents\\SistemaMozos\\src\\reportes\\inventario_productos.jrxml";
            JasperReport jasperReport = JasperCompileManager.compileReport(rutaReporte);

            // 3. CONVERTIR LA LISTA EN FUENTE DE DATOS
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(listaProductos);

            // 4. PARÁMETROS (Vacío)
            Map<String, Object> parametros = new HashMap<>();

            // 5. LLENAR EL REPORTE
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

            // 6. EXPORTAR A PDF
            String rutaSalida = "Reporte_Inventario.pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, rutaSalida);

            JOptionPane.showMessageDialog(null, "Reporte generado exitosamente en: " + rutaSalida);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + e.getMessage());
        }
    }

    // ==========================================
    // REPORTE 2: BOLETA DEL PEDIDO
    // ==========================================
    public void generarBoleta(int idPedido) {
        try {
            java.sql.Connection cn = Services.DataBaseConnector.conectar();
            if (cn == null) {
                JOptionPane.showMessageDialog(null, "No hay conexión a la base de datos.");
                return;
            }

            String rutaReporte = "C:\\Users\\Sebastian\\Documents\\SistemaMozos\\src\\reportes\\boleta_pedido.jrxml";
            JasperReport jasperReport = JasperCompileManager.compileReport(rutaReporte);

            Map<String, Object> parametros = new HashMap<>();
            parametros.put("id_pedido", idPedido);

            String sql = "SELECT p.NOMBRE AS nombre_producto, dp.CANTIDAD AS cantidad, " +
                    "dp.PRECIO AS precio, dp.SUBTOTAL AS subtotal, dp.COMENTARIO AS comentario " +
                    "FROM DETALLES_PEDIDO dp " +
                    "INNER JOIN PRODUCTOS p ON dp.ID_PRODUCTO = p.ID_PRODUCTO " +
                    "WHERE dp.ID_PEDIDO = ?";

            java.sql.PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idPedido);
            java.sql.ResultSet rs = ps.executeQuery();

            java.util.List<java.util.Map<String, ?>> listaDatos = new java.util.ArrayList<>();
            while (rs.next()) {
                java.util.Map<String, Object> fila = new java.util.HashMap<>();
                fila.put("nombre_producto", rs.getString("nombre_producto"));
                fila.put("cantidad", rs.getInt("cantidad"));
                fila.put("precio", rs.getDouble("precio"));
                fila.put("subtotal", rs.getDouble("subtotal"));
                fila.put("comentario", rs.getString("comentario"));
                listaDatos.add(fila);
            }
            rs.close();
            ps.close();
            cn.close();

            net.sf.jasperreports.engine.data.JRMapCollectionDataSource dataSource =
                    new net.sf.jasperreports.engine.data.JRMapCollectionDataSource(listaDatos);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

            String rutaSalida = "Boleta_" + idPedido + ".pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, rutaSalida);

            JOptionPane.showMessageDialog(null, "Boleta generada en: " + rutaSalida);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al generar la boleta: " + e.getMessage());
        }
    }
}