package com.shiftmanager;
import  java.util.ArrayList;

public class Main {

    public static void main (String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        Funcionario funcionario1 = new Funcionario("Isaac", "Developer", 1);
        Funcionario funcionario2 = new Funcionario("Sarah", "Developer", 2);

        funcionarios.add(funcionario1);
        funcionarios.add(funcionario2);

        System.out.println(funcionario1.getNome());
        System.out.println(funcionario1.getCargo());
        System.out.println(funcionario1.getId());

        System.out.println(funcionario2.getNome());
        System.out.println(funcionario2.getCargo());
        System.out.println(funcionario2.getId());

        System.out.println(funcionarios.size());

    }

}
