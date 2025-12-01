package TDHashProject;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class TelephoneDb {
    UserNode[] hashTable = new UserNode[MainFile.hashnum];
    private int totalProbes = 0;
    private int maxProbes = 0;
    private int recordCount = 0;

    public TelephoneDb() {
    }

    public void insert(String name, String address, String number) {
        int tableSize = hashTable.length;
        int hash1 = Math.abs(name.hashCode()) % tableSize;
        int hash2 = 1 + (Math.abs(name.hashCode()) % (tableSize - 1));
        int i = 0;
        int index = Math.floorMod(hash1, tableSize);
        List<Integer> collisionIndices = new ArrayList<>();
        while (i < tableSize && hashTable[index] != null) {
            if (hashTable[index].name.equals(name)) {
                hashTable[index].setAddress(address);
                hashTable[index].setNumber(number);
                System.out.println("Updated " + name + " at index " + index);
                return;
            }
            collisionIndices.add(index);
            i++;
            index = Math.floorMod(hash1 + i * hash2, tableSize);
        }
        if (i >= tableSize) {
            System.out.println("Hash table is full! Cannot insert: " + name);
            return;
        }
        hashTable[index] = new UserNode(name, address, number);
        totalProbes += i;
        recordCount++;
        if (i > maxProbes)
            maxProbes = i;
        System.out.println("Inserted " + name + " at index " + index + " with " + i + " probes.");
        if (!collisionIndices.isEmpty())
            System.out.println("Collisions at indices: " + collisionIndices);
    }

    public UserNode retrieve(String name) {
        int tableSize = hashTable.length;
        int hash1 = Math.abs(name.hashCode()) % tableSize;
        int hash2 = 1 + (Math.abs(name.hashCode()) % (tableSize - 1));
        int i = 0;
        int index = Math.floorMod(hash1, tableSize);
        while (i < tableSize) {
            if (hashTable[index] == null)
                return null;
            if (hashTable[index].name.equals(name))
                return hashTable[index];
            i++;
            index = Math.floorMod(hash1 + i * hash2, tableSize);
        }
        return null;
    }

    public UserNode delete(String name) {
        int tableSize = hashTable.length;
        int hash1 = Math.abs(name.hashCode()) % tableSize;
        int hash2 = 1 + (Math.abs(name.hashCode()) % (tableSize - 1));
        int i = 0;
        int index = Math.floorMod(hash1, tableSize);
        while (i < tableSize) {
            if (hashTable[index] == null)
                return null;
            if (hashTable[index].name.equals(name)) {
                UserNode deleted = hashTable[index];
                hashTable[index] = null;
                return deleted;
            }
            i++;
            index = Math.floorMod(hash1 + i * hash2, tableSize);
        }
        return null;
    }

    public void displayBook() {
        for (int index = 0; index < hashTable.length; index++) {
            System.out.print("Telephone Database [" + index + "]: ");
            if (hashTable[index] != null) {
                System.out.println(hashTable[index].name + ", " +
                        hashTable[index].address + ", " +
                        hashTable[index].number);
            } else {
                System.out.println("Empty");
            }
        }
    }

    public void writeOutput() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("output_file.csv"))) {
            writer.write("Name,Address,Phone Number\n");
            for (UserNode node : hashTable) {
                if (node != null) {
                    writer.write(node.name + "," + node.address + "," + node.number + "\n");
                    System.out.println("Writing record: " + node.name); // Debug print
                }
            }
        } catch (Exception e) {
            System.out.println("Error writing to output_file.csv: " + e.getMessage());
        }
    }

    public void printSummary() {
        System.out.println("Total records inserted: " + recordCount);
        System.out.println("Total probes: " + totalProbes);
        System.out
                .println("Average probes per insert: " + (recordCount == 0 ? 0 : (totalProbes / (double) recordCount)));
        System.out.println("Max probes for any insert: " + maxProbes);
    }
}
