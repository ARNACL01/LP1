import java.util.*;

public class FCFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of processes : ");
        int n = sc.nextInt();
        int[] process = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] complete = new int[n];
        int[] turntt = new int[n];
        int[] wait = new int[n];
        float total_tt = 0, total_wait = 0;
        
        for (int i=0; i<n; i++) {
            process[i] = i+1;
            System.out.println("Enter arrival time of process " + process[i]);
            arrival[i] = sc.nextInt();
            System.out.println("Enter burst time of process " + process[i]);
            burst[i] = sc.nextInt();
        }

        for (int i=0; i<n-1; i++) {
            for (int j=i+1; j<n; j++) {
                if (arrival[i] > arrival[j]) {

                    int temp = arrival[i];
                    arrival[i] = arrival[j];
                    arrival[j] = temp;

                    temp = burst[i];
                    burst[i] = burst[j];
                    burst[j] = temp;

                    temp = process[i];
                    process[i] = process[j];
                    process[j] = temp;
                }
            }
        }

        complete[0] = arrival[0] + burst[0];
        for (int i=1; i<n; i++) {
            if (arrival[i] > complete[i-1])     complete[i] = arrival[i] + burst[i];
            else  complete[i]  = complete[i-1] + burst[i];
        }

        for (int i=0; i<n; i++) {
            turntt[i] = complete[i] - arrival[i];
            wait[i] = turntt[i] - burst[i];
            total_tt += turntt[i];
            total_wait += wait[i]; 
        }

        System.out.println("Avg turnaround time : " + total_tt/n);
        System.out.println("Avg wait time : " + total_wait/n);
        sc.close();
    }
}
