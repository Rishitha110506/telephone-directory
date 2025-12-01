package TDHashProject;

public class UserNode {
    String name, address, number;
    UserNode next;

    public UserNode(String name, String address, String number) {
        this.name = name;
        this.address = address;
        this.number = number;
        this.next = null;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getNumber() {
        return number;
    }

    public UserNode getNext() {
        return next;
    }

    public void setNext(UserNode n) {
        next = n;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
