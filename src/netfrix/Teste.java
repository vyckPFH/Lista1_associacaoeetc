package netfrix;

import java.util.LinkedList;
import java.util.Scanner;

public class Teste {

    private static Usuario profRoberta;
    private static Usuario odair;
    private static Usuario hebert;
    private static Usuario aluno;

    private static Filme starWars4, starWars5, starWars6;
    private static Filme senhorDosAneis1, senhorDosAneis2, senhorDosAneis3;
    private static Filme moana, frozen, toyStory, shrek, divertidamente, encanto;

    private static Perfil robertaPrincipal, robertaKids;
    private static Perfil odairPrincipal, odairKids;
    private static Perfil hebertPrincipal, hebertKids;
    private static Perfil alunoPrincipal, alunoKids;

    final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        criarBancoDeTeste();

        int opcao;

        do {
            System.out.println("\n=== MENU NETFRIX ===");
            System.out.println("1 - Ver perfis de um usuário");
            System.out.println("2 - Ver filmes assistidos por um perfil");
            System.out.println("3 - Ver elenco de um filme");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    consultarPerfisDoUsuario();
                    break;
                case 2:
                    consultarFilmesDoPerfil();
                    break;
                case 3:
                    consultarElencoDoFilme();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    public static void consultarPerfisDoUsuario() {
        System.out.println("\n=== PERFIS DE USUÁRIO ===");
        System.out.println("Escolha um usuário:");
        System.out.println("1 - Roberta (beta)");
        System.out.println("2 - Odair");
        System.out.println("3 - Hebert");
        System.out.println("4 - Aluno");
        System.out.print("Opção: ");

        int op = sc.nextInt();
        Usuario usuario = null;

        switch (op) {
            case 1:
                usuario = profRoberta;

                break;
            case 2:
                usuario = odair;
                break;
            case 3:
                usuario = hebert;
                break;
            case 4:
                usuario = aluno;
                break;
            default:
                System.out.println("Usuário inválido!");
                return;
        }
        for (Perfil per : usuario.getPerfis()) {
            System.out.println(per.getNome());
        }
    }

    public static void consultarFilmesDoPerfil() {
        System.out.println("\n=== FILMES ASSISTIDOS POR PERFIL ===");
        System.out.println("Escolha um perfil:");
        System.out.println("1 - Roberta Principal");
        System.out.println("2 - Roberta Kids");
        System.out.println("3 - Odair Principal");
        System.out.println("4 - Odair Kids");
        System.out.println("5 - Hebert Principal");
        System.out.println("6 - Hebert Kids");
        System.out.println("7 - Aluno Principal");
        System.out.println("8 - Aluno Kids");
        System.out.print("Opção: ");

        int op = sc.nextInt();
        Perfil perfil = null;
        String nomePerfil = "";

        switch (op) {
            case 1:
                perfil = robertaPrincipal;
                nomePerfil = "Roberta Principal";
                break;
            case 2:
                perfil = robertaKids;
                nomePerfil = "Roberta Kids";
                break;
            case 3:
                perfil = odairPrincipal;
                nomePerfil = "Odair Principal";
                break;
            case 4:
                perfil = odairKids;
                nomePerfil = "Odair Kids";
                break;
            case 5:
                perfil = hebertPrincipal;
                nomePerfil = "Hebert Principal";
                break;
            case 6:
                perfil = hebertKids;
                nomePerfil = "Hebert Kids";
                break;
            case 7:
                perfil = alunoPrincipal;
                nomePerfil = "Aluno Principal";
                break;
            case 8:
                perfil = alunoKids;
                nomePerfil = "Aluno Kids";
                break;
            default:
                System.out.println("Perfil inválido!");
                return;

        }

        System.out.println("\nFilmes assistidos por " + nomePerfil + ":");
        for (Filme f : perfil.getFilmes()) {
            System.out.println("  - " + f.getNome() + " (" + f.getDiretor() + ")");
        }
    }

    public static void consultarElencoDoFilme() {
        System.out.println("\n=== ELENCO DE FILME ===");
        System.out.println("Escolha um filme:");
        System.out.println("1 - Star Wars IV");
        System.out.println("2 - Star Wars V");
        System.out.println("3 - Star Wars VI");
        System.out.println("4 - Senhor dos Anéis 1");
        System.out.println("5 - Senhor dos Anéis 2");
        System.out.println("6 - Senhor dos Anéis 3");
        System.out.println("7 - Moana");
        System.out.println("8 - Frozen");
        System.out.println("9 - Toy Story");
        System.out.println("10 - Shrek");
        System.out.println("11 - Divertidamente");
        System.out.println("12 - Encanto");
        System.out.print("Opção: ");

        int op = sc.nextInt();
        Filme filme = null;

        switch (op) {
            case 1:
                filme = starWars4;
                break;
            case 2:
                filme = starWars5;
                break;
            case 3:
                filme = starWars6;
                break;
            case 4:
                filme = senhorDosAneis1;
                break;
            case 5:
                filme = senhorDosAneis2;
                break;
            case 6:
                filme = senhorDosAneis3;
                break;
            case 7:
                filme = moana;
                break;
            case 8:
                filme = frozen;
                break;
            case 9:
                filme = toyStory;
                break;
            case 10:
                filme = shrek;
                break;
            case 11:
                filme = divertidamente;
                break;
            case 12:
                filme = encanto;
                break;
            default:
                System.out.println("Filme inválido!");
                return;
        }

        System.out.println("\nElenco de " + filme.getNome() + ":");
        for (String ator : filme.getElenco()) {
            System.out.println("  - " + ator);
        }
    }

    public static void criarBancoDeTeste() {

        profRoberta = new Usuario("beta", new LinkedList<Perfil>());
        odair = new Usuario("odair", new LinkedList<Perfil>());
        hebert = new Usuario("herbet", new LinkedList<Perfil>());
        aluno = new Usuario("aluno", new LinkedList<Perfil>());

        // Elencos Star Wars
        LinkedList<String> elencoStarWars4 = new LinkedList<>();
        elencoStarWars4.add("Mark Hamill");
        elencoStarWars4.add("Harrison Ford");
        elencoStarWars4.add("Carrie Fisher");

        LinkedList<String> elencoStarWars5 = new LinkedList<>();
        elencoStarWars5.add("Mark Hamill");
        elencoStarWars5.add("Harrison Ford");
        elencoStarWars5.add("Carrie Fisher");

        LinkedList<String> elencoStarWars6 = new LinkedList<>();
        elencoStarWars6.add("Mark Hamill");
        elencoStarWars6.add("Harrison Ford");
        elencoStarWars6.add("Carrie Fisher");

        // Elencos Senhor dos Anéis
        LinkedList<String> elencoSDA1 = new LinkedList<>();
        elencoSDA1.add("Elijah Wood");
        elencoSDA1.add("Ian McKellen");
        elencoSDA1.add("Viggo Mortensen");

        LinkedList<String> elencoSDA2 = new LinkedList<>();
        elencoSDA2.add("Elijah Wood");
        elencoSDA2.add("Ian McKellen");
        elencoSDA2.add("Viggo Mortensen");

        LinkedList<String> elencoSDA3 = new LinkedList<>();
        elencoSDA3.add("Elijah Wood");
        elencoSDA3.add("Ian McKellen");
        elencoSDA3.add("Viggo Mortensen");

        // Elencos Filmes Infantis
        LinkedList<String> elencoMoana = new LinkedList<>();
        elencoMoana.add("Auli'i Cravalho");
        elencoMoana.add("Dwayne Johnson");
        elencoMoana.add("Rachel House");

        LinkedList<String> elencoFrozen = new LinkedList<>();
        elencoFrozen.add("Kristen Bell");
        elencoFrozen.add("Idina Menzel");
        elencoFrozen.add("Josh Gad");

        LinkedList<String> elencoToyStory = new LinkedList<>();
        elencoToyStory.add("Tom Hanks");
        elencoToyStory.add("Tim Allen");
        elencoToyStory.add("Joan Cusack");

        LinkedList<String> elencoShrek = new LinkedList<>();
        elencoShrek.add("Mike Myers");
        elencoShrek.add("Eddie Murphy");
        elencoShrek.add("Cameron Diaz");

        LinkedList<String> elencoDivertidamente = new LinkedList<>();
        elencoDivertidamente.add("Amy Poehler");
        elencoDivertidamente.add("Phyllis Smith");
        elencoDivertidamente.add("Bill Hader");

        LinkedList<String> elencoEncanto = new LinkedList<>();
        elencoEncanto.add("Stephanie Beatriz");
        elencoEncanto.add("María Cecilia Botero");
        elencoEncanto.add("John Leguizamo");

        starWars4 = new Filme("Star Wars: Episódio IV - Uma Nova Esperança", "George Lucas", elencoStarWars4);
        starWars5 = new Filme("Star Wars: Episódio V - O Império Contra-Ataca", "Irvin Kershner", elencoStarWars5);
        starWars6 = new Filme("Star Wars: Episódio VI - O Retorno de Jedi", "Richard Marquand", elencoStarWars6);

        senhorDosAneis1 = new Filme("O Senhor dos Anéis: A Sociedade do Anel", "Peter Jackson", elencoSDA1);
        senhorDosAneis2 = new Filme("O Senhor dos Anéis: As Duas Torres", "Peter Jackson", elencoSDA2);
        senhorDosAneis3 = new Filme("O Senhor dos Anéis: O Retorno do Rei", "Peter Jackson", elencoSDA3);

        moana = new Filme("Moana", "Ron Clements", elencoMoana);
        frozen = new Filme("Frozen", "Chris Buck", elencoFrozen);
        toyStory = new Filme("Toy Story", "John Lasseter", elencoToyStory);
        shrek = new Filme("Shrek", "Andrew Adamson", elencoShrek);
        divertidamente = new Filme("Divertidamente", "Pete Docter", elencoDivertidamente);
        encanto = new Filme("Encanto", "Byron Howard", elencoEncanto);

        robertaPrincipal = new Perfil(profRoberta, "robertaPrincipal", new LinkedList<>());
        robertaKids = new Perfil(profRoberta, "robertaKids", new LinkedList<>());
        profRoberta.getPerfis().add(robertaPrincipal);
        profRoberta.getPerfis().add(robertaKids);

        robertaPrincipal.getFilmes().add(starWars4);
        robertaPrincipal.getFilmes().add(starWars5);
        robertaPrincipal.getFilmes().add(starWars6);
        robertaKids.getFilmes().add(moana);
        robertaKids.getFilmes().add(frozen);
        robertaKids.getFilmes().add(toyStory);

        odairPrincipal = new Perfil(odair, "odairPrincipal", new LinkedList<>());
        odair.getPerfis().add(odairPrincipal);

        odairPrincipal.getFilmes().add(starWars4);
        odairPrincipal.getFilmes().add(senhorDosAneis2);
        odairPrincipal.getFilmes().add(starWars6);

        hebertPrincipal = new Perfil(hebert, "hebertPrincipal", new LinkedList<>());
        hebertKids = new Perfil(hebert, "hebertKids", new LinkedList<>());
        hebert.getPerfis().add(hebertPrincipal);
        hebert.getPerfis().add(hebertKids);

        hebertPrincipal.getFilmes().add(senhorDosAneis2);
        hebertPrincipal.getFilmes().add(senhorDosAneis1);
        hebertPrincipal.getFilmes().add(senhorDosAneis3);
        hebertKids.getFilmes().add(toyStory);
        hebertKids.getFilmes().add(shrek);
        hebertKids.getFilmes().add(frozen);

        alunoPrincipal = new Perfil(aluno, "alunoPrincipal", new LinkedList<>());
        alunoKids = new Perfil(aluno, "alunoKids", new LinkedList<>());
        aluno.getPerfis().add(alunoPrincipal);
        aluno.getPerfis().add(alunoKids);

        alunoPrincipal.getFilmes().add(starWars4);
        alunoPrincipal.getFilmes().add(senhorDosAneis1);
        alunoPrincipal.getFilmes().add(divertidamente);
        alunoKids.getFilmes().add(moana);
        alunoKids.getFilmes().add(frozen);
        alunoKids.getFilmes().add(encanto);

        // Adicionando perfis aos usuários

    }
}
