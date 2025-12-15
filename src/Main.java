import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int scelta;

        do {
            System.out.println("===== CALCOLATRICE =====");
            System.out.println("1. Somma");
            System.out.println("2. Sottrazione");
            System.out.println("3. Moltiplicazione");
            System.out.println("4. Divisione");
            System.out.println("0. Esci");
            System.out.print("Scegli un'opzione: ");
            scelta = input.nextInt();

            double a, b, risultato;

            switch (scelta){
                case 1:
                    System.out.print("inserisci il primo numero: ");
                    a = input.nextDouble();
                    System.out.print("inserisci il secondo numero: ");
                    b = input.nextDouble();
                    risultato = a + b;
                    System.out.println("risultato " + risultato);
                    break;
                case 2:
                    System.out.print("inserisci il primo numero: ");
                    a = input.nextDouble();
                    System.out.print("inserisci il secondo numero: ");
                    b = input.nextDouble();
                    risultato = a - b;
                    System.out.println("risultato " + risultato);
                    break;
                case 3:
                    System.out.print("inserisci il primo numero: ");
                    a = input.nextDouble();
                    System.out.print("inserisci il secondo numero: ");
                    b = input.nextDouble();
                    risultato = a * b;
                    System.out.println("risultato " + risultato);
                    break;
                case 4:
                    System.out.print("inserisci il primo numero: ");
                    a = input.nextDouble();
                    System.out.print("inserisci il secondo numero: ");
                    b = input.nextDouble();

                    if (b != 0){
                        risultato = a / b;
                        System.out.println("risultato " + risultato);
                    }else{
                        System.out.println("risultato impossibile(impossibile dividere per 0!)");
                    }
                    break;
                case 5:
                    System.out.print("inserisci il primo numero: ");
                    a = input.nextDouble();
                    System.out.print("inserisci il numero che eleva: ");
                    b = input.nextDouble();
                    int risultatopow =(int) Math.pow(a, b);
                    System.out.println("risultato " + risultatopow);
                    break;
                case 6:
                    System.out.println("1. radice quadrata");
                    System.out.println("2. radice cubica");
                    int sottoScelta = input.nextInt();

                    switch (sottoScelta) {
                        case 1:
                            System.out.print("inserisci il numero da mettere sotto radice quadrata: ");
                            a = input.nextDouble();
                            double radiceqdrt = Math.sqrt(a);
                            System.out.println("La radice quadrata di " + a + " è " + radiceqdrt);
                            break;
                        case 2:
                            System.out.print("inserisci il numero da mettere sotto radice cubica: ");
                            a = input.nextDouble();
                            double radicecubc = Math.cbrt(a);
                            System.out.println("La radice quadrata di " + a + " è " + radicecubc);
                            break;
                        default:
                            System.out.println("Scelta non valida");
                    }
                    break;
                default:
                    System.out.println("scelta non valida!!");
            }
        }while(scelta != 0);
        input.close();
    }
}