package es.studium.Practica;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HotelManager {

	private SessionFactory sessionFactory;

	// Constructor: inicializa la configuración de Hibernate
	public HotelManager() {
		sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml") // lee el archivo de configuración
				.addAnnotatedClass(Cliente.class) // mapea la clase Cliente
				.buildSessionFactory();
	}

	// CREAR: insertar un nuevo cliente
	public void crear(Cliente cliente) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		session.persist(cliente);
		tx.commit();
		session.close();
	}

	// LEER: obtener todos los clientes (para mostrarlos después)
	public List<Cliente> leerClientes() {
		Session session = sessionFactory.openSession();
		List<Cliente> clientes = session.createQuery("FROM Cliente", Cliente.class).list();
		session.close();
		return clientes;
	}

	// MODIFICAR: actualizar un cliente por id
	public void modificar(int idCliente, Cliente nuevosDatos) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Cliente cliente = session.get(Cliente.class, idCliente);
		if (cliente != null) {
			cliente.setNombre(nuevosDatos.getNombre());
			cliente.setApellidos(nuevosDatos.getApellidos());
			cliente.setEmail(nuevosDatos.getEmail());
			cliente.setDni(nuevosDatos.getDni());
			cliente.setClave(nuevosDatos.getClave());
			session.merge(cliente);
		}

		tx.commit();
		session.close();
	}

	// ELIMINAR: borrar un cliente por id
	public void eliminar(int idCliente) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		Cliente cliente = session.get(Cliente.class, idCliente);
		if (cliente != null) {
			session.remove(cliente);
		}

		tx.commit();
		session.close();
	}

	// Cerrar la SessionFactory al terminar
	public void cerrar() {
		sessionFactory.close();
	}
}