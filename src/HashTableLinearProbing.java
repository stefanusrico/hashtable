public class HashTableLinearProbing {
    private int[] table;
    private boolean[] isOccupied;
    private int size;

    public HashTableLinearProbing(int size) {
        this.size = size;
        table = new int[size];
        isOccupied = new boolean[size];
    }

    private int hash(int key) {
        return key % size;
    }

    public void insert(int key) {
        int originalIndex = hash(key);
        int index = originalIndex;
        int probeCount = 0;

        System.out.println("Insert " + key + " -> h(" + key + ") = " + key + " mod " + size + " = " + originalIndex);

        while (isOccupied[index]) {
            System.out.println("  Slot " + index + " sudah terisi (" + table[index] + "), linear probing...");
            probeCount++;
            if (probeCount == size) {
                System.out.println("  Tabel penuh, gagal menyisipkan " + key);
                return;
            }
            index = (originalIndex + probeCount) % size;
        }

        table[index] = key;
        isOccupied[index] = true;
        System.out.println("  -> Ditempatkan di index " + index);
    }

    public void printTable() {
        System.out.println("\n=== Isi Hash Table ===");
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + " : " + (isOccupied[i] ? String.valueOf(table[i]) : "-"));
        }
    }

    public static void main(String[] args) {
        int[] data = {72, 27, 36, 45, 63, 82, 94, 105};
        HashTableLinearProbing ht = new HashTableLinearProbing(8);

        for (int key : data) {
            ht.insert(key);
        }

        ht.printTable();
    }
}