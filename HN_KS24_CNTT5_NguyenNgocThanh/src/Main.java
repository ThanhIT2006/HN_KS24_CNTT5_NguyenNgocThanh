import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] studentId = new String[100];
        int size = 0;
        do {
            System.out.println("""
                    1. Hiển thị: In ra danh sách MSSV hiện có
                    2. Thêm mới: Yêu cầu nhập MSSV mới
                    3. Cập nhật: Nhập vị trí (index) cần sửa,
                    4. Xóa: Nhập một MSSV cụ thể. Nếu tìm thấy, thực hiện xóa và dồn mảng để đảm bảo tính liên tục
                    5. Tìm kiếm (Regex): Nhập một chuỗi ký tự bất kỳ từ bàn phím
                    6. Thoát
                    """);
            System.out.println("Chọn chức năng: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                // 1. Hiển thị: In ra danh sách MSSV hiện có
                case 1:
                    if(size == 0){
                        System.out.println("Danh sách rỗng");
                    }else{
                        System.out.println("Danh sách MSSV hiện có: ");
                        for (int i = 0; i < size; i++) {
                            System.out.println((i+1)+". "+studentId[i]);
                        }
                    }
                    break;
                // 2. Thêm mới (Có Regex): * Yêu cầu nhập MSSV mới
                case 2:
                    System.out.println("Nhập MSSV mới: ");
                    String newId = sc.nextLine();
                    if (!newId.matches("^B\\d{7}$")){
                        System.out.println("MSSV không hợp lệ");
                        break;
                    }
                    boolean exist = false;
                    for (int i = 0; i < size; i++) {
                        if(studentId[i].equals(newId)){
                            exist =true;
                            break;
                        }
                    }
                    if (exist){
                        System.out.println("MSSV đã tồn tại");
                    }else{
                        studentId[size] =newId;
                        size++;
                        System.out.println("Thêm thành công");
                    }
                    break;
                // 3. Cập nhật: Nhập vị trí (index) cần sửa
                case 3:
                    System.out.println("Nhập vị trí cần sửa: ");
                    int index = Integer.parseInt(sc.nextLine());
                    if(index<0 || index>=size){
                        System.out.println("Vị trí không hợp lệ");
                        break;
                    }
                    System.out.println("Nhập MSSV mới: ");
                    String updateId = sc.nextLine();
                    if (!updateId.matches("^B\\d{7}$")){
                        System.out.println("MSSV không hợp lệ");
                        break;
                    }
                    studentId[index] = updateId;
                    System.out.println("Cập nhật thành công");
                    break;
                // 4. Xóa: Nhập một MSSV cụ thể. Nếu tìm thấy, thực hiện xóa và dồn mảng để đảm bảo tính liên tục
                case 4:
                    System.out.println("Nhập MSSV cần xóa:");
                    String deleteId = sc.nextLine();
                    int deleteIndex = -1;
                    for (int i = 0; i < size; i++) {
                        if (studentId[i].equals(deleteId)){
                            deleteIndex = i;
                            break;
                        }
                    }
                    if(deleteIndex == -1){
                        System.out.println("Không tìm thấy MSSV");
                        break;
                    }
                    for (int i = deleteIndex; i <size - 1 ; i++) {
                        studentId[i] = studentId[i +1];
                    }
                    studentId[size -1]= null;
                    size --;
                    System.out.println("Xóa thành công");
                    break;
                // 5. Tìm kiếm (Regex): Nhập một chuỗi ký tự bất kỳ từ bàn phím
                case 5:
                    System.out.println("Nhập chuỗi cần tìm: ");
                    String search = sc.nextLine();

                    break;
                // 6. Thoát
                case 6:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while (true);
    }
}