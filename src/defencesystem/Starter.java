/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Acer
 */
public class Starter {
    public static void main(String args[]){
        
        MainController controller = new MainController();
        Helicopter helicopter = new Helicopter();
        Tank tank = new Tank();
        Submarine submarine = new Submarine();
        
        controller.setDefenceUnits(helicopter, tank, submarine);
        
        helicopter.setMainController(controller);
        tank.setMainController(controller);
        submarine.setMainController(controller);
        
        controller.setVisible(true);
        helicopter.setVisible(true);
        tank.setVisible(true);
        submarine.setVisible(true);
    }
}
