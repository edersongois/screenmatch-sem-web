package br.com.edersongois.screanmatch;

import br.com.edersongois.screanmatch.model.DadosSerie;
import br.com.edersongois.screanmatch.service.ConsumoApi;
import br.com.edersongois.screanmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreanmatchApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ScreanmatchApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var retornoJson = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
        System.out.println("Filme em Json git " + retornoJson);

        ConverteDados conversor = new ConverteDados();
        DadosSerie dadosSerie = conversor.obterDados(retornoJson,DadosSerie.class );

        System.out.println("Dados da Serie em objeto " +dadosSerie);

//        retornoJson = consumoApi.obterDados("https://coffee.alexflipnote.dev/random.json");
//        System.out.println(retornoJson);

    }
}
