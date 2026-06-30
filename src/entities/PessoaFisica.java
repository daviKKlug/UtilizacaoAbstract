/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author davik
 */
public class PessoaFisica extends Pessoas {
    
    private double gastoSaude;

    public PessoaFisica() {
        super();
    }

    public PessoaFisica(double gastoSaude) {
        this.gastoSaude = gastoSaude;
    }

    public PessoaFisica(double gastoSaude, String name, double rendaAnual) {
        super(name, rendaAnual);
        this.gastoSaude = gastoSaude;
    }
    
    @Override
    public double imposto(){
        double imposto;
        if(rendaAnual < 20000){
            imposto = rendaAnual * 0.15 - (gastoSaude * 0.5);
        }
        else
           imposto = rendaAnual * 0.25 - (gastoSaude * 0.5);       
        return imposto;
    }
    
    
}
