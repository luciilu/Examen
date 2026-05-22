package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            int opcion = 0;
            Scanner sc = new Scanner(System.in);
            HashMap<Integer,Empleado> hasEmpleados = new HashMap<>();

            ConnexionDB connexionDB = new ConnexionDB();
            Connection supaBase = connexionDB.conectarBaseDatos();

            if(supaBase != null){
                System.out.println("CONEXION SUPA BASE CORRECTA");
            }

            //Creo la tabla
            crearTabla(supaBase);


            do{

                System.out.println("""
                    1. Leer empleados del CSV
                    2. Mostrar empleados del HashMap
                    3. Insertar empleados en la base de datos
                    4. Consultar empleados de la base de datos
                    0. Salir
                """);

                opcion=sc.nextInt();

                switch(opcion){

                    case 1:
                        LectorCSV lectorCSV = new LectorCSV();
                        hasEmpleados = lectorCSV.leer("src/main/resources/Empleados.csv");
                        break;
                    case 2:
                        mostrarEmpleadosHasMap(hasEmpleados);
                        break;
                    case 3:
                        insertarEmpleadosCSV(supaBase,hasEmpleados);
                        break;
                    case 4:
                        consultarEmpleados(supaBase);
                        break;
                    default:
                        System.out.println("Dato no valido del menu");

                }

            }while (opcion != 0);



        } catch (Exception e) {
            e.printStackTrace();
        }


    }


    public static void crearTabla(Connection supaBase) throws SQLException {

        Statement stmt = supaBase.createStatement();

        String sql = """
                CREATE TABLE IF NOT EXISTS empleados (
                    id INT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    departamento VARCHAR(100) NOT NULL,
                    tipo VARCHAR(20) NOT NULL,
                    salario_base DECIMAL(10,2) NOT NULL,
                    meses_contrato INT,
                    complemento DECIMAL(10,2),
                    salario_final DECIMAL(10,2) NOT NULL
                );
                """;

        stmt.executeUpdate(sql);

        System.out.println("Tabla insertada");
    }

    public static void insertarEmpleadosCSV(Connection supaBase, HashMap<Integer,Empleado> hasEmpleados) throws SQLException {

        String sql = """
                INSERT INTO empleados\s
                (id, nombre, departamento, tipo, salario_base, meses_contrato, complemento, salario_final)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT (id) DO NOTHING;
                """;

        PreparedStatement ps = supaBase.prepareStatement(sql);

        System.out.println(hasEmpleados.size());
        for(Empleado e : hasEmpleados.values()) {

            ps.setInt(1, e.getId());
            ps.setString(2,e.getNombre());
            ps.setString(3,e.getDepartamento());
            ps.setString(4,e.getTipo());
            ps.setDouble(5,e.getSalarioBase());
            ps.setObject(6, e.getMesesContrato());
            ps.setObject(7, e.getComplemento());
            ps.setDouble(8,e.calcularSalario());

            ps.executeUpdate();
        }

        System.out.println("INSERCION DE EMPLEADOS CSV  CORRECTO");

    }

    public static void consultarEmpleados(Connection supaBase) throws SQLException {

        Statement stmt = supaBase.createStatement();

        String sql = """
                SELECT id, nombre, departamento, tipo, salario_base, meses_contrato, complemento, salario_final
                FROM empleados
                ORDER BY id;
                """;

        ResultSet rs = stmt.executeQuery(sql);

        while(rs.next()){

            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            String departamento = rs.getString("departamento");
            String tipo = rs.getString("tipo");
            double salarioBase = rs.getDouble("salario_base");
            int mesesContrato = rs.getInt("meses_contrato");
            double salarioFinal = rs.getDouble("salario_final");

            System.out.println(id+" - "+nombre+" - "+departamento+" - "+tipo+" - "+salarioBase+" - "+mesesContrato+salarioFinal);

        }



    }

    public static void mostrarEmpleadosHasMap(HashMap<Integer,Empleado> hasEmpleados){

        for(Empleado e : hasEmpleados.values()) {
            System.out.println(e);
        }
    }
}
