import java.util.*;
import java.io.*;

public class macro {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        PrintWriter mnt = new PrintWriter("mnt.txt");
        PrintWriter mdt = new PrintWriter("mdt.txt");
        PrintWriter ala = new PrintWriter("ala.txt");

        String line;
        int mdtIndex = 1;
        boolean inMacro = false;

        while ((line = br.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(line, " ,");
            String first = st.nextToken();
            
            if (first.equalsIgnoreCase("MACRO")) {
                line = br.readLine();
                StringTokenizer t = new StringTokenizer(line, " ,");
                String macroName = t.nextToken();
                mnt.println(macroName + "\t" + mdtIndex);
                ala.println(macroName);

                while (t.hasMoreTokens()) {
                    String arg = t.nextToken();
                    ala.println(arg);
                }

                mdt.println(macroName);
                inMacro = true;
                continue;
            }

            if (inMacro) {
                if (first.equalsIgnoreCase("MEND")) {
                    mdt.println("MEND");
                    inMacro = false;
                    continue;
                }
                StringTokenizer t = new StringTokenizer(line, " ,");
                while (t.hasMoreTokens()) {
                    String tok = t.nextToken();
                    if (tok.charAt(0) == '&') mdt.print("ALA" + tok.substring(1) + " ");
                    else  mdt.print(tok + " ");  
                }
                mdt.println();
            }
        }

        br.close();
        mnt.close();
        mdt.close();
        ala.close();

        System.out.println("Pass1 executed");
    }
    
}
