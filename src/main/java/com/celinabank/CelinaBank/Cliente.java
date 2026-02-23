package com.celinabank.CelinaBank;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    private String objetivo;

    // O NetBeans pode gerar os Getters e Setters para você! 
    // (Alt + Insert -> Getter and Setter)
}