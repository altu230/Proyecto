package dataAccess;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import configuration.ConfigXML;
import configuration.UtilDate;
import domain.Seller;
import domain.User;
import domain.Buyer;
import domain.Oferta;
import domain.Sale;
import exceptions.FileNotUploadedException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.SaleAlreadyExistException;

/**
 * It implements the data access to the objectDb database
 */
public class DataAccess  {
	private  EntityManager  db;
	private  EntityManagerFactory emf;
    private static final int baseSize = 160;

	private static final String basePath="src/main/resources/images/";
	
	
	private boolean initialize = false;


	ConfigXML c=ConfigXML.getInstance();

     public DataAccess()  {
		
		open();

		
		//if  (c.isDatabaseInitialized()) 
			//initializeDB();
		//System.out.println("DataAccess created => isDatabaseLocal: "+c.isDatabaseLocal()+" isDatabaseInitialized: "+c.isDatabaseInitialized());

		

	}
     
    public DataAccess(EntityManager db) {
    	this.db=db;
    }

	
	
	/**
	 * This method  initializes the database with some products and sellers.
	 * This method is invoked by the business logic (constructor of BLFacadeImplementation) when the option "initialize" is declared in the tag dataBaseOpenMode of resources/config.xml file
	 */	
	public void initializeDB(){
			
		db.getTransaction().begin();

		try { 
		       
			//Create sellers 
			Seller seller1=new Seller("Aitor Fernandez","1234567");
			Seller seller2=new Seller("Ane Gaztañaga","ehu1234");
			Seller seller3=new Seller("Test Seller","upv5678");

				
			//Create products
			Date today = UtilDate.trim(new Date());
			
				
			seller1.addSale("futbol baloia", "oso polita, gutxi erabilita", 2, 10,  today, null);
			seller1.addSale("salomon mendiko botak", "44 zenbakia, 3 ateraldi",2, 20,  today, null);
			seller1.addSale("samsung 42\" telebista", "berria, erabili gabe", 2, 175,  today, null);


			seller2.addSale("imac 27", "7 urte, dena ondo dabil", 1, 200,today, null);
			seller2.addSale("iphone 17", "oso gutxi erabilita", 2, 400, today, null);
			seller2.addSale("orbea mendiko bizikleta", "29\" 10 urte, mantenua behar du", 3,225, today, null);
			seller2.addSale("polar kilor erlojua", "Vantage M, ondo dago", 3, 30, today, null);

			seller3.addSale("sukaldeko mahaia", "1.8*0.8, 4 aulkiekin. Prezio finkoa", 3,45, today, null);

				
			db.persist(seller1);
			db.persist(seller2);
			db.persist(seller3);

		
				db.getTransaction().commit();
				System.out.println("Db initialized");
			}
			catch (Exception e){
			e.printStackTrace();
		}
	}
	
	
	/**
	 * This method creates/adds a product to a seller
	 * 
	 * @param title of the product
	 * @param description of the product
	 * @param status 
	 * @param selling price
	 * @param category of a product
	 * @param publicationDate
	 * @return Product
 	 * @throws SaleAlreadyExistException if the same product already exists for the seller
	 */
	public Sale createSale(String title, String description, int status, float price,  Date pubDate, String selleremail, File file) throws  FileNotUploadedException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		

