package gui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;  // ← IMPORTA ESTO
import domain.Oferta;
import domain.User;
import javax.swing.JLabel;
import java.util.List;  // ← IMPORTA List

public class verOfertasGUI extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tableOfertas;
    private DefaultTableModel tableModel;
    private BLFacade blFacade;
    private String usuario;  // ← Cambia a String para guardar el email

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    verOfertasGUI frame = new verOfertasGUI(null);
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public verOfertasGUI(User user) {
        // ✅ 1. Guardar el email del usuario
        if (user != null) {
            this.usuario = user.getUsuario();  // Guardar email
        }
        
        // ✅ 2. Inicializar blFacade
        this.blFacade = new BLFacadeImplementation();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 450);  // Aumenté el tamaño
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel lblNewLabel = new JLabel("Aqui tiene las ofertas recibidas");
        lblNewLabel.setBounds(250, 10, 200, 20);
        contentPane.add(lblNewLabel);
        
        // Panel para la tabla
        JPanel panel = new JPanel();
        panel.setBounds(30, 40, 620, 300);
        panel.setLayout(null);
        contentPane.add(panel);
        
        // Crear la tabla
        String[] columnas = {"Producto", "Comprador", "Oferta (€)", "Estado"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableOfertas = new JTable(tableModel);
        tableOfertas.setRowHeight(25);
        
        // Ajustar anchos de columna
        tableOfertas.getColumnModel().getColumn(0).setPreferredWidth(200);
        tableOfertas.getColumnModel().getColumn(1).setPreferredWidth(150);
        tableOfertas.getColumnModel().getColumn(2).setPreferredWidth(80);
        tableOfertas.getColumnModel().getColumn(3).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(tableOfertas);
        scrollPane.setBounds(0, 0, 620, 300);
        panel.add(scrollPane);
        
        // ✅ 3. LLAMAR a cargarOfertas()
        cargarOfertas();
    }
    
    private void cargarOfertas() {
        try {
            // Verificar que tenemos email
            if (usuario == null) {
                System.out.println("Error: No hay usuario");
                return;
            }
            
            // Obtener ofertas
            List<Oferta> ofertas = blFacade.getOfertasPorVendedor(usuario);
            
            tableModel.setRowCount(0); // Limpiar tabla
            
            for (Oferta oferta : ofertas) {
                Object[] fila = {
                    oferta.getSale().getTitle(),
                    oferta.getComprador().getUsuario(),
                    oferta.getOferta(),
                    "Pendiente"
                };
                tableModel.addRow(fila);
            }
            
            if (ofertas.isEmpty()) {
                System.out.println("No tienes ofertas recibidas");
            } else {
                System.out.println("Se han cargado " + ofertas.size() + " ofertas");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al cargar ofertas: " + e.getMessage());
        }
    }
}
