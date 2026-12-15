package ro.example.lab11;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Cel mai simplu test de integrare: porneste TOT contextul Spring (controllere, service-uri, JPA, H2).
// Trece daca aplicatia porneste fara erori.
@SpringBootTest
class Lab11ApplicationTests {

	@Test
	void contextLoads() {
	}

}
