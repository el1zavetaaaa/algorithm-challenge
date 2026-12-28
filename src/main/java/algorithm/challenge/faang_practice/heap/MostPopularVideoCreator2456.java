package algorithm.challenge.faang_practice.heap;

import java.util.*;

public class MostPopularVideoCreator2456 {
    public static void main(String[] args) {
        mostPopularCreator(new String[]{"alice", "bob", "alice", "chris"}, new String[]{"one", "two", "three", "four"}, new int[]{5, 10, 5, 4})
                .stream()
                .map(row -> String.join(", ", row))
                .forEach(System.out::println);
    }

    public static List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        final List<List<String>> results = new ArrayList<>();
        final Map<String, Creator> totalViews = new HashMap<>();
        final PriorityQueue<Creator> heap = new PriorityQueue<>((c1, c2) -> Long.compare(c2.totalViews, c1.totalViews));

        for (int i = 0; i < creators.length; i++) {
            totalViews.putIfAbsent(creators[i], new Creator(creators[i], ids[i], views[i]));

            Creator curr = totalViews.get(creators[i]);
            curr.addToTotalViews(views[i]);

            if (views[i] > curr.maxViews || (views[i] == curr.maxViews && ids[i].compareTo(curr.maxViewsVideoId) < 0)) {
                curr.setMaxViews(views[i]).setMaxViewsVideoId(ids[i]);
            }
        }

        for (Creator creator : totalViews.values())
            heap.offer(creator);

        long prev = heap.peek().totalViews;

        while (!heap.isEmpty() && prev == heap.peek().totalViews) {
            Creator creator = heap.poll();

            prev = creator.totalViews;
            results.add(List.of(creator.name, creator.maxViewsVideoId));
        }

        return results;
    }

    static class Creator {
        private final String name;
        private long totalViews;
        private int maxViews;
        private String maxViewsVideoId;

        public Creator(String name, String maxViewsVideoId, int maxViews) {
            this.name = name;
            this.totalViews = 0;
            this.maxViewsVideoId = maxViewsVideoId;
            this.maxViews = maxViews;
        }

        public void addToTotalViews(final int viewsCount) {
            this.totalViews += viewsCount;
        }

        public Creator setMaxViews(final int maxViews) {
            this.maxViews = maxViews;
            return this;
        }

        public Creator setMaxViewsVideoId(final String maxViewsVideoId) {
            this.maxViewsVideoId = maxViewsVideoId;
            return this;
        }

    }
}
