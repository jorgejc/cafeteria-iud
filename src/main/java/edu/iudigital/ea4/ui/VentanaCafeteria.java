/**
 * VentanaCafeteria.java
 */
package edu.iudigital.ea4.ui;

import edu.iudigital.ea4.datos.ConexionBD;
import edu.iudigital.ea4.datos.EstadoConexion;
import edu.iudigital.ea4.datos.PedidoDao;
import edu.iudigital.ea4.datos.PedidoGuardado;
import edu.iudigital.ea4.descuentos.CatalogoReglas;
import edu.iudigital.ea4.descuentos.Regla;
import edu.iudigital.ea4.descuentos.ResultadoDescuento;
import edu.iudigital.ea4.modelo.Carta;
import edu.iudigital.ea4.modelo.Pedido;
import edu.iudigital.ea4.modelo.Producto;
import edu.iudigital.ea4.util.ExportadorCsv;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;

public class VentanaCafeteria extends JFrame{

    private final JComboBox<Producto> comboProductos = new JComboBox<>();
    private final JComboBox<Regla> comboReglas = new JComboBox<>();
    private final JTextField campoMonto = new JTextField("0");
    private final JButton botonAgregar = new JButton("Agregar al pedido");
    private final JButton botonCalcular = new JButton("Calcular descuento");
    private final JButton botonNuevo = new JButton("Nuevo pedido");
    private final JButton botonHistorial = new JButton("Historial y csv");
    private final JTextArea areaResultado = new JTextArea();
    private final JLabel etiquetaTotal = new JLabel(" ");

    private final Pedido pedido = new Pedido();
    private final ConexionBD conexionBD = new ConexionBD();
    private final PedidoDao pedidoDao = new PedidoDao(conexionBD);
    private final ExportadorCsv exportador = new ExportadorCsv();

    private boolean hayBaseDeDatos = false;

    public VentanaCafeteria() {
        super("Cafeteria IU Digital. Calculo de descuentos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        Carta.productos().forEach(comboProductos::addItem);
        CatalogoReglas.reglas().forEach(comboReglas::addItem);
        comboReglas.setSelectedIndex(1);

        add(construirPanelSuperior(), BorderLayout.NORTH);
        add(construirPanelCentral(), BorderLayout.CENTER);
        add(construirPanelInferior(), BorderLayout.SOUTH);

        conectarEventos();
        verificarBaseDeDatos();

        setSize(820, 600);
        setLocationRelativeTo(null);
    }

    private JPanel construirPanelSuperior() {
        JPanel formulario = new JPanel(new GridLayout(3, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Pedido"));
        formulario.add(new JLabel("Producto de la carta"));
        formulario.add(comboProductos);
        formulario.add(new JLabel("Regla de descuento"));
        formulario.add(comboReglas);
        formulario.add(new JLabel("Monto total del pedido"));
        formulario.add(campoMonto);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        botones.add(botonAgregar);
        botones.add(botonCalcular);
        botones.add(botonNuevo);
        botones.add(botonHistorial);

        JPanel superior = new JPanel(new BorderLayout(8, 8));
        superior.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);
        return superior;
    }

    private JScrollPane construirPanelCentral() {
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Detalle y mensajes"));
        return scroll;
    }

    private JPanel construirPanelInferior() {
        etiquetaTotal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        etiquetaTotal.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaTotal.setOpaque(true);
        etiquetaTotal.setBackground(new Color(238, 240, 242));
        etiquetaTotal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        inferior.add(etiquetaTotal, BorderLayout.CENTER);
        return inferior;
    }

    private void conectarEventos() {
        botonAgregar.addActionListener(evento -> agregarProducto());
        botonCalcular.addActionListener(evento -> calcularDescuento());
        botonNuevo.addActionListener(evento -> nuevoPedido());
        botonHistorial.addActionListener(evento -> mostrarHistorial());
    }

    private void verificarBaseDeDatos() {
        EstadoConexion estado = conexionBD.probar();
        hayBaseDeDatos = estado.conectada();
        botonHistorial.setEnabled(hayBaseDeDatos);
        escribir(estado.mensaje());
        if (!hayBaseDeDatos) {
            escribir("Los descuentos se pueden calcular igual, pero no quedaran guardados.");
        }
        escribir("");
    }

    private void agregarProducto() {
        Producto producto = (Producto) comboProductos.getSelectedItem();
        pedido.agregar(producto);
        campoMonto.setText(String.format("%.0f", pedido.subtotal()));
        escribir("Agregado  " + producto.descripcion() + "   $" + String.format("%,.0f", producto.getPrecio()));
        escribir("Productos en el pedido " + pedido.cantidad()
                + "   subtotal $" + String.format("%,.0f", pedido.subtotal()));
        escribir("");
    }

    private void calcularDescuento() {
        double subtotal;
        try {
            subtotal = Double.parseDouble(campoMonto.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El monto debe ser un numero. Revise el campo.",
                    "Monto invalido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (subtotal < 0) {
            JOptionPane.showMessageDialog(this,
                    "El monto no puede ser negativo.",
                    "Monto invalido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Regla regla = (Regla) comboReglas.getSelectedItem();
        ResultadoDescuento resultado = ResultadoDescuento.calcular(subtotal, regla);

        escribir("Regla aplicada   " + resultado.regla());
        escribir("Subtotal         $" + String.format("%,.0f", resultado.subtotal()));
        escribir("Descuento        $" + String.format("%,.0f", resultado.descuento())
                + "   equivale a " + String.format("%.1f", resultado.porcentajeAplicado()) + " por ciento");
        escribir("Total a pagar    $" + String.format("%,.0f", resultado.total()));

        guardar(resultado);
        escribir("");

        etiquetaTotal.setText("Total a pagar  $" + String.format("%,.0f", resultado.total()));
    }

    private void guardar(ResultadoDescuento resultado) {
        if (!hayBaseDeDatos) {
            escribir("Sin base de datos, el pedido no se guardo.");
            return;
        }
        try {
            int id = pedidoDao.guardar(resultado);
            escribir("Guardado en la base de datos con el id " + id);
        } catch (SQLException e) {
            escribir("No se pudo guardar el pedido. " + e.getMessage());
        }
    }

    private void nuevoPedido() {
        pedido.vaciar();
        campoMonto.setText("0");
        areaResultado.setText("");
        etiquetaTotal.setText(" ");
    }

    private void mostrarHistorial() {
        try {
            List<PedidoGuardado> pedidos = pedidoDao.listar();
            escribir("Historial de pedidos, " + pedidos.size() + " registros");
            for (PedidoGuardado guardado : pedidos) {
                escribir("  " + guardado.id() + "  " + guardado.fecha()
                        + "   subtotal $" + String.format("%,.0f", guardado.subtotal())
                        + "   descuento $" + String.format("%,.0f", guardado.descuento())
                        + "   total $" + String.format("%,.0f", guardado.total()));
            }

            Path destino = Path.of("cafeteria.csv");
            exportador.exportar(pedidos, destino);
            escribir("Historial exportado a " + destino.toAbsolutePath());
            escribir("");

        } catch (SQLException e) {
            escribir("No se pudo leer el historial. " + e.getMessage());
        } catch (IOException e) {
            escribir("No se pudo escribir el archivo csv. " + e.getMessage());
        }
    }

    private void escribir(String texto) {
        areaResultado.append(texto + System.lineSeparator());
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }
}
