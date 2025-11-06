import java.util.*;

public class Optimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of frames : ");
        int frames = sc.nextInt();
        System.out.println("enter no. of pages");
        int n = sc.nextInt();

        int pages[] = new int[n];
        System.out.println("Enter reference string : ");
        for (int i=0; i<n; i++) {
            pages[i] = sc.nextInt();
        }

        List<Integer> memory = new ArrayList<>();
        int pageFaults = 0;

        for (int i=0; i<n; i++) {
            int currentPage = pages[i];
            if (memory.contains(currentPage)) {
                System.out.println("Step " + (i+1) + " : " + memory);
                continue;
            }
            if (memory.size() < frames)  memory.add(currentPage);
            else {
                int farIndex = -1;
                int pageToReplace = -1;

                for (int page : memory) {
                    int nextUse = Integer.MAX_VALUE;
                    for (int j = i+1; j<n; j++) {
                        if (pages[j] == page) {
                            nextUse = j;
                            break;
                        }
                    }
                    if (nextUse == Integer.MAX_VALUE) {
                        pageToReplace = page;
                        break;
                    }
                    if (nextUse > farIndex) {
                        farIndex = nextUse;
                        pageToReplace = page;
                    }
                }
                memory.remove(Integer.valueOf(pageToReplace));
                memory.add(currentPage);
            }
            pageFaults++;
            System.out.println("Step " + (i+1) + " : " + memory);
        }
        System.out.println("Total page faults : " + pageFaults);
        sc.close();
    }
}
