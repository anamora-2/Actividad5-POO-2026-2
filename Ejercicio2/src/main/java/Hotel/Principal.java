/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hotel;

/**
 *
 * @author anamo
 */
public class Principal {
    public static void main(String[] args) {
        VentanaPrincipal miVentanaPrincipal;
        Hotel hotel = new Hotel();
        miVentanaPrincipal = new VentanaPrincipal(hotel);
        miVentanaPrincipal.setVisible(true);
    }
}
