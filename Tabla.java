import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Tabla{
    public static void main (String[] args) throws FileNotFoundException{
        File archivo = new File ("resultados.txt");
        Scanner lector = new Scanner (archivo);
        
        while (lector.hasNextLine()){
            String linea = lector.nextLine();
            System.out.println(linea);
        }
        lector.close();
    }
}