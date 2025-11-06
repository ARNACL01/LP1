import java.util.*;

public class LRU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int framesCount = sc.nextInt();

        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();

        int[] pages = new int[n];
        System.out.println("Enter the reference string:");
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }

        List<Integer> frames = new ArrayList<>();
        int pageFaults = 0, pageHits = 0;

        System.out.println("\n--- LRU Page Replacement ---");
        for (int i = 0; i < n; i++) {
            int currentPage = pages[i];

            if (frames.contains(currentPage)) {
                pageHits++;
                // Move the used page to the end (most recently used)
                frames.remove(Integer.valueOf(currentPage));
                frames.add(currentPage);
                System.out.println("Page " + currentPage + " → HIT   | Frames: " + frames);
            } else {
                pageFaults++;
                if (frames.size() == framesCount) {
                    // Remove least recently used (first page)
                    int removed = frames.remove(0);
                    System.out.println("Page " + removed + " removed.");
                }
                frames.add(currentPage);
                System.out.println("Page " + currentPage + " → FAULT | Frames: " + frames);
            }
        }

        System.out.println("\nTotal Page Hits   = " + pageHits);
        System.out.println("Total Page Faults = " + pageFaults);
        sc.close();
    }
}
