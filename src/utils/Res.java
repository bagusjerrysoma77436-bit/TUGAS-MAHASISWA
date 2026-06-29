/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import javax.swing.JOptionPane;
import java.awt.Component;

/**
 *
 * @author jerry
 */
public class Res {
    
    public static void showInfo(Component parent, String massage){
        JOptionPane.showMessageDialog(parent, massage, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void showWarning(Component parent, String message){
        JOptionPane.showMessageDialog(parent, message, "Peringatan / Ditolak", JOptionPane.WARNING_MESSAGE);
    }
    
    public static void showError(Component parent, String message){
        JOptionPane.showMessageDialog(parent, message, "Peringatan / Ditolak", JOptionPane.ERROR_MESSAGE);
    }
}
