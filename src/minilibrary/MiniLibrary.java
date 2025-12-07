import java.util.ArrayList;
import java.util.Scanner;

// 1. Class đại diện cho cuốn sách
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed; // false = có sẵn, true = đã mượn

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    // Getters và Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }

    @Override
    public String toString() {
        String status = isBorrowed ? "[ĐÃ MƯỢN]" : "[CÓ SẴN]";
        return String.format("ID: %d | %-20s | Tác giả: %-15s | %s", id, title, author, status);
    }
}

// 2. Class chính để quản lý (Chứa hàm main)
public class MiniLibrary {
    static ArrayList<Book> library = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int bookIdCounter = 1; // Tự động tăng ID

    public static void main(String[] args) {
        // Dữ liệu mẫu
        library.add(new Book(bookIdCounter++, "Lap trinh Java", "Nam Dinh"));
        library.add(new Book(bookIdCounter++, "Cau truc du lieu", "Nguyen Van A"));
        library.add(new Book(bookIdCounter++, "Mang may tinh", "Tran Van B"));

        System.out.println("=== HỆ THỐNG QUẢN LÝ THƯ VIỆN MINI ===");
        
        // 1. Chức năng Đăng nhập
        if (login()) {
            showMenu();
        } else {
            System.out.println("Đăng nhập thất bại! Kết thúc chương trình.");
        }
    }

    // --- LOGIC ĐĂNG NHẬP ---
    public static boolean login() {
        System.out.print("Username (admin): ");
        String user = scanner.nextLine();
        System.out.print("Password (123): ");
        String pass = scanner.nextLine();

        // Hardcode tài khoản admin/123 để test nhanh
        if (user.equals("admin") && pass.equals("123")) {
            System.out.println(">> Đăng nhập thành công!\n");
            return true;
        }
        return false;
    }

    // --- MENU CHÍNH ---
    public static void showMenu() {
        while (true) {
            System.out.println("\n--- MENU QUẢN LÝ ---");
            System.out.println("1. Xem danh sách sách");
            System.out.println("2. Thêm sách mới");
            System.out.println("3. Mượn sách");
            System.out.println("4. Trả sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            
            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1: displayBooks(); break;
                case 2: addBook(); break;
                case 3: borrowBook(); break;
                case 4: returnBook(); break;
                case 5: 
                    System.out.println("Đã thoát chương trình.");
                    return;
                default: System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // --- CÁC CHỨC NĂNG ---
    
    public static void displayBooks() {
        System.out.println("\nDANH SÁCH SÁCH HIỆN CÓ:");
        if (library.isEmpty()) {
            System.out.println("Thư viện trống.");
        } else {
            for (Book b : library) {
                System.out.println(b);
            }
        }
    }

    public static void addBook() {
        System.out.print("Nhập tên sách: ");
        String title = scanner.nextLine();
        System.out.print("Nhập tên tác giả: ");
        String author = scanner.nextLine();

        Book newBook = new Book(bookIdCounter++, title, author);
        library.add(newBook);
        System.out.println(">> Đã thêm sách thành công!");
    }

    public static void borrowBook() {
        System.out.print("Nhập ID sách muốn mượn: ");
        int id = Integer.parseInt(scanner.nextLine());
        Book book = findBookById(id);

        if (book != null) {
            if (book.isBorrowed()) {
                System.out.println(">> Sách này đã có người mượn rồi!");
            } else {
                book.setBorrowed(true);
                System.out.println(">> Mượn sách thành công: " + book.getTitle());
            }
        } else {
            System.out.println(">> Không tìm thấy ID sách.");
        }
    }

    public static void returnBook() {
        System.out.print("Nhập ID sách muốn trả: ");
        int id = Integer.parseInt(scanner.nextLine());
        Book book = findBookById(id);

        if (book != null) {
            if (!book.isBorrowed()) {
                System.out.println(">> Sách này đang ở trong kho, không cần trả!");
            } else {
                book.setBorrowed(false);
                System.out.println(">> Trả sách thành công: " + book.getTitle());
            }
        } else {
            System.out.println(">> Không tìm thấy ID sách.");
        }
    }

    // Hàm phụ trợ để tìm sách theo ID
    public static Book findBookById(int id) {
        for (Book b : library) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }
}