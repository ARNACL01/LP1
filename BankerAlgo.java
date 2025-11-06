import java.util.*;

public class BankerAlgo {
    private int[][] need, allocate, max;
    private int[] avail;
    private int np, nr;
    
    private void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of processes and resources : ");
        np = sc.nextInt();
        nr = sc.nextInt();

        need = new int[np][nr];
        max = new int[np][nr];
        allocate = new int[np][nr];
        avail = new int[nr];

        System.out.println("Enter Allocation matrix : ");
        for (int i=0; i<np; i++) {
            for (int j=0; j<nr; j++) {
                allocate[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Max need matrix :  ");
        for (int i=0; i<np; i++) {
            for (int j=0; j<nr; j++) {
                max[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter availability matrix: ");
        for (int i=0; i<nr; i++) {
            avail[i] = sc.nextInt();
        }
        sc.close();
    }

    private void calc_need() {
        for (int i=0; i<np; i++) {
            for (int j=0; j<nr; j++) {
                need[i][j] = max[i][j] - allocate[i][j];
            }
        }
    }

    private boolean check(int i) {
        for (int j=0; j<nr; j++) {
            if (avail[j] < need[i][j]) return false;
        }
        return true;
    }
    
    public void isSafe() {
        input();
        calc_need();

        boolean[] done = new boolean[np];
        int j=0;
        while (j < np) {
            boolean allocated = false;
            for (int i=0; i<np; i++) {
                if (!done[i] && check(i)) {
                    for (int k=0; k<nr; k++) {
                        avail[k] += allocate[i][k];
                    }
                }
                System.out.println("Allocated Process : "+ i);
                done[i] = true;
                allocated = true;
                j++;
            }
            if (!allocated) break;
        }
        if (j==np) System.out.println("System is in safe state");
        else System.out.println("System is not in safe state");
    }

    public static void main(String[] args) {
        new BankerAlgorithm().isSafe();

    }
}
