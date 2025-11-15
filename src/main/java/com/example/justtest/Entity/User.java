package com.example.justtest.Entity;

import lombok.Data;

import java.awt.print.PrinterAbortException;

@Data
public class User {
    private int id;

    private String password;
    private String phone;
}
