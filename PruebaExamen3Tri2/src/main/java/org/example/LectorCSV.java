package org.example;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class LectorCSV {

    public HashMap<Integer,Empleado> leer(String rutaArchivo){

        HashMap<Integer,Empleado> hasEmpleados = new HashMap<>();
        String[] datos;
        String linea;

        try(BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))){

            br.readLine();//SaltarLinea

            while((linea = br.readLine()) != null){

                datos = linea.split(",");

                int id = Integer.parseInt(datos[0]);
                String nombre =  datos[1];
                String departamento = datos[2];
                String tipo = datos[3];
                double salarioBase = Double.parseDouble(datos[4]);
                int mesesContrato = Integer.parseInt(datos[5]);
                double complemento = Double.parseDouble(datos[6]);


                if (tipo.equals("FIJO")) {
                    EmpleadoFijo eFijo = new EmpleadoFijo(id, nombre, departamento, salarioBase, complemento);
                    hasEmpleados.put(id,eFijo);
                }
                if(tipo.equals("TEMPORAL")){
                    EmpleadoTemporal eTemporal = new EmpleadoTemporal(id,nombre,departamento,salarioBase,mesesContrato);
                    hasEmpleados.put(id,eTemporal);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        return hasEmpleados;
    }
}
