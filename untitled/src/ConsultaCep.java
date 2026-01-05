import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCep {

    URI endereco =  URI.create("https://viacep.com.br/ws/" + cep + "/json");

    public Endereco buscaEndereco(String cep) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        HttpResponse<String> response = null;

        try {
            response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandler.ofString());
            return new Gson().fromJson(response.body(), Endereco.class);
        } catch (IOException e) {
            throw new RuntimeException("Não consegui obter o endereco a partir deste CEP.");
        } catch (InterruptedException e) {
            throw new RuntimeException("Não consegui obter o endereco a partir deste CEP.");
        }
    }

}



