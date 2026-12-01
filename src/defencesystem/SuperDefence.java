/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Acer
 */
public class SuperDefence extends javax.swing.JFrame{
     private Strength strength;

    public void updateStrength(Strength strength) {
        this.strength = strength;
    }

    public Strength getStrength() {
        return strength;
    }

}
