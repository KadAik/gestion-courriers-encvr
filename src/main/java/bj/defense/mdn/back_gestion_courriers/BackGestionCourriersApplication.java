package bj.defense.mdn.back_gestion_courriers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class BackGestionCourriersApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackGestionCourriersApplication.class, args);
	}

}
