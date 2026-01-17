import Components.Taxes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("***************************");
            System.out.println("- Conversor de Moedas -");
            System.out.println(" ");
            System.out.println("Escolha uma opção de conversão ou digite 'sair' para encerrar a aplicação:");
            System.out.println("1) Dólar (USD) para Peso Argentino (ARS)");
            System.out.println("2) Peso Argentino (ARS) para Dólar (USD)");
            System.out.println("3) Dólar (USD) para Real Brasileiro (BRL)");
            System.out.println("4) Real Brasileiro (BRL) para Dólar (USD)");
            System.out.println("5) Dólar (USD) para Euro (EUR)");
            System.out.println("6) Euro (EUR) para Dólar (USD)");
            System.out.println("***************************");

            System.out.print("Digite a opção: ");
            String option = input.nextLine();

            if (option.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            String fromCurrency = "";
            String toCurrency = "";

            switch (option) {
                case "1" -> {
                    fromCurrency = "USD";
                    toCurrency = "ARS";
                }
                case "2" -> {
                    fromCurrency = "ARS";
                    toCurrency = "USD";
                }
                case "3" -> {
                    fromCurrency = "USD";
                    toCurrency = "BRL";
                }
                case "4" -> {
                    fromCurrency = "BRL";
                    toCurrency = "USD";
                }
                case "5" -> {
                    fromCurrency = "USD";
                    toCurrency = "EUR";
                }
                case "6" -> {
                    fromCurrency = "EUR";
                    toCurrency = "USD";
                }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            String newAdress =
                    "https://v6.exchangerate-api.com/v6/2ed13809277136ba96fb30d9/latest/" + fromCurrency;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(newAdress))
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Taxes taxes = gson.fromJson(response.body(), Taxes.class);

            System.out.print("Digite o valor em " + fromCurrency + ": ");
            String valorInput = input.nextLine();

            if (valorInput.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            double value = Double.parseDouble(valorInput);
            double finalValue = 0;

            switch (toCurrency) {
                case "USD" -> finalValue = value * Double.parseDouble(taxes.getConversionRates().getToDolar());
                case "ARS" -> finalValue = value * Double.parseDouble(taxes.getConversionRates().getToPesosArg());
                case "BRL" -> finalValue = value * Double.parseDouble(taxes.getConversionRates().getToReal());
                case "EUR" -> finalValue = value * Double.parseDouble(taxes.getConversionRates().getToEur());
            }

            System.out.printf(
                    "%.2f %s corresponde a %.2f %s%n%n",
                    value, fromCurrency, finalValue, toCurrency
            );
        }

        input.close();
    }
}
