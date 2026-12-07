package com.atel.disparos;

import com.atel.disparos.campanha.Canal;
import com.atel.disparos.campanha.infra.web.CampanhaRequest;
import com.atel.disparos.contato.domain.Contato;
import com.atel.disparos.contato.domain.ListaDestinatario;
import com.atel.disparos.usuario.infra.web.dto.LoginRequest;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Scanner;

public class Cli {

    private static final String BASE = "http://localhost:8080";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final Scanner scanner = new Scanner(System.in);
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        boolean continuar = true;
        boolean logado = false;
        while (!logado) {
            logado = login();
        }

        while (continuar) {
            System.out.println("Escolha: ");
            System.out.println("1 - Criar campanha ");
            System.out.println("2 - Listar campanhas ");
            System.out.println("3 - Disparar email ");
            System.out.println("4 - Disparar SMS ");
            System.out.println("5 - Agendar campanha ");
            System.out.println("6 - Cancelar agendamento ");
            System.out.println("0 - Sair ");
            System.out.println("Digite uma opcao: ");
            String opcao = scanner.nextLine();
            switch (opcao) {
                case "1" -> criarCampanha();
                case "2" -> listarCampanha();
                case "3" -> dispararCampanhaEmail();
                case "4" -> dispararCampanhaSMS();
                case "5" -> agendarCampanha();
                case "6" -> cancelarAgendamento();
                case "0" -> continuar = false;
                default -> System.out.println("opção invalida");
            }
        }
    }

    public static void criarCampanha() {
        System.out.println("Digite o nome do campanha: ");
        String nomeCampanha = scanner.nextLine();
        System.out.println("Digite o Assunto do campanha: ");
        String assuntoCampanha = scanner.nextLine();
        System.out.println("Digite o Conteúdo do campanha: ");
        String conteudoCampanha = scanner.nextLine();
        System.out.println("Digite o Canala (SMS, EMAIL, WHATSAPP) do campanha: ");
        String canalaCampanha = scanner.nextLine();

        CampanhaRequest campanha = new CampanhaRequest(nomeCampanha, assuntoCampanha, conteudoCampanha, Canal.valueOf(canalaCampanha.toUpperCase().trim()));
        System.out.println(enviar("POST", "/campanhas", campanha));
    }

    private static void listarCampanha() {
        System.out.println(enviar("GET", "/campanhas", null));
    }

    private static String enviar(String metodo, String caminho, Object corpo) {
        try {
            HttpRequest.Builder request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE + caminho))
                    .header("Content-Type", "application/json");
            if (metodo.equals("GET")) {
                request.GET();
            } else if (metodo.equals("DELETE")) {
                request.DELETE();
            } else {
                String json = mapper.writeValueAsString(corpo);
                request.POST(HttpRequest.BodyPublishers.ofString(json));
            }
            HttpResponse<String> response = client.send(request.build(), HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception exception) {
            return exception.getMessage();
        }
    }

    private static void dispararCampanhaEmail() {
        System.out.println("digite o id da campanha: ");
        String idCampanha = scanner.nextLine();
        System.out.println("digite o nome do contato para disparo: ");
        String nomeContato = scanner.nextLine();
        System.out.println("digite o email para disparo: ");
        String emailContato = scanner.nextLine();


        ListaDestinatario lista = new ListaDestinatario(
                null, null, "CLI",
                List.of(new Contato(1L, nomeContato, emailContato, Canal.EMAIL))
        );

        System.out.println(enviar("POST", "/campanhas/" + idCampanha + "/envios/disparar", lista));

    }

    private static void dispararCampanhaSMS() {
        System.out.println("digite o id da campanha: ");
        String idCampanha = scanner.nextLine();
        System.out.println("digite o nome do contato para disparo: ");
        String nomeContato = scanner.nextLine();
        System.out.println("digite o telefone para disparo: ");
        String smsContato = scanner.nextLine();


        ListaDestinatario lista = new ListaDestinatario(
                null, null, "CLI",
                List.of(new Contato(1L, nomeContato, smsContato, Canal.SMS))
        );

        System.out.println(enviar("POST", "/campanhas/" + idCampanha + "/envios/disparar", lista));

    }


    private static boolean login() {
        System.out.println("Email: ");
        String email = scanner.nextLine();
        System.out.println("Senha: ");
        String senha = scanner.nextLine();

        LoginRequest request = new LoginRequest(email, senha);
        String resposta = enviar("POST", "/login", request);

        if (resposta != null && resposta.contains("\"perfil\"")) {
            System.out.println("Seja muito bem vindo");
            return true;
        }
        System.out.println(resposta);
        return false;
    }

    private static void agendarCampanha() {
        System.out.println("Digite o id da campanha à ser disparada: ");
        String idCampanha = scanner.nextLine();

        System.out.println("digite a data e hora do disparo seguindo o formato (ex: 2026-12-07T10:00:00): ");
        String dataHora = scanner.nextLine();

        System.out.println(enviar("POST", "/campanhas/" + idCampanha + "/agendamento?dataHora=" + dataHora, null));
    }

    private static void cancelarAgendamento() {
        System.out.println("Digite o id da campanha à ser cancelada: ");
        String idCampanha = scanner.nextLine();

        System.out.println(enviar("DELETE", "/campanhas/" + idCampanha + "/agendamento", null));
        System.out.println("Agendamento cancelado com sucesso");
    }

}
