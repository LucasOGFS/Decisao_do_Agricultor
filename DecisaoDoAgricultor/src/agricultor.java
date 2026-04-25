import java.util.Scanner;

public class agricultor {

    public static void main(String[] args){
        agricultor a = new agricultor();
        a.agroDecisor();
    }

    public void agroDecisor(){
        try(Scanner input = new Scanner(System.in)){
            int n = Integer.parseInt(input.nextLine());
            for(int i = 0; i < n; i++){
                String[] info = input.nextLine().split(" ");
                fazerDecisao(info);
            }
        }catch(Exception e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void fazerDecisao(String[] info){
        double t = Double.parseDouble(info[0]);
        double u = Double.parseDouble(info[1]);
        int p = Integer.parseInt(info[2]);
        if(p == 1){
            System.out.println("NAO REGAR");
        }else if((t > 30.0) && (u < 50.0)){
            System.out.println("REGAR");
        }else{
            System.out.println("NAO REGAR");
        }
    }
}