		System.out.println(">> DataAccess: createProduct=> title= "+title+" seller="+selleremail);
		try {
		

			if(pubDate.before(UtilDate.trim(new Date()))) {
				throw new MustBeLaterThanTodayException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorSaleMustBeLaterThanToday"));
			}
			if (file==null)
				throw new FileNotUploadedException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorFileNotUploadedException"));

			db.getTransaction().begin();
			
			Seller seller = db.find(Seller.class, selleremail);
			if (seller.doesSaleExist(title)) {
				db.getTransaction().commit();
				throw new SaleAlreadyExistException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.SaleAlreadyExist"));
			}

			Sale sale = seller.addSale(title, description, status, price, pubDate, file);
			//next instruction can be obviated

			db.persist(seller); 
			db.getTransaction().commit();
			 System.out.println("sale stored "+sale+ " "+seller);

			return sale;
		} catch (NullPointerException e) {
			   e.printStackTrace();
			// TODO Auto-generated catch block
			db.getTransaction().commit();
			return null;
		}
		
		
	}
	
	/**
	 * This method retrieves all the products that contain a desc text in a title
	 * 
	 * @param desc the text to search
	 * @return collection of products that contain desc in a title
	 */
	public List<Sale> getSales(String desc) {
		System.out.println(">> DataAccess: getProducts=> from= "+desc);

		List<Sale> res = new ArrayList<Sale>();	
		TypedQuery<Sale> query = db.createQuery("SELECT s FROM Sale s WHERE s.title LIKE ?1",Sale.class);   
		query.setParameter(1, "%"+desc+"%");
		
		List<Sale> sales = query.getResultList();
	 	 for (Sale sale:sales){
		   res.add(sale);
		  }
	 	return res;
	}
	
	/**
	 * This method retrieves the products that contain a desc text in a title and the publicationDate today or before
	 * 
	 * @param desc the text to search
	 * @return collection of products that contain desc in a title
	 */
	public List<Sale> getPublishedSales(String desc, Date pubDate) {
		System.out.println(">> DataAccess: getProducts=> from= "+desc);

		List<Sale> res = new ArrayList<Sale>();	
		TypedQuery<Sale> query = db.createQuery("SELECT s FROM Sale s WHERE s.title LIKE ?1 AND s.pubDate <=?2",Sale.class);   
		query.setParameter(1, "%"+desc+"%");
		query.setParameter(2,pubDate);
		
		List<Sale> sales = query.getResultList();
	 	 for (Sale sale:sales){
		   res.add(sale);
		  }
	 	return res;
	}

public void open(){
		
		String fileName=c.getDbFilename();
		if (c.isDatabaseLocal()) {
			String ruta = System.getProperty("java.io.tmpdir") + "market.odb";
			emf = Persistence.createEntityManagerFactory("objectdb:"+fileName);
			db = emf.createEntityManager();
			System.out.println("BD abierta en: " + ruta);
		} else {
			Map<String, String> properties = new HashMap<String, String>();
			  properties.put("javax.persistence.jdbc.user", c.getUser());
			  properties.put("javax.persistence.jdbc.password", c.getPassword());

			  emf = Persistence.createEntityManagerFactory("objectdb://"+c.getDatabaseNode()+":"+c.getDatabasePort()+"/"+fileName, properties);
			  db = emf.createEntityManager();
    	   }
		System.out.println("DataAccess opened => isDatabaseLocal: "+c.isDatabaseLocal());

		
	}

	public BufferedImage getFile(String fileName) {
		File file=new File(basePath+fileName);
		BufferedImage targetImg=null;
		try {
             targetImg = rescale(ImageIO.read(file));
        } catch (IOException ex) {
            //Logger.getLogger(MainAppFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
		return targetImg;

	}
	
	public BufferedImage rescale(BufferedImage originalImage)
    {
		System.out.println("rescale "+originalImage);
        BufferedImage resizedImage = new BufferedImage(baseSize, baseSize, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resizedImage.createGraphics();
        g.drawImage(originalImage, 0, 0, baseSize, baseSize, null);
        g.dispose();
        return resizedImage;
    }
	
	
	
	public void close(){
		db.close();
		System.out.println("DataAcess closed");
	}
	
	public boolean registrarUsuario(String usuario, String contraseña, String tipo) {
	    
	    if (initialize || db == null || !db.isOpen()) {
	        db = emf.createEntityManager();
	        initialize = false;
	    }
	    
	    // Validaciones básicas
	    if (usuario == null || usuario.trim().isEmpty() || 
	        contraseña == null || contraseña.length() < 6) {
	        return false;
	    }
	    
	    try {
	        // Verificar si ya existe (buscando en User)
	        User existente = db.find(User.class, usuario);
	        if (existente != null) {
	            System.out.println("El usuario " + usuario + " ya existe");
	            return false;
	        }
	        
	        db.getTransaction().begin();
	        
	        // Crear el usuario según el tipo
	        User nuevoUsuario = null;
	        if ("Vendedor".equals(tipo)) {
	            nuevoUsuario = new Seller(usuario, contraseña);
	            System.out.println("Creando nuevo Vendedor: " + usuario);
	        } else if ("Comprador".equals(tipo)) {
	            nuevoUsuario = new Buyer(usuario, contraseña);
	            System.out.println("Creando nuevo Comprador: " + usuario);
	        } else {
	            // Si no especifica tipo, crear User genérico
	            nuevoUsuario = new User(usuario, contraseña);
	            // Si User tiene campo tipo, podrías setearlo:
	            // nuevoUsuario.setTipo(tipo);
	        }
	        
	        db.persist(nuevoUsuario);
	        db.getTransaction().commit();
	        
	        System.out.println("Usuario registrado correctamente: " + usuario);
	        return true;
	        
	    } catch (Exception e) {
	        if (db.getTransaction().isActive()) {
	            db.getTransaction().rollback();
	        }
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public Optional<User> loginUsuario(String usuario, String contraseña, String tipo) {
	    
	    if (initialize || db == null || !db.isOpen()) {
	        db = emf.createEntityManager();
	        initialize = false;
	    }
	    
	    try {
	        String jpql;
	        if ("Vendedor".equals(tipo)) {
	            jpql = "SELECT s FROM Seller s WHERE s.usuario = :usuario";
	        } else if ("Comprador".equals(tipo)) {
	            jpql = "SELECT b FROM Buyer b WHERE b.usuario = :usuario";
	        } else {
	            jpql = "SELECT u FROM User u WHERE u.usuario = :usuario";
	        }
	        
	        TypedQuery<User> query = db.createQuery(jpql, User.class);
	        query.setParameter("usuario", usuario);
	        
	        User user = query.getSingleResult();
	        if (user.getContraseña().equals(contraseña)) {
	            return Optional.of(user);
	        }
	        
	        return Optional.empty();
	        
	    } catch (NoResultException e) {
	        return Optional.empty();
	    }
	}
	
	public boolean guardarOferta(Oferta oferta) {
	    
	    try {
	        db.getTransaction().begin();
	        db.persist(oferta);
	        db.getTransaction().commit();
	        System.out.println("Oferta guardada correctamente");
	        return true;
	    } catch (Exception e) {
	        if (db.getTransaction().isActive()) {
	            db.getTransaction().rollback();
	        }
	        e.printStackTrace();
	        return false;
	    }
	}

	// Opcional: obtener ofertas de un producto
	public List<Oferta> getOfertasPorProducto(Sale sale) {
	    
	    try {
	        TypedQuery<Oferta> query = db.createQuery(
	            "SELECT o FROM Oferta o WHERE o.sale = :sale ORDER BY o.oferta DESC", 
	            Oferta.class);
	        query.setParameter("sale", sale);
	        return query.getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>();
	    }
	}
	
	public List<Oferta> getOfertasPorVendedor(String emailVendedor) {
	    try {
	        TypedQuery<Oferta> query = db.createQuery(
	            "SELECT o FROM Oferta o WHERE o.sale.seller.usuario = :usuario ORDER BY o.oferta DESC", 
	            Oferta.class);
	        query.setParameter("usuario", emailVendedor);  // ← ¡ESTO FALTABA!
	        return query.getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>();
	    }
	}

	public List<Oferta> getOfertasPorProducto(Long saleId) {
	    
	    try {
	        TypedQuery<Oferta> query = db.createQuery(
	            "SELECT o FROM Oferta o WHERE o.sale.id = :saleId ORDER BY o.oferta DESC", 
	            Oferta.class);
	        query.setParameter("saleId", saleId);
	        return query.getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>();
	    }
	}
	
}
