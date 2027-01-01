import java.io.*;

class InputLine {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s;

        // code here
        s = br.readLine();

        System.out.println(s);
        br.close();
    }
}