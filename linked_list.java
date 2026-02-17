import java.util.Scanner;

class Node {
    public String nim;
    public String name;
    public Node next;

    public Node(String nim, String name) {
        this.nim = nim;
        this.name = name;
        this.next = null;
    }
}

class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        this.head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int count() {
        int c = 0;
        Node curr = head;
        while (curr != null) {
            c++;
            curr = curr.next;
        }
        return c;
    }

    public void insertAtBeginning(String nim, String name) {
        Node node = new Node(nim, name);
        node.next = head;
        head = node;
    }

    public void insertAtEnd(String nim, String name) {
        Node node = new Node(nim, name);
        if (head == null) {
            head = node;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = node;
    }

    public void insertAtPosition(int pos, String nim, String name) throws Exception {
        if (pos < 1 || pos > count() + 1) {
            throw new Exception("Position out of range");
        }
        if (pos == 1) {
            insertAtBeginning(nim, name);
            return;
        }
        Node node = new Node(nim, name);
        Node curr = head;
        int idx = 1;
        while (idx < pos - 1 && curr != null) {
            curr = curr.next;
            idx++;
        }
        node.next = curr.next;
        curr.next = node;
    }

    public Node deleteFromBeginning() throws Exception {
        if (head == null) {
            throw new Exception("List is empty");
        }
        Node removed = head;
        head = head.next;
        return removed;
    }

    public Node deleteFromEnd() throws Exception {
        if (head == null) {
            throw new Exception("List is empty");
        }
        if (head.next == null) {
            Node removed = head;
            head = null;
            return removed;
        }
        Node prev = null;
        Node curr = head;
        while (curr.next != null) {
            prev = curr;
            curr = curr.next;
        }
        prev.next = null;
        return curr;
    }

    public Node deleteAtPosition(int pos) throws Exception {
        int n = count();
        if (n == 0) {
            throw new Exception("List is empty");
        }
        if (pos < 1 || pos > n) {
            throw new Exception("Position out of range");
        }
        if (pos == 1) {
            return deleteFromBeginning();
        }
        Node curr = head;
        int idx = 1;
        while (idx < pos - 1 && curr != null) {
            curr = curr.next;
            idx++;
        }
        Node removed = curr.next;
        curr.next = removed.next;
        return removed;
    }

    public Node deleteFirstOccurrenceByNim(String nim) {
        if (head == null) {
            return null;
        }
        if (head.nim.equals(nim)) {
            try {
                return deleteFromBeginning();
            } catch (Exception e) {
                return null;
            }
        }
        Node prev = head;
        Node curr = head.next;
        while (curr != null) {
            if (curr.nim.equals(nim)) {
                prev.next = curr.next;
                return curr;
            }
            prev = curr;
            curr = curr.next;
        }
        return null;
    }

    public void showAll() {
        if (isEmpty()) {
            System.out.println("Tidak ada data.");
            return;
        }
        System.out.println("Daftar mahasiswa:");
        Node curr = head;
        int idx = 1;
        while (curr != null) {
            System.out.println(idx + ". NIM: " + curr.nim + " | Nama: " + curr.name);
            curr = curr.next;
            idx++;
        }
    }
}

public class StudentApp {
    private static SinglyLinkedList sll = new SinglyLinkedList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String menu = "\nMenu:\n" +
                "1. Insert at beginning\n" +
                "2. Insert at given position\n" +
                "3. Insert at end\n" +
                "4. Delete from beginning\n" +
                "5. Delete given position\n" +
                "6. Delete from end\n" +
                "7. Delete first occurrence (by NIM)\n" +
                "8. Show data\n" +
                "9. Exit\n";

        while (true) {
            System.out.print(menu);
            System.out.print("Pilih menu (1-9): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka 1-9.");
                continue;
            }

            try {
                if (choice == 1) {
                    String[] data = promptStudent();
                    sll.insertAtBeginning(data[0], data[1]);
                    System.out.println("Data ditambahkan di depan.");

                } else if (choice == 2) {
                    int total = sll.count();
                    System.out.println("Jumlah data saat ini: " + total);
                    System.out.print("Masukkan posisi (1.." + (total + 1) + "): ");
                    int pos;
                    try {
                        pos = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Posisi tidak valid.");
                        continue;
                    }
                    String[] data = promptStudent();
                    sll.insertAtPosition(pos, data[0], data[1]);
                    System.out.println("Data ditambahkan pada posisi " + pos + ".");

                } else if (choice == 3) {
                    String[] data = promptStudent();
                    sll.insertAtEnd(data[0], data[1]);
                    System.out.println("Data ditambahkan di akhir.");

                } else if (choice == 4) {
                    Node removed = sll.deleteFromBeginning();
                    System.out.println("Menghapus dari depan: NIM=" + removed.nim + ", Nama=" + removed.name);

                } else if (choice == 5) {
                    int total = sll.count();
                    if (total == 0) {
                        System.out.println("List kosong.");
                        continue;
                    }
                    System.out.print("Masukkan posisi (1.." + total + "): ");
                    int pos;
                    try {
                        pos = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Posisi tidak valid.");
                        continue;
                    }
                    Node removed = sll.deleteAtPosition(pos);
                    System.out.println("Menghapus posisi " + pos + ": NIM=" + removed.nim + ", Nama=" + removed.name);

                } else if (choice == 6) {
                    Node removed = sll.deleteFromEnd();
                    System.out.println("Menghapus dari akhir: NIM=" + removed.nim + ", Nama=" + removed.name);

                } else if (choice == 7) {
                    System.out.print("Masukkan NIM yang akan dihapus: ");
                    String nim = scanner.nextLine().trim();
                    Node removed = sll.deleteFirstOccurrenceByNim(nim);
                    if (removed != null) {
                        System.out.println("Menghapus: NIM=" + removed.nim + ", Nama=" + removed.name);
                    } else {
                        System.out.println("Data dengan NIM tersebut tidak ditemukan.");
                    }

                } else if (choice == 8) {
                    sll.showAll();

                } else if (choice == 9) {
                    System.out.println("Keluar. Terima kasih.");
                    break;

                } else {
                    System.out.println("Pilihan tidak tersedia. Masukkan 1-9.");
                }

            } catch (Exception e) {
                System.out.println("Operasi gagal: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static String[] promptStudent() {
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine().trim();
        System.out.print("Masukkan Nama: ");
        String name = scanner.nextLine().trim();
        return new String[]{nim, name};
    }
}
