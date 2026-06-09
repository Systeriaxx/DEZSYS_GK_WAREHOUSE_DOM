package warehouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import warehouse.model.ProductData;
import warehouse.repository.WarehouseRepository;

@SpringBootApplication
public class Application implements CommandLineRunner {

	@Autowired
	private WarehouseRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        repository.deleteAll();

        // lager 1, category: Getraenke
        repository.save(new ProductData("1","00-111","Apfelsaft","Getraenk", 100));
        repository.save(new ProductData("1","00-112","Orangensaft","Getraenk", 250));
        repository.save(new ProductData("1","00-113","Wasser","Getraenk", 1000));
        repository.save(new ProductData("1","00-114","Cola","Getraenk", 50));

        // lager 1, category: Reinigung
        repository.save(new ProductData("1","01-221","Waschmittel","Reinigung", 45));
        repository.save(new ProductData("1","01-222","Glasreiniger","Reinigung", 80));
        repository.save(new ProductData("1","01-223","Spuelmittel","Reinigung", 120));

        // lager 1, category: Lebensmittel
        repository.save(new ProductData("1","02-331","Nudeln","Lebensmittel", 500));
        repository.save(new ProductData("1","02-332","Reis","Lebensmittel", 300));
        repository.save(new ProductData("1","02-333","Mehl","Lebensmittel", 400));

        System.out.println("10 Produkte erfolgreich initialisiert.");
    }

}
