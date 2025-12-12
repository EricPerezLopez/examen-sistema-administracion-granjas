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
    System.out.println("-OPCIO 1: Registrar Nova Inspecció.\r\n" + //
            "-OPCIÓ 2: Visualitzar Estat General de Granges (per comarca).\r\n" + //
            "-OPCIÓ 3: Gestionar Moviments de Bestiar.\r\n" + //
            "-OPCIO 4: Llistat d'Incidències (Granges amb Positius).\r\n" + //
            "-OPCIÓ 0: Sortir de l'Aplicació.");
    int std = ns.nextInt();
    switch (std) {
        case 1:
          System.out.println("introduce tu comarca: 1:osona 2: segria 3: Baix Ebre 4: Garrotxa 5 Pla d'urgell");
            int x =ns.nextInt();
            System.out.println("introduce el dia de la semana (NUMERICO)");
            int y =ns.nextInt();
            System.out.println("introduce el numero de inspecciones realizadas");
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
          
        
          System.out.println("-OPCIÓ 1: Sol·licitar Permís de Moviment.\r\n" + //
                        "-OPCIÓ 2:Afegir Granja a Quarantena.\r\n" + //
                        "-OPCIÓ 3:Tornar al Menú Principal.");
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
                System.out.println("Inserta la ID de granja");
              
             frm.add(ns.nextDouble());
             System.out.println("introduce tu comarca: 1:osona 2: segria 3: Baix Ebre 4: Garrotxa 5 Pla d'urgell\"");
             int com = ns.nextInt();
             for (int i = 0; i < asf.length; i++ ){
             if (com == i ) {
              asf[i]= true;
             }
            
              }
             break;
              case 3:
                System.out.println("tornant al menu principal");
                ap = false;
                break;
                
              default:
                System.out.println("introduce un valor valido");
                break;
            }
            }break;
        case 4:
        for (int i = 0; i < asf.length; i++ ){
             System.err.println(asf[i]);
             }
            break;
        case 0:
            rn=true;
            break;
     default:
                System.out.println("introduce un valor valido");
                break;
   }
    }
  }}



