import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o numero de telefone");
        String entry = scanner.next();

        scanner.close();

        PhoneBase landline = new LandLine(entry);
        PhoneBase cellphone = new CellPhone(entry);

        if(landline.isValid()){
            System.out.println("Tipo: " + landline.getType());
            System.out.println("Telefone: " + landline.format());
        } else if (cellphone.isValid()) {
            System.out.println("Tipo: " + cellphone.getType());
            System.out.println("Telefone: " + cellphone.format());
        } else {
            System.out.println("Tipo: " + TypesTel.INVALIDO);
        }

    }

}
