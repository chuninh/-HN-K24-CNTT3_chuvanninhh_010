import java.util.*;

public class cau2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập đoạn văn:");
        String string = sc.nextLine();

        if (string.trim().isEmpty()) {
            System.out.println("Lỗi:chuỗi ko hợp lệ ");
            return;
        }

        string = string.toLowerCase();
        string = string.replace(".", "");
        string = string.replace(",", "");

        String[] words = string.split(" ");
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        String maxWord = "";

        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        System.out.println("Từ xuất hiện nhiều nhất: " + maxWord);

        List<String> wordList = new ArrayList<>(map.keySet());

        for (int i = 0; i < wordList.size() - 1; i++) {
            for (int j = 0; j < wordList.size() - 1 - i; j++) {
                if (wordList.get(j).compareTo(wordList.get(j + 1)) > 0) {
                    String temp = wordList.get(j);
                    wordList.set(j, wordList.get(j + 1));
                    wordList.set(j + 1, temp);
                }
            }
        }

        for (String w : wordList) {
            System.out.println(w + " xuất hiện : " + map.get(w));
        }
    }
}