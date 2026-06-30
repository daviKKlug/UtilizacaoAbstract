/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author davik
 */
public class PessoaJuridica extends Pessoas {
    
    private int numFunc;

    public PessoaJuridica() {
        super();
    }

    public PessoaJuridica(int numFunc) {
        this.numFunc = numFunc;
    }

    public PessoaJuridica(int numFunc, String name, double rendaAnual) {
        super(name, rendaAnual);
        this.numFunc = numFunc;
    }
    
    @Override
    public double imposto(){
        if(numFunc>10){
            return rendaAnual * 0.14;
        }
        else
          return rendaAnual * 0.16;
    }
    
    
    
    
}
