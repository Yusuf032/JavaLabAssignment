import java.io.*;

class ProductReader {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("products.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
        while ((line = br.readLine()) != null)
            System.out.println(line.toUpperCase());
        br.close();
        fr.close();
    }
}
