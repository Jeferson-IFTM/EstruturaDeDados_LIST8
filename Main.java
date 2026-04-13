import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Capacidade máxima da sua Playlist: ");
        Playlist lista = new Playlist(scanner.nextInt());

        int opt = -1;
        while (opt != 0) {
            System.out.println("\n--- SPOTIFY CONSOLE ---");
            System.out.println("1. Add ao Final      2. Ouvir Agora (Início)   3. Inserir em Posição");
            System.out.println("4. Add Ordenado      5. Remover Última         6. Remover Primeira");
            System.out.println("7. Remover p/ Posição 8. Remover p/ ID         9. Buscar Posição");
            System.out.println("10. Ver ID na Pos.   11. Alterar Música        12. Status");
            System.out.println("13. EXIBIR PLAYLIST  0. Sair");
            System.out.print("Sua escolha: ");
            opt = scanner.nextInt();

            switch (opt) {
                case 1 -> { System.out.print("ID da Música: "); lista.addLast(scanner.nextInt()); }
                case 2 -> { System.out.print("ID da Música: "); lista.addFirst(scanner.nextInt()); }
                case 3 -> {
                    System.out.print("Posição: "); int pos = scanner.nextInt();
                    System.out.print("ID da Música: "); lista.insertAt(pos, scanner.nextInt());
                }
                case 4 -> { System.out.print("ID da Música: "); lista.addSorted(scanner.nextInt()); }
                case 5 -> lista.removeLast();
                case 6 -> lista.removeFirst();
                case 7 -> { System.out.print("Posição: "); lista.removeAt(scanner.nextInt()); }
                case 8 -> { System.out.print("ID p/ Remover: "); lista.remove(scanner.nextInt()); }
                case 9 -> {
                    System.out.print("ID da Música: ");
                    int p = lista.find(scanner.nextInt());
                    System.out.println(p != -1 ? "Encontrada na posição: " + p : "Não encontrada.");
                }
                case 10 -> {
                    try {
                        System.out.print("Posição: ");
                        System.out.println("ID: " + lista.get(scanner.nextInt()));
                    } catch (Exception e) { System.out.println("Posição inválida."); }
                }
                case 11 -> {
                    try {
                        System.out.print("Posição: "); int idx = scanner.nextInt();
                        System.out.print("Novo ID: "); lista.set(idx, scanner.nextInt());
                    } catch (Exception e) { System.out.println("Erro ao atualizar."); }
                }
                case 12 -> {
                    System.out.println("Músicas: " + lista.count());
                    System.out.println("Vazia? " + (lista.isEmpty() ? "Sim" : "Não"));
                }
                case 13 -> lista.display();
                case 0 -> System.out.println("Saindo do Player...");
            }
        }
        scanner.close();
    }
}