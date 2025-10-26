import java.util.Scanner;

public class LlumsNB {
    static boolean h1 = false;
    static boolean llumEncendida = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            mostrarMenuPrincipal();
            int opcio = sc.nextInt();
            sc.nextLine();

            if (opcio == 1) gestionarLlum(sc);
            else if (opcio == 2) gestionarTermostat(sc);
            else if (opcio == 3) gestionarPortes(sc);
            else if (opcio == 4) gestionarAltavoz(sc);
            else if (opcio == 5) {
                System.out.println("Sortint del programa. Fins aviat!");
                break;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }

        sc.close();
    }

    static void mostrarMenuPrincipal() {
        System.out.println("MENÚ");
        System.out.println("1. LLUM");
        System.out.println("2. TERMOSTAT");
        System.out.println("3. PORTES AUTOMÀTIQUES");
        System.out.println("4. ALTAVOZ");
        System.out.println("5. SORTIR");
        System.out.print("Tria una opció: ");
    }

    static void gestionarLlum(Scanner sc) {
        while (true) {
            System.out.println("\n--- MENÚ LLUM ---");
            System.out.println("1. Encendre llum");
            System.out.println("2. Apagar llum");
            System.out.println("3. Mode automàtic (detectar activitat)");
            System.out.println("4. Tornar al menú principal");
            System.out.print("Tria una acció: ");
            int accio = sc.nextInt();
            sc.nextLine();

            if (accio == 1) {
                llumEncendida = true;
                System.out.println("Llum encès manualment.");
            } else if (accio == 2) {
                llumEncendida = false;
                System.out.println("Llum apagat manualment.");
            } else if (accio == 3) {
                System.out.print("Hi ha activitat humana? (si/no): ");
                String resposta = sc.nextLine().toLowerCase();
                if (resposta.equals("si")) {
                    h1 = true;
                    llumEncendida = true;
                    System.out.println("Activitat detectada. Llum encès automàticament.");
                } else if (resposta.equals("no")) {
                    h1 = false;
                    llumEncendida = false;
                    System.out.println("Sense activitat. Llum apagat automàticament.");
                } else {
                    System.out.println("Entrada no vàlida.");
                }
            } else if (accio == 4) {
                break;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }
    }

    static void gestionarTermostat(Scanner sc) {
        double temperaturaTermostat = 22.0;

        while (true) {
            System.out.println("\n--- MENÚ TERMOSTAT ---");
            System.out.println("1. Introduir temperatura ambient");
            System.out.println("2. Modificar temperatura del termòstat manualment");
            System.out.println("3. Tornar al menú principal");
            System.out.print("Tria una acció: ");
            int accio = sc.nextInt();
            sc.nextLine();

            if (accio == 1) {
                System.out.print("Introdueix la temperatura ambient (°C): ");
                double temperaturaAmbient = sc.nextDouble();
                sc.nextLine();

                if (temperaturaAmbient > 25) {
                    System.out.println("Fa calor. Activant aire fresc.");
                } else if (temperaturaAmbient < 18) {
                    System.out.println("Fa fred. Activant calefacció.");
                } else {
                    System.out.println("Temperatura agradable. Termòstat apagat.");
                }
            } else if (accio == 2) {
                while (true) {
                    System.out.println("\nTemperatura actual del termòstat: " + temperaturaTermostat + "°C");
                    System.out.println("Prem 1 per pujar");
                    System.out.println("Prem 2 per baixar");
                    System.out.println("Prem 3 per tornar");
                    System.out.print("Acció: ");
                    int boto = sc.nextInt();
                    sc.nextLine();

                    if (boto == 1) {
                        temperaturaTermostat += 0.5;
                        System.out.println("Temperatura pujada a " + temperaturaTermostat + "°C");
                    } else if (boto == 2) {
                        temperaturaTermostat -= 0.5;
                        System.out.println("Temperatura baixada a " + temperaturaTermostat + "°C");
                    } else if (boto == 3) {
                        break;
                    } else {
                        System.out.println("Opció no vàlida.");
                    }
                }
            } else if (accio == 3) {
                break;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }
    }

    static void gestionarPortes(Scanner sc) {
        boolean portaOberta = false;

        while (true) {
            System.out.println("\n--- MENÚ PORTES ---");
            System.out.println("1. Obrir porta manualment");
            System.out.println("2. Tancar porta manualment");
            System.out.println("3. Mode automàtic (detecció biomètrica)");
            System.out.println("4. Tornar al menú principal");
            System.out.print("Tria una acció: ");
            int accio = sc.nextInt();
            sc.nextLine();

            if (accio == 1) {
                portaOberta = true;
                System.out.println("Porta oberta manualment.");
            } else if (accio == 2) {
                portaOberta = false;
                System.out.println("Porta tancada manualment.");
            } else if (accio == 3) {
                System.out.print("Biometria reconeguda? (si/no): ");
                String resposta = sc.nextLine().toLowerCase();
                if (resposta.equals("si")) {
                    portaOberta = true;
                    System.out.println("Identitat verificada. Porta oberta automàticament.");
                } else if (resposta.equals("no")) {
                    portaOberta = false;
                    System.out.println("Accés denegat. Porta tancada.");
                } else {
                    System.out.println("Entrada no vàlida.");
                }
            } else if (accio == 4) {
                break;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }
    }

    static void gestionarAltavoz(Scanner sc) {
        boolean altavozActiu = false;
        int volum = 5;

        while (true) {
            System.out.println("\n--- MENÚ ALTAVOZ ---");
            System.out.println("1. Activar/desactivar manualment");
            System.out.println("2. Mode automàtic (persona + hora programada)");
            System.out.println("3. Ajustar volum");
            System.out.println("4. Tornar al menú principal");
            System.out.print("Tria una acció: ");
            int accio = sc.nextInt();
            sc.nextLine();

            if (accio == 1) {
                System.out.print("Vols activar l'altavoz? (si/no): ");
                String resposta = sc.nextLine().toLowerCase();
                if (resposta.equals("si")) {
                    altavozActiu = true;
                    System.out.println("Altavoz activat.");
                } else if (resposta.equals("no")) {
                    altavozActiu = false;
                    System.out.println("Altavoz desactivat.");
                } else {
                    System.out.println("Entrada no vàlida.");
                }
            } else if (accio == 2) {
                System.out.print("Hi ha una persona a la sala? (si/no): ");
                String presencia = sc.nextLine().toLowerCase();
                System.out.print("És hora de l'avís programat? (si/no): ");
                String hora = sc.nextLine().toLowerCase();

                if (presencia.equals("si") && hora.equals("si")) {
                    altavozActiu = true;
                    System.out.println("Persona detectada i hora programada. Altavoz activat.");
                } else {
                    altavozActiu = false;
                    System.out.println("Condicions no complertes. Altavoz desactivat.");
                }
            } else if (accio == 3) {
                while (true) {
                    System.out.println("\nVolum actual: " + volum);
                    System.out.println("Prem 1 per pujar");
                    System.out.println("Prem 2 per baixar");
                    System.out.println("Prem 3 per tornar");
                    System.out.print("Acció: ");
                    int boto = sc.nextInt();
                    sc.nextLine();
                    if (boto == 1) {
                        if (volum < 10) {
                            volum++;
                            System.out.println("Volum pujat a " + volum);
                        } else {
                            System.out.println("Volum ja està al màxim.");
                        }
                    } else if (boto == 2) {
                        if (volum > 0) {
                            volum--;
                            System.out.println("Volum baixat a " + volum);
                        } else {
                            System.out.println("Volum ja està al mínim.");
                        }
                    } else if (boto == 3) {
                        break;
                    } else {
                        System.out.println("Opció no vàlida.");
                    }
                }
            } else if (accio == 4) {
                break;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }
    }
}