package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import domain.Seller;

import javax.swing.JLabel;
import javax.swing.JButton;

public class MenuVendedor extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuVendedor frame = new MenuVendedor(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuVendedor(Seller seller) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("¿Que operación desea realizar?");
		lblNewLabel.setBounds(141, 61, 237, 12);
		contentPane.add(lblNewLabel);
		
		JButton CrearVenta = new JButton("Crear venta");
		CrearVenta.setBounds(59, 127, 127, 20);
		contentPane.add(CrearVenta);
		CrearVenta.addActionListener(e->{
			CreateSaleGUI nuevo = new CreateSaleGUI(seller);
			nuevo.setVisible(true);
			this.dispose();
		});
		
		JButton VisualizarOA = new JButton("Visualizar ofertas aceptadas");
		VisualizarOA.setBounds(212, 127, 166, 20);
		contentPane.add(VisualizarOA);
		VisualizarOA.addActionListener(e->{
			verOfertasGUI nuevo = new verOfertasGUI(seller);
			nuevo.setVisible(true);
			this.dispose();
		});

	}

}
