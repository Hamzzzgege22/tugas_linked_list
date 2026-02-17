class Node:
    def __init__(self, nim: str, name: str):
        self.nim = nim
        self.name = name
        self.next = None


class SinglyLinkedList:
    def __init__(self):
        self.head = None

    def is_empty(self):
        return self.head is None

    def count(self):
        c = 0
        curr = self.head
        while curr:
            c += 1
            curr = curr.next
        return c

    def insert_at_beginning(self, nim, name):
        node = Node(nim, name)
        node.next = self.head
        self.head = node

    def insert_at_end(self, nim, name):
        node = Node(nim, name)
        if self.head is None:
            self.head = node
            return
        curr = self.head
        while curr.next:
            curr = curr.next
        curr.next = node

    def insert_at_position(self, pos, nim, name):
        # pos is 1-based, valid range: 1 .. count+1
        if pos < 1 or pos > self.count() + 1:
            raise IndexError("Position out of range")
        if pos == 1:
            self.insert_at_beginning(nim, name)
            return
        node = Node(nim, name)
        curr = self.head
        idx = 1
        while idx < pos - 1 and curr:
            curr = curr.next
            idx += 1
        node.next = curr.next
        curr.next = node

    def delete_from_beginning(self):
        if self.head is None:
            raise IndexError("List is empty")
        removed = self.head
        self.head = self.head.next
        return removed

    def delete_from_end(self):
        if self.head is None:
            raise IndexError("List is empty")
        if self.head.next is None:
            removed = self.head
            self.head = None
            return removed
        prev = None
        curr = self.head
        while curr.next:
            prev = curr
            curr = curr.next
        prev.next = None
        return curr

    def delete_at_position(self, pos):
        # pos is 1-based, valid 1..count
        n = self.count()
        if n == 0:
            raise IndexError("List is empty")
        if pos < 1 or pos > n:
            raise IndexError("Position out of range")
        if pos == 1:
            return self.delete_from_beginning()
        curr = self.head
        idx = 1
        while idx < pos - 1 and curr:
            curr = curr.next
            idx += 1
        removed = curr.next
        curr.next = removed.next
        return removed

    def delete_first_occurrence_by_nim(self, nim):
        if self.head is None:
            return None
        if self.head.nim == nim:
            return self.delete_from_beginning()
        prev = self.head
        curr = self.head.next
        while curr:
            if curr.nim == nim:
                prev.next = curr.next
                return curr
            prev = curr
            curr = curr.next
        return None

    def show_all(self):
        items = []
        curr = self.head
        idx = 1
        while curr:
            items.append((idx, curr.nim, curr.name))
            curr = curr.next
            idx += 1
        return items


def prompt_student():
    nim = input("Masukkan NIM: ").strip()
    name = input("Masukkan Nama: ").strip()
    return nim, name


def main():
    sll = SinglyLinkedList()
    menu = '''
Menu:
1. Insert at beginning
2. Insert at given position
3. Insert at end
4. Delete from beginning
5. Delete given position
6. Delete from end
7. Delete first occurrence (by NIM)
8. Show data
9. Exit
'''
    while True:
        print(menu)
        try:
            choice = int(input("Pilih menu (1-9): ").strip())
        except ValueError:
            print("Input tidak valid. Masukkan angka 1-9.")
            continue

        try:
            if choice == 1:
                nim, name = prompt_student()
                sll.insert_at_beginning(nim, name)
                print("Data ditambahkan di depan.")

            elif choice == 2:
                total = sll.count()
                print(f"Jumlah data saat ini: {total}")
                try:
                    pos = int(input(f"Masukkan posisi (1..{total+1}): ").strip())
                except ValueError:
                    print("Posisi tidak valid.")
                    continue
                nim, name = prompt_student()
                sll.insert_at_position(pos, nim, name)
                print(f"Data ditambahkan pada posisi {pos}.")

            elif choice == 3:
                nim, name = prompt_student()
                sll.insert_at_end(nim, name)
                print("Data ditambahkan di akhir.")

            elif choice == 4:
                removed = sll.delete_from_beginning()
                print(f"Menghapus dari depan: NIM={removed.nim}, Nama={removed.name}")

            elif choice == 5:
                total = sll.count()
                if total == 0:
                    print("List kosong.")
                    continue
                try:
                    pos = int(input(f"Masukkan posisi (1..{total}): ").strip())
                except ValueError:
                    print("Posisi tidak valid.")
                    continue
                removed = sll.delete_at_position(pos)
                print(f"Menghapus posisi {pos}: NIM={removed.nim}, Nama={removed.name}")

            elif choice == 6:
                removed = sll.delete_from_end()
                print(f"Menghapus dari akhir: NIM={removed.nim}, Nama={removed.name}")

            elif choice == 7:
                nim = input("Masukkan NIM yang akan dihapus: ").strip()
                removed = sll.delete_first_occurrence_by_nim(nim)
                if removed:
                    print(f"Menghapus: NIM={removed.nim}, Nama={removed.name}")
                else:
                    print("Data dengan NIM tersebut tidak ditemukan.")

            elif choice == 8:
                items = sll.show_all()
                if not items:
                    print("Tidak ada data.")
                else:
                    print("Daftar mahasiswa:")
                    for idx, nim, name in items:
                        print(f"{idx}. NIM: {nim} | Nama: {name}")

            elif choice == 9:
                print("Keluar. Terima kasih.")
                break

            else:
                print("Pilihan tidak tersedia. Masukkan 1-9.")

        except IndexError as e:
            print("Operasi gagal:", e)
        except Exception as e:
            print("Terjadi kesalahan:", e)


if __name__ == '__main__':
    main()
