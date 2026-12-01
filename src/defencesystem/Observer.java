/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Acer
 */
public interface Observer {
    void updateStrength(String unitName, Strength strength);
    void receiveMessage(String unitName, String message);
    void updateArea(String unitName, String area);
}
