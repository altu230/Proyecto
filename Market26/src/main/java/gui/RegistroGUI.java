package gui;

import java.awt.EventQueue;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import domain.Buyer;
import domain.Seller;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;

public class RegistroGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final String MainGUI = null;
	private JPanel contentPane;
	private JTextField UsuarioRegistro;
	private JTextField ContraseñaRegistro;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegistroGUI frame = new RegistroGUI("");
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
	public RegistroGUI(String eleccion) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Bienvenid@ a Market26");
		lblNewLabel.setBounds(145, 24, 174, 12);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Por favor, registrese:");
		lblNewLabel_1.setBounds(145, 46, 161, 12);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Usuario:");
		lblNewLabel_2.setBounds(117, 78, 155, 12);
		contentPane.add(lblNewLabel_2);
		
		UsuarioRegistro = new JTextField();
		UsuarioRegistro.setBounds(117, 100, 155, 18);
		contentPane.add(UsuarioRegistro);
		UsuarioRegistro.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Contraseña:");
		lblNewLabel_3.setBounds(117, 128, 155, 12);
		contentPane.add(lblNewLabel_3);
		
		JButton botonRegistro = new JButton("Registrarse");
		botonRegistro.setBounds(125, 178, 127, 20);
		contentPane.add(botonRegistro);
		botonRegistro.addActionListener(e-> {
			String usuario = UsuarioRegistro.getText();
		    String contraseña = ContraseñaRegistro.getText();
		    
		    
		    
		    if (usuario.isEmpty() || contraseña.length() < 6) {
		    	System.out.println("Usuario requerido y contraseña mínimo 6 caracteres");
		    	System.out.println("Datos inválidos");
		            
		    }
		    
		    BLFacade blFacade = new BLFacadeImplementation();
		    boolean registrado = blFacade.registrarUsuario(usuario, contraseña, eleccion);
		    
		    if (registrado) { 
		        System.out.println("Usuario registrado correctamente");
		        if (eleccion.equals("Comprador") || eleccion.equals("Eroslea") || eleccion.equals("Shopper")) {
		        	Buyer nuevo = new Buyer(usuario,contraseña);
		        	QuerySalesGUI productos = new QuerySalesGUI(nuevo);
		            productos.setVisible(true);
		            this.dispose();
		        } else if (eleccion.equals("Vendedor") || eleccion.equals("Saltzailea") || eleccion.equals("Seller")) {
		        	Seller nuevo = new Seller(usuario,contraseña);
		        	MenuVendedor nuevo1 = new MenuVendedor(nuevo);
		            nuevo1.setVisible(true);
		            dispose();
		        } else { 
		            System.out.println("El usuario ya existe o los datos no son válidos"); 
		            System.out.println("Error de registro"); 

		    }
		}});
		
		JLabel lblNewLabel_4 = new JLabel("¿Ya tienes una cuenta?");
		lblNewLabel_4.setBounds(135, 208, 107, 12);
		contentPane.add(lblNewLabel_4);
		
		JButton botonInicioSesion = new JButton("Iniciar sesión");
		botonInicioSesion.setBounds(127, 230, 125, 20);
		contentPane.add(botonInicioSesion);
		botonInicioSesion.addActionListener(e->{
			LoginGUI ventanaLogin = new LoginGUI("");
			ventanaLogin.setVisible(true);
			this.dispose();
		});
		
		ContraseñaRegistro = new JTextField();
		ContraseñaRegistro.setBounds(117, 150, 155, 18);
		contentPane.add(ContraseñaRegistro);
		ContraseñaRegistro.setColumns(10);
		
		

	}
}
