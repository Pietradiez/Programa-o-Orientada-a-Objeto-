/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escola;

/**
 *
 * @author IFSP
 */
public class TestaEscola {
    public static void main(String[] args){
        //novo curso 
        Curso c1 = new Curso();
        c1.setCodigo(1);
        c1.setNome("ADS");
        c1.setNivel("Superior");
        
        //Novo Professor
        Professor p1 = new Professor();
        p1.setProntuario("CV3032523");
        p1.setNome("Wendel");
        p1.setFormacao("Programação Orientada a Objetos 2");
        p1.setTitulacao("Mestre");
        
        //Novo Aluno
        Aluno a1 = new Aluno();
        a1.setProntuario("CV3102645");
        a1.setNome("Pietra");
        a1.setDataNasc("02/08/2006");
        a1.setCurso(c1);// 1 - ADS
        
        
        
    }
    
}
