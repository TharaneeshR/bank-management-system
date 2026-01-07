package net.javaproject.BankingApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Accountdto {
    private Long id;
    private String accountHolderName;
    private double balance;
}
