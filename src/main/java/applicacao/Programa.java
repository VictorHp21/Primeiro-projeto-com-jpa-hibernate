package applicacao;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import dominio.Pessoa;
import javax.persistence.EntityManager;

public class Programa {

	public static void main(String[] args) {
		// id null pois bd fará o auto-increment
		// Pessoa p1 = new Pessoa(null, "Carlos", "carlos@gmail.com");
		// Pessoa p2 = new Pessoa(null, "Luana", "luanas@gmail.com");
		// Pessoa p3 = new Pessoa(null, "Victor", "victor@gmail.com");
		
		// instancia o entityManagerFactory com as configurações que estão no persistence.xml
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("aula1_jpa");
		
		EntityManager em = emf.createEntityManager();
		
		/*
		// iniciar transação no bd
		em.getTransaction().begin();
		
		//inserir no bd
		em.persist(p1);
		em.persist(p2);
		em.persist(p3);
		
		// confirmar as alterações no bd
		
		em.getTransaction().commit();
		
		*/
		
		
		// buscar no bd por id
		/*
		Pessoa p = em.find(Pessoa.class, 2);
		
		System.out.println(p);
		*/
		
		// exemplo apagar pessoa do bd
		
		Pessoa p = em.find(Pessoa.class, 2);
		
		em.getTransaction().begin();
		
		em.remove(p); // o objeto precisa estar monitorado
		
		
		em.getTransaction().commit();
		
		System.out.println("Pronto! ");
		// fechar
		em.close();
		emf.close();
		
		
		
		

	}

}
