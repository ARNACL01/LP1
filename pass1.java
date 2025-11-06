import java.io.*;
import java.util.*;

public class pass1 {
    public static void main(String[] args) throws Exception {

        String[] IS = {"ADD", "SUB", "MUL", "MOV"};
        String[] REG = {"AREG", "BREG", "CREG","DREG"};
        String[] AD = {"START", "END"};
        String[] DL = {"DC", "DS"};

        BufferedReader br = new BufferedReader(new FileReader("initial.txt")); 
        PrintWriter IM = new PrintWriter("im.txt");
        PrintWriter ST = new PrintWriter("st.txt");
        PrintWriter LT = new PrintWriter("lt.txt");

        List<String> symbols = new ArrayList<>();
        List<Integer> symAddr = new ArrayList<>();
        List<String> literals = new ArrayList<>();
        List<Integer> litAddr = new ArrayList<>();

        int lc = 0;
        String line;

        while ((line = br.readLine()) != null) {
            StringTokenizer t = new StringTokenizer(line, " ,");
            String token = t.nextToken();

            // START
            if (token.equals("START")) {
                lc = Integer.parseInt(t.nextToken());
                IM.println("AD 1 " + lc);
            }

            // END
            else if (token.equals("END")) {
                // assign literal addresses after END
                int litStart = lc;
                for (int i = 0; i < literals.size(); i++) {
                    litAddr.add(litStart++);
                }
                IM.println("AD 2");
                break; // stop reading further
            }

            // Label definition (e.g. A DC 05)
            else if (!Arrays.asList(IS).contains(token) && !Arrays.asList(AD).contains(token)
                    && !Arrays.asList(DL).contains(token) && !Arrays.asList(REG).contains(token)
                    && !token.startsWith("=")) {
                // this is a label
                if (!symbols.contains(token)) {
                    symbols.add(token);
                    symAddr.add(lc);
                } else {
                    symAddr.set(symbols.indexOf(token), lc);
                }
                // process next token (DL)
                String next = t.nextToken();
                int index = Arrays.asList(DL).indexOf(next) + 1;
                IM.println(token + " DL " + index);
                lc += (index == 2) ? Integer.parseInt(t.nextToken()) : 1;
            }

            // Imperative statements
            else if (Arrays.asList(IS).contains(token)) {
                IM.print("IS " + (Arrays.asList(IS).indexOf(token) + 1) + " ");
                lc++;

                while (t.hasMoreTokens()) {
                    String op = t.nextToken();

                    if (Arrays.asList(REG).contains(op)) {
                        IM.print(Arrays.asList(REG).indexOf(op) + 1 + " ");
                    } 
                    else if (op.startsWith("=")) {
                        if (!literals.contains(op))
                            literals.add(op);
                        IM.print("L" + literals.indexOf(op) + " ");
                    } 
                    else {
                        if (!symbols.contains(op)) {
                            symbols.add(op);
                            symAddr.add(-1); // placeholder until defined
                        }
                        IM.print("S" + symbols.indexOf(op) + " ");
                    }
                }
                IM.println();
            }
        }

        // --- Write symbol table ---
        for (int i = 0; i < symbols.size(); i++)
            ST.println(i + "\t" + symbols.get(i) + "\t" + symAddr.get(i));

        // --- Write literal table ---
        for (int i = 0; i < literals.size(); i++)
            LT.println(i + "\t" + literals.get(i) + "\t" + litAddr.get(i));

        br.close();
        IM.close();
        ST.close();
        LT.close();

        System.out.println("Pass1 executed successfully!");
    }
}