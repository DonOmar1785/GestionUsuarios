/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class FechaUtil {

    public static String obtenerFechaActual() {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        return sdf.format(new Date());
    }
}