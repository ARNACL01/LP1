import java.util.*;

public class FIFO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of frames : ");
        int frameCount = sc.nextInt();
        System.out.println("Enter no. of pages : ");
        int pageCount = sc.nextInt();

        int[] pages = new int[pageCount];

        System.out.println("Enter reference string : ");
        for (int i=0; i<pageCount; i++) {
            pages[i] = sc.nextInt();
        }

        Queue<Integer> frames = new LinkedList<>();
        int pageFaults = 0, pageHits = 0;

        System.out.println("Page Replacement FIFO : ");
        for (int i=0; i<pageCount; i++) {
            int currentPage = pages[i];
            if (frames.contains(currentPage)) {
                pageHits++;
                System.out.println("Page " + currentPage + " -> Hit | Frames: "+ frames);
            }
            else {
                pageFaults++;

                if (frames.size()== frameCount) {
                    int removed = frames.poll();
                    System.out.println("Page " + removed + " removed.");
                }
                frames.add(currentPage);
                System.out.println("Page "+ currentPage + " -> Fault | Frames: " + frames);
            }
        }

        System.out.println("Total page hits : "+ pageHits);
        System.out.println("Total page faults : "+ pageFaults);
        sc.close();
    }
}
