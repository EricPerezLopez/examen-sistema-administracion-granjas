import java.util.Scanner;
import java.util.ArrayList;
public class idk {
  public static void main(String[] args) {
    Scanner ns = new Scanner(System.in);
    boolean rn = false;
    int[][] asd = new int[5][7];
   while (rn==false) {
    int std = ns.nextInt();
    switch (std) {
        case 1:
            int x =ns.nextInt();

            int y =ns.nextInt();
            
            int z = ns.nextInt();

            asd[x][y] = asd[x][y]+z;
            System.out.println(asd[x][y]);
            break;
            
        case 2:
          int total=0;
            for (int i = 0; i < asd.length; i++ ){
            if (i > 0) {
              if (i == 1){
                System.out.println("nepe");
              }
              if (total < 20){
                System.out.println("RISC:reforcar Inspeccions");
              }
              if (total >= 20){
                System.out.println("COBERTURA SUFICIENT");
              }
            }
            for (int j = 0; j < asd[i].length; j++ ){
            total = total + asd[i][j];            
              } }
            
        case 3:
            
            
        case 4:
            
            
        case 0:
            rn=true;
            break;
    
   }
    }
  }}



