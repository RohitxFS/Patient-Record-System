package Repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import entity.Patient;
import util.Singleton;

public class PatientRepo {

	private static SessionFactory factory = Singleton.getSessionFactory();

//	add new Patient
	public void addPatient(Patient p) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		session.persist(p);
		tx.commit();
	}

//	View all records
	public void viewPatients() {
		Session session = factory.openSession();
		List<Patient> patients = session.createQuery("from Patient", Patient.class).list();
		patients.forEach(System.out::println);
	}

//	Update disease
	public void updateDisease(int id, String disease) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		Patient p = session.find(Patient.class, id);
		p.setDisease(disease);
		tx.commit();
	}
	
//	Delete Patient By Id
	public void deletePatient(int id) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		Patient p = session.find(Patient.class, id);
		session.remove(p);
		tx.commit();
	}
}
