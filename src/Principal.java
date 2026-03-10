import com.aluracursos.conversormonedas.menus.Menu;
import com.aluracursos.conversormonedas.modelos.ConversorMoneda;
import com.aluracursos.conversormonedas.modelos.Moneda;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        System.out.println("Bienvenido al sistema para cambio de monedas");
        String baseCurrency;
        String targetCurrency;
        double amount;
        ConversorMoneda conversor = new ConversorMoneda();
        boolean salir = false;

        do{
            Menu.mostrarMenuInicial();
            Scanner scanner = new Scanner(System.in);

            if(scanner.hasNextInt()){
                int option = scanner.nextInt();
                switch (option){
                    case 1: {
                        boolean salirMenuConversor = false;

                        do{
                            System.out.println("*** Del menu a continuacion escribe la moneda que quieres cambiar ***");
                            Menu.mostrarMenuMonedas();
                            if (scanner.hasNextInt()){
                                int baseOption = scanner.nextInt();
                                if(baseOption <= 0 || baseOption > 10){
                                    System.out.println("Porfavor, ingresa un numero valido");
                                    break;
                                } else {
                                    baseCurrency = Moneda.transformCurrency(baseOption);
                                }
                            }else{
                                System.out.println("Porfavor, ingresa una opcion valida");
                                break;
                            }

                            System.out.println("*** Del menu a continuacion escribe la moneda por la que quieres cambiar: " + baseCurrency + " ***");
                            Menu.mostrarMenuMonedas();
                            if (scanner.hasNextInt()){
                                int targetOption = scanner.nextInt();
                                if(targetOption <= 0 || targetOption > 10){
                                    System.out.println("Porfavor, ingresa un numero valido");
                                    break;
                                } else {
                                    targetCurrency = Moneda.transformCurrency(targetOption);
                                }
                            }else{
                                System.out.println("Porfavor, ingresa una opcion valida");
                                break;
                            }
                            System.out.println("Digita la cantidad que quieres convertir:");
                            if (scanner.hasNextInt()){
                                amount = scanner.nextInt();
                                conversor.convertirMoneda(baseCurrency, targetCurrency, amount);
                                salirMenuConversor = true;
                            }else{
                                System.out.println("Porfavor, ingresa una cantidad valida");
                            }

                        }while(!salirMenuConversor);
                    break;
                    }
                    case 2: {
                        if (!conversor.getListaDeConversiones().isEmpty()) {
                            System.out.println("""
                                    ******************************************************
                                    **** HISTORIAL DE CONVERSIONES ****
                                    """);
                            for(Moneda moneda: conversor.getListaDeConversiones()){
                                System.out.println(moneda.toString());
                            }
                            System.out.println("""
                                    ******************************************************
                                    """);
                        } else {
                            System.out.println("No has realizado ninguna conversion hasta ahora");
                        }
                    break;
                    }
                    case 3: {
                        System.out.println("Gracias por usar nuestros servicios.");
                        salir = true;
                        break;
                    }
                    default:{
                        System.out.println("Porfavor, ingresa una opcion valida");
                    }
                }
            }else{
                System.out.println("Porfavor, ingresa una opcion valida");
            }
        }while(!salir);
    }
}
