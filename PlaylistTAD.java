public interface PlaylistTAD {
    void addLast(int musicId);
    void addFirst(int musicId);
    void insertAt(int index, int musicId);
    void addSorted(int musicId);
    void removeLast();
    void removeFirst();
    void removeAt(int index);
    void remove(int musicId);
    int find(int musicId);
    int get(int index);
    void set(int index, int musicId);
    boolean isEmpty();
    boolean isFull();
    int count();
    void display();
}