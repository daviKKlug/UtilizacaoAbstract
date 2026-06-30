/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividadeabstract;

import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Pessoas;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author davik
 */
public class Program {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Pessoas> lista = new ArrayList<>();
        
        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        for (int i = 0; i < n; i++) {
            System.out.println("Tax payer #" +( 1+i) + " data:");
            System.out.print("Individual or company(i/c)? ");
            char type = sc.next().charAt(0);
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Anual Income: ");
            double anualIncome = sc.nextDouble();
            switch(type){
                case 'c':
                    System.out.print("Number of employees: ");
                    int numFunc = sc.nextInt();
                    lista.add(new PessoaJuridica(numFunc, name, anualIncome));
                    break;
                case 'i':
                    System.out.print("Health expenditures: ");
                    double gastoSaude = sc.nextDouble();
                    lista.add(new PessoaFisica(gastoSaude, name, anualIncome));    
            }
            sc.nextLine();
        }
        
        double totalImposto = 0;
        for (Pessoas p : lista) {
           totalImposto = totalImposto + p.imposto();
           System.out.println(p.getName() + " $ " + String.format("%.2f", p.imposto()));          
        }
        
        System.out.println("TOTAL TAXES: $ " + String.format("%.2f", totalImposto));
        
    }
}
