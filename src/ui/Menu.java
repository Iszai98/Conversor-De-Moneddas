package ui;

import ExchangeRateService.ExchangeRateService;
import model.ConversionResult;

import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final ExchangeRateService service = new ExchangeRateService();

    public void start() {
        try {
            var rates = service.getRates();

            int opcion;
            do {
                System.out.println("=== Conversor de Monedas ===");
                System.out.println("1. USD a ARS");
                System.out.println("2. USD a BRL");
                System.out.println("3. USD a MXN");
                System.out.println("4. USD a EUR");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();

                if (opcion >= 1 && opcion <= 4) {
                    System.out.print("Ingresa el monto en USD: ");
                    double monto = scanner.nextDouble();
                    ConversionResult result = null;

                    switch (opcion) {
                        case 1 -> result = new ConversionResult(monto, "ARS", monto * rates.get("ARS").getAsDouble());
                        case 2 -> result = new ConversionResult(monto, "BRL", monto * rates.get("BRL").getAsDouble());
                        case 3 -> result = new ConversionResult(monto, "MXN", monto * rates.get("MXN").getAsDouble());
                        case 4 -> result = new ConversionResult(monto, "EUR", monto * rates.get("EUR").getAsDouble());
                    }

                    System.out.println(result);
                }

            } while (opcion != 5);

            System.out.println("Saliendo...");

        } catch (Exception e) {
            System.out.println("Error al consumir la API: " + e.getMessage());
        }
    }
}
