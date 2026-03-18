package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import businessLogic.BLFacadeImplementation;
import businessLogic.BLFacade;
import domain.Buyer;
import domain.Oferta;
import domain.Sale;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RealizarOfertaGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RealizarOfertaGUI frame = new RealizarOfertaGUI(null,null);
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
	public RealizarOfertaGUI(Sale sale,Buyer buyer) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Introduzca su oferta");
		lblNewLabel.setBounds(150, 37, 201, 12);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(132, 85, 131, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Atras");
		btnNewButton.addActionListener(e->{
			ShowSaleGUI atras = new ShowSaleGUI(sale,buyer);
			atras.setVisible(true);
			this.dispose();

		});
		btnNewButton.setBounds(93, 131, 84, 20);
		contentPane.add(btnNewButton);
		
		JButton enviarOferta = new JButton("Enviar oferta");
		enviarOferta.setBounds(225, 131, 126, 20);
		contentPane.add(enviarOferta);
		enviarOferta.addActionListener(e->{
			
			float cantidad = Float.parseFloat(textField.getText());
	        
	        if (cantidad <= 0) { 
	                System.out.println("La cantidad debe ser positiva"); 
	                System.out.println("Error"); 
	                
	            return;
	        }
	        
	        // Guardar la oferta
	        BLFacade blFacade = new BLFacadeImplementation();
	        boolean guardada = blFacade.guardarOferta(sale, cantidad, buyer);
	        
	        if (guardada) { 
	                System.out.println("Oferta enviada correctamente"); 
	                System.out.println("Éxito");
	            textField.setText(""); // Limpiar campo
	        } else { 
	                System.out.println("Error al guardar la oferta");
	                System.out.println("Error"); 
	        }
			
		});
		

	}
}
