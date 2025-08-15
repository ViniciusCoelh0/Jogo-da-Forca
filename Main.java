import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> palavrasList = new ArrayList<>();

        int option = -1;

        while (true) {

            System.out.println("1 - Adiconar palavras na lista do jogo");
            System.out.println("2 - Iniciar jogo");
            System.out.println("3 - Lista de palavras");
            System.out.println("4 - Sair");

            try {
                option = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Por favor, digite um número valido.");
                sc.nextLine();
                option = -1;
            }

            switch (option) {
                case 1 -> adicionarPalavras(sc, palavrasList);

                case 2 -> iniciandoJogo(sc, palavrasList);

                case 3 -> {
                    System.out.println("---------------------------");
                    for (int i = 0; i < palavrasList.size(); i++) {
                        System.out.println((i + 1) + " - " + palavrasList.get(i));
                    }
                    System.out.println("---------------------------");
                }

                case 4 -> {
                    System.out.println("Saindo do jogo. Até a próxima!");
                    System.exit(4);
                }

            }
        }

    }

    private static void adicionarPalavras(Scanner sc, List<String> palavrasList) {
        int quantidadePalvras = 0;
        System.out.println("Quantas palavras gostaria de adicionar: ");

        if (sc.hasNextInt()) {
            quantidadePalvras = sc.nextInt();
        } else {
            System.out.println("Por favor, digite um número valido");
            sc.nextLine();
            return;
        }

        sc.nextLine();
        System.out.println("Digite as palavras sem acentução");
        for (int i = 0; i < quantidadePalvras; i++) {
            while (true) {
                System.out.println("Digite a palavra " + (i + 1) + ": ");
                String palavra = sc.nextLine().trim().toLowerCase();
                if (palavra.length() > 1 && palavra.matches("[a-z ]+")) {
                    palavrasList.add(palavra);
                    break;
                } else {
                    System.out.println("Entrada inválida! Digite palavras com mais de 1 caractere.");
                }
            }
        }
    }

    private static void iniciandoJogo(Scanner sc, List<String> palavrasList) {
        List<Character> letrasErradas = new ArrayList<>();

//      Verificar se existe palavras na lista para iniciar o jogo
        if (palavrasList.isEmpty()) {
            System.out.println("Ainda não tem palavras na lista de palavras, adicione algumas para começar.");
            return;
        }

//      Escolhe uma palavra aleatoria
        Random random = new Random();
        int numero = random.nextInt(0, palavrasList.size());
        String palavraSecreta = palavrasList.get(numero);

//      Esconde a palavra
        char[] escondendoPalavra = new char[palavraSecreta.length()];
        for (int i = 0; i < escondendoPalavra.length; i++) {
            if (palavraSecreta.charAt(i) == ' ') {
                escondendoPalavra[i] = ' ';
            } else {
                escondendoPalavra[i] = '_';
            }
        }

        //Condições de vitoria
        boolean completa = false;
        int vidas = 5;

        while (vidas != 0 && !completa) {
            System.out.println("Chances de erro: " + vidas);
            System.out.println("Letras erradas: " + letrasErradas);
            System.out.println("Digite uma letra: ");
            System.out.println();
            System.out.println(escondendoPalavra);

            String letraJogador = sc.next().toLowerCase();
            char letra = letraJogador.charAt(0);

            if (palavraSecreta.contains(letraJogador)) {
                for (int i = 0; i < palavraSecreta.length(); i++) {
                    if (palavraSecreta.charAt(i) == letra) {
                        escondendoPalavra[i] = letra;
                    }
                }

                for (char c : escondendoPalavra) {
                    System.out.print(c + " ");
                }
                System.out.println();

//              Verifica se o jogador acertou todas as letras
                completa = true;
                for (char c : escondendoPalavra) {
                    if (c == '_') {
                        completa = false;
                        break;
                    }
                }
                if (completa) {
                    System.out.println("Parabéns, você acertou todas as letras, a palavra era: " + palavraSecreta);
                }
//          Verifica se o jogador errou alguma letra
            } else {
                letrasErradas.add(letra);
                System.out.println("A palavra não contém essa letra: " + letraJogador);
                System.out.println("Letras erradas: " + letrasErradas);
                vidas -= 1;
            }

//          Verifica se ainda tem vidas
            if (vidas <= 0) {
                System.out.println("Suas vidas acabaram, você perdeu.");
                System.out.println("A palavra era: " + palavraSecreta);
            }
        }
    }
}
