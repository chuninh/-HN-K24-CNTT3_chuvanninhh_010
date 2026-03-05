import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class cau1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Double> scores = new ArrayList<>();

        System.out.print("Nhập số lượng sinh viên: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Số lượng không hợp lệ!");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên " + (i + 1) + ": ");
            scores.add(sc.nextDouble());
        }

        double max = scores.get(0);
        for (int i = 1; i < scores.size(); i++) {
            if (scores.get(i) > max) {
                max = scores.get(i);
            }
        }

        System.out.println("Điểm cao nhất: " + max);

        for (int i = 0; i < scores.size() - 1; i++) {
            for (int j = 0; j < scores.size() - 1 - i; j++) {
                if (scores.get(j) > scores.get(j + 1)) {
                    double temp = scores.get(j);
                    scores.set(j, scores.get(j + 1));
                    scores.set(j + 1, temp);
                }
            }
        }

        System.out.println("Danh sách tăng dần: " + scores);

        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        double avg = sum / scores.size();
        System.out.println("Điểm trung bình: " + avg);

        int pass = 0, fail = 0;
        for (double s : scores) {
            if (s >= 5) pass++;
            else fail++;
        }

        System.out.println("Số sinh viên đậu: " + pass);
        System.out.println("Số sinh viên rớt: " + fail);
    }
}