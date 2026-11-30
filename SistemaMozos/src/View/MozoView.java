package View;

import Controller.MozoController;
import Model.Mozo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MozoView extends JFrame {

    private MozoController mozoController = new MozoController();

    private JTextField txtDni, txtNombre, txtApellido, txtTelefono, txtEmail;
    private JTextField txtCargo, txtUsuario;
    private JPasswordField txtPassword; // <-- CAMBIADO a JPasswordField
    private JTextField txtDireccion, txtDistrito, txtCodigoPostal;
    private JComboBox<String> cbEstado;
    private JTable tablaMozos;
    private DefaultTableModel modeloTabla;

    public MozoView() {
        setTitle("Gestión de Mozos - Pollería");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- PANEL DE FORMULARIO (2 Columnas de Datos) ---
        JPanel panelFormulario = new JPanel(new GridLayout(6, 4, 15, 10));
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Registrar Nuevo Mozo"),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        // Fila 1
        panelFormulario.add(new JLabel("DNI:"));
        txtDni = new JTextField();
        panelFormulario.add(txtDni);
        panelFormulario.add(new JLabel("Nombres:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        // Fila 2
        panelFormulario.add(new JLabel("Apellidos:"));
        txtApellido = new JTextField();
        panelFormulario.add(txtApellido);
        panelFormulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        // Fila 3
        panelFormulario.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);
        panelFormulario.add(new JLabel("Cargo:"));
        txtCargo = new JTextField("MOZO");
        panelFormulario.add(txtCargo);

        // Fila 4
        panelFormulario.add(new JLabel("Dirección:"));
        txtDireccion = new JTextField();
        panelFormulario.add(txtDireccion);
        panelFormulario.add(new JLabel("Distrito:"));
        txtDistrito = new JTextField();
        panelFormulario.add(txtDistrito);

        // Fila 5
        panelFormulario.add(new JLabel("Código Postal:"));
        txtCodigoPostal = new JTextField();
        panelFormulario.add(txtCodigoPostal);
        panelFormulario.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panelFormulario.add(txtUsuario);

        // Fila 6
        panelFormulario.add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField(); // <-- CAMBIADO a JPasswordField
        panelFormulario.add(txtPassword);
        panelFormulario.add(new JLabel("Estado:"));
        cbEstado = new JComboBox<>(new String[]{"ACTIVO", "INACTIVO"});
        panelFormulario.add(cbEstado);

        // Panel para el botón
        JPanel panelBotonGuardar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRegistrar = new JButton("Guardar Mozo");
        panelBotonGuardar.add(btnRegistrar);

        // Contenedor del Norte
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.add(panelFormulario, BorderLayout.CENTER);
        panelNorte.add(panelBotonGuardar, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);

        // --- TABLA ---
        String[] columnas = {"ID", "DNI", "Nombre", "Apellido", "Cargo", "Dirección", "Usuario", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaMozos = new JTable(modeloTabla);
        tablaMozos.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tablaMozos);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL DE BOTONES INFERIORES ---
        JPanel panelBotones = new JPanel();
        JButton btnActualizarTabla = new JButton("Actualizar Lista");
        JButton btnEliminar = new JButton("Eliminar / Dar de Baja"); // <-- NUEVO BOTÓN
        JButton btnVolver = new JButton("Volver al Menú");

        panelBotones.add(btnActualizarTabla);
        panelBotones.add(btnEliminar); // <-- AGREGADO AL PANEL
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.SOUTH);

        // --- EVENTOS ---
        btnRegistrar.addActionListener(e -> {
            try {
                Mozo m = new Mozo(
                        0,
                        txtDni.getText(),
                        txtNombre.getText(),
                        txtApellido.getText(),
                        txtTelefono.getText(),
                        txtEmail.getText(),
                        txtCargo.getText(),
                        txtDireccion.getText(),
                        txtDistrito.getText(),
                        txtCodigoPostal.getText(),
                        txtUsuario.getText(),
                        new String(txtPassword.getPassword()), // <-- Ahora sí funciona
                        cbEstado.getSelectedItem().toString()
                );

                if (mozoController.registrar(m)) {
                    JOptionPane.showMessageDialog(this, "Mozo registrado con éxito.");
                    limpiarCampos();
                    cargarTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al registrar. Revise los datos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnActualizarTabla.addActionListener(e -> cargarTabla());
        btnVolver.addActionListener(e -> this.dispose());

        cargarTabla();

        // Evento Eliminar Mozo
        btnEliminar.addActionListener(e -> {
            // 1. Obtener la fila seleccionada de la tabla
            int filaSeleccionada = tablaMozos.getSelectedRow();

            // 2. Validar si el usuario seleccionó algo
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione un mozo de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 3. Obtener el ID de la columna 0 (que es el ID_MOZO)
            int idMozo = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
            String nombreMozo = (String) modeloTabla.getValueAt(filaSeleccionada, 2);

            // 4. Preguntar por confirmación
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Está seguro que desea dar de baja al mozo " + nombreMozo + "?",
                    "Confirmar Baja",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            // 5. Si dice que SÍ, llamamos al controlador
            if (confirmacion == JOptionPane.YES_OPTION) {
                if (mozoController.eliminar(idMozo)) {
                    JOptionPane.showMessageDialog(this, "Mozo dado de baja (Inactivo) correctamente.");
                    cargarTabla(); // Refrescamos la tabla para ver el cambio
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar. Puede que el mozo tenga pedidos asociados.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtDireccion.setText("");
        txtDistrito.setText("");
        txtCodigoPostal.setText("");
        txtUsuario.setText("");
        txtPassword.setText(""); // En JPasswordField también se usa setText("")
        txtCargo.setText("MOZO");
        cbEstado.setSelectedIndex(0);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Mozo> lista = mozoController.listarTodos();
        for (Mozo m : lista) {
            Object[] fila = {
                    m.getIdMozo(),
                    m.getDni(),
                    m.getNombre(),
                    m.getApellido(),
                    m.getCargo(),
                    m.getDireccion(),
                    m.getUsuario(),
                    m.getEstado()
            };
            modeloTabla.addRow(fila);
        }
    }
}