package TDHashProject;

import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class LinkedList {

    UserNode[] TDArray = new UserNode[MainFile.hashnum];

    public LinkedList() {
        // Constructor
    }

    public void add(UserNode entry, int index) {
        if (TDArray[index] == null) {
            TDArray[index] = entry; // If list empty, make UserNode the first entry
        } else {
            UserNode firstNode = TDArray[index];
            entry.setNext(firstNode);
            TDArray[index] = entry;
        }
    }

    public UserNode get(String name, int index) {
        if (TDArray[index] == null) // if list empty
            return null;
        UserNode entry = TDArray[index];
        while (entry != null && !(entry.getName().equals(name))) {
            entry = entry.getNext();
        }
        return entry;
    }

    public UserNode remove(String name, int index) {
        if (TDArray[index] != null) {
            UserNode prev = null;
            UserNode entry = TDArray[index];
            while (entry.getNext() != null && !(entry.getName().equals(name))) {
                prev = entry;
                entry = entry.getNext();
            }
            if (entry.getName().equals(name)) {
                if (prev == null) {
                    TDArray[index] = entry.getNext();
                } else {
                    prev.setNext(entry.getNext());
                }
                return entry;
            } else {
                return null;
            }
        }
        return null;
    }

    public void display(int index) {
        UserNode pointer = TDArray[index];
        while (pointer != null) {
            System.out.print(pointer.name + ", " + pointer.address + ", " + pointer.number + " => ");
            pointer = pointer.getNext();
        }
        System.out.print("null");
    }

    public void print() throws IOException {
        FileWriter fw = new FileWriter("output_file.csv");
        BufferedWriter bw = new BufferedWriter(fw);
        for (int index = 0; index <= (MainFile.hashnum - 1); ++index) {
            UserNode pointer = TDArray[index];
            while (pointer != null) {
                bw.write(pointer.name + ", " + pointer.address + ", " + pointer.number + "\n");
                pointer = pointer.getNext();
            }
        }
        bw.flush();
        bw.close();
    }
}
