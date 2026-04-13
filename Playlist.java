public class Playlist implements PlaylistTAD {
    private int[] items;
    private int count;
    private int capacity;

    public Playlist(int size) {
        this.capacity = size;
        this.items = new int[capacity];
        this.count = 0;
    }

    @Override public boolean isEmpty()
    { return count == 0; }

    @Override public boolean isFull()
    { return count == capacity; }

    @Override public int count()
    { return count; }

    @Override
    public void addLast(int musicId) {
        if (isFull()) {
            System.out.println("[!] Erro: Playlist lotada.");
            return;
        }
        items[count++] = musicId;
        System.out.println("[+] Música " + musicId + " adicionada ao final da fila.");
    }

    @Override
    public void addFirst(int musicId) {
        if (isFull()) {
            System.out.println("[!] Erro: Playlist lotada.");
            return;
        }
        for (int i = count; i > 0; i--) items[i] = items[i - 1];
        items[0] = musicId;
        count++;
        System.out.println("[+] Música " + musicId + " definida como 'Ouvir Agora'.");
    }

    @Override
    public void insertAt(int index, int musicId) {
        if (isFull() || index < 0 || index > count) {
            System.out.println("[!] Erro: Posição inválida ou playlist cheia.");
            return;
        }
        for (int i = count; i > index; i--) items[i] = items[i - 1];
        items[index] = musicId;
        count++;
        System.out.println("[+] Música " + musicId + " inserida na posição " + index);
    }

    @Override
    public void addSorted(int musicId) {
        if (isFull()) return;
        int i = count - 1;
        while (i >= 0 && items[i] > musicId) {
            items[i + 1] = items[i];
            i--;
        }
        items[i + 1] = musicId;
        count++;
        System.out.println("[+] Música " + musicId + " inserida na ordem da biblioteca.");
    }

    @Override
    public void removeLast() {
        if (isEmpty()) return;
        System.out.println("[-] Música " + items[--count] + " removida do final.");
    }

    @Override
    public void removeFirst() {
        if (isEmpty()) return;
        System.out.println("[-] Faixa " + items[0] + " removida do início.");
        for (int i = 0; i < count - 1; i++) items[i] = items[i + 1];
        count--;
    }

    @Override
    public void removeAt(int index) {
        if (index < 0 || index >= count) return;
        System.out.println("[-] Removida música da posição " + index);
        for (int i = index; i < count - 1; i++) items[i] = items[i + 1];
        count--;
    }

    @Override
    public void remove(int musicId) {
        int index = find(musicId);
        if (index != -1) removeAt(index);
        else System.out.println("[!] Música ID " + musicId + " não encontrada.");
    }

    @Override
    public int find(int musicId) {
        for (int i = 0; i < count; i++) {
            if (items[i] == musicId) return i;
        }
        return -1;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        return items[index];
    }

    @Override
    public void set(int index, int musicId) {
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        items[index] = musicId;
        System.out.println("[*] Música na posição " + index + " atualizada para ID " + musicId);
    }

    @Override
    public void display() {
        if(isEmpty()){
            System.out.println("Sua Playlist está vazia.");
            return;
        }
        System.out.print("\n--- SUA PLAYLIST ---\n[ ");
        for (int i = 0; i < count; i++) {
            System.out.print("ID:" + items[i] + " ");
        }
        System.out.println("]\n--------------------");
    }
}