package algorithm.challenge.faang_practice.heap;

import java.util.*;

public class RewardTopKStudents2512 {
    public static void main(String[] args) {
        topStudents(new String[]{"smart", "brilliant", "studious"},
                new String[]{"not"},
                new String[]{"this student is not studious", "the student is smart"},
                new int[]{1, 2},
                2)
                .stream()
                .forEach(System.out::println);
    }

    public static List<Integer> topStudents(String[] positive_feedback, String[] negative_feedback, String[] report, int[] student_id, int k) {
        Set<String> positive = new HashSet<>(Arrays.asList(positive_feedback));
        Set<String> negative = new HashSet<>(Arrays.asList(negative_feedback));
        int[] report_hash = new int[report.length];
        for (int i = 0; i < report.length; i++) {
            int curr = 0;
            for (String word : report[i].split(" ")) {
                if (positive.contains(word)) {
                    curr += 3;
                } else if (negative.contains(word)) {
                    curr -= 1;
                }
            }
            report_hash[i] = curr;
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(b[0], a[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        for (int i = 0; i < report_hash.length; i++) {
            queue.offer(new int[]{report_hash[i], student_id[i]});
        }

        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            int[] curr = queue.poll();
            answer.add(curr[1]);
        }

        return answer;
    }
}
