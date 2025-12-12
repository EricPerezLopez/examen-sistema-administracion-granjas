import java.util.Scanner;
import java.util.ArrayList;
public class idk {
  public static void main(String[] args) {
    Scanner ns = new Scanner(System.in);
    boolean rn = false;
    int[][] asd = new int[5][7];
    ArrayList<Double> frm= new ArrayList<Double>();
    boolean[] asf= new boolean[5];
   while (rn==false) {
    int std = ns.nextInt();
    switch (std) {
        case 1:
            int x =ns.nextInt();

            int y =ns.nextInt();
            
            int z = ns.nextInt();

            asd[x][y] = asd[x-1][y-1]+z;
            System.out.println(asd[x][y]);
            break;
            
        case 2:
          int total=0;
            for (int i = 0; i < asd.length; i++ ){
            
              if (i == 0){
                System.out.println("Osona");
              }
              if (i == 1){
                System.out.println("Segria");
              }
             
              if (i == 2){
                System.out.println("BaixEbre");
              }
             
              if (i == 3){
                System.out.println("Garrotxa");
              }
             
              if (i == 4){
                System.out.println("Pla d'urgell");
              }
             
             
            
            for (int j = 0; j < asd[i].length; j++ ){
            total = total + asd[i][j];   
            if (j == 6) {
              
            
             if (total < 20){
                System.out.println("RISC:reforcar Inspeccions");
              }
              if (total >= 20){
                System.out.println("COBERTURA SUFICIENT");
              }         }
              } }
         break;   
         
        case 3:
          
          boolean ap = true;
          
        while (ap == true) {
          
        
          System.out.println("elige");
          int das = ns.nextInt();
            switch (das) {
              case 1:

              int frms= ns.nextInt();
              for (int i = 0; i < frm.size(); i++) {
      if (frm.get(i)== frms) {
        System.out.println("MOVIMENT DENEGAT: Granja en quarantena");
      }
      else{
        System.out.println("MOVIMENT APROVAT: Procedir amb el trasllat.");
      }
    }
    break;
              case 2:
                System.out.println("añade");
              
             frm.add(ns.nextDouble());
             System.out.println("de que comarca es?");
             int com = ns.nextInt();
             
             break;
              case 3:
                System.out.println("tornant al menu principal");
                ap = false;
              default:
                break;
            }
            }
        case 4:
        
            
        case 0:
            rn=true;
            break;
    
   }
    }
  }}



