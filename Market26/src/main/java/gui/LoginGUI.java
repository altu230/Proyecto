package gui;

import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.Window;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import domain.Buyer;
import domain.Seller;
import domain.User;

import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.util.Optional;
import java.awt.event.ActionEvent;

public class LoginGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel bienvenida;
	private JTextField Usuario;
	private JTextField Contraseña;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginGUI frame = new LoginGUI("title");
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
	public LoginGUI(String eleccion) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		bienvenida = new JLabel();
		bienvenida.setBounds(157, 23, 138, 13);
		bienvenida.setText("Bienvenid@ a Market26");
		contentPane.add(bienvenida);
		
		JLabel lblNewLabel = new JLabel("Por favor, inicie sesión:");
		lblNewLabel.setBounds(157, 46, 155, 12);
		contentPane.add(lblNewLabel);
		
		Usuario = new JTextField();
		Usuario.setToolTipText("Usuario");
		Usuario.setBounds(130, 90, 148, 19);
		contentPane.add(Usuario);
		Usuario.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Usuario:");
		lblNewLabel_1.setBounds(130, 68, 148, 12);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Contraseña:");
		lblNewLabel_2.setBounds(130, 119, 148, 12);
		contentPane.add(lblNewLabel_2);
		
		JButton botonLogin = new JButton("Iniciar sesión");
		botonLogin.addActionListener(e->{
			String user = Usuario.getText();
			String contr = Contraseña.getText();
			
			
			BLFacade blFacade = new BLFacadeImplementation();
		    Optional<User> resultado = blFacade.loginUsuario(user, contr,eleccion);
			
			
			if (resultado.isPresent()) {
		        // Login exitoso
		        User usuarioLogueado = resultado.get();
		        
		        if (eleccion.equals("Comprador") || eleccion.equals("Eroslea") || eleccion.equals("Shopper")) {
		        	Buyer nuevo = new Buyer(user,contr);
		            QuerySalesGUI productos = new QuerySalesGUI(nuevo);
		            productos.setVisible(true);
		            this.dispose();
		        } else if (eleccion.equals("Vendedor") || eleccion.equals("Saltzailea") || eleccion.equals("Seller")) {
		        	Seller nuevo = new Seller(user,contr);
		            MenuVendedor nuevo1 = new MenuVendedor(nuevo);
		            nuevo1.setVisible(true);
		            dispose();
		        }
		    } else {
		            System.out.println("Usuario o contraseña incorrectos");
		            System.out.println("Error de login");
		    }
		});
		botonLogin.setBounds(140, 170, 121, 20);
		contentPane.add(botonLogin);
		
		JLabel lblNewLabel_3 = new JLabel("¿No tienes una cuenta?");
		lblNewLabel_3.setBounds(150, 199, 116, 12);
		contentPane.add(lblNewLabel_3);
		
		JButton botonRegistro = new JButton("Registrarse");
		botonRegistro.setBounds(140, 221, 121, 20);
		contentPane.add(botonRegistro);
		botonRegistro.addActionListener(e->{
			RegistroGUI nuevoRegistro = new RegistroGUI(eleccion);
			nuevoRegistro.setVisible(true);
			this.dispose();
		});
		
		Contraseña = new JTextField();
		Contraseña.setBounds(130, 141, 148, 18);
		contentPane.add(Contraseña);
		Contraseña.setColumns(10);
		
		
		

	}
}
