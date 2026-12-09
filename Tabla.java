import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Tabla{
    public static void main (String[] args) throws FileNotFoundException{
        Equipo prueba = new Equipo("America");
        System.out.println(prueba.nombre + " "+prueba.puntos);
        File archivo = new File ("resultados.txt");
        Scanner lector = new Scanner (archivo);
        
        while (lector.hasNextLine()){
            String linea = lector.nextLine();
            String[] partes = linea.split(",");
            String local = partes [0];
            String golesLocal = partes [1];
            String visitante = partes [2];
            String golesVisitante = partes [3]; 
            System.out.println(local +" "+ golesLocal +" - "+ golesVisitante + " " + visitante );
            int numLocal = Integer.parseInt(golesLocal);
            int numVisita = Integer.parseInt(golesVisitante);

            if (numLocal > numVisita){
                System.out.println("El equipo "+ local + " ha ganado el partido");
            } else if (numVisita > numLocal) {
                System.out.println("El equipo "+ visitante+ " ha ganado el partido");
            }else{
                System.out.println("Han empatado");
            }
        }
        lector.close();
    }
}