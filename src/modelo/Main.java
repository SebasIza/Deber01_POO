/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Main {
    //Deber
    public static void main(String[] args) {
        //Objetoc Prod
        Producto producto1 = new Producto();
        producto1.id = 1;
        producto1.nombre = "Laptop HP";
        producto1.precio = 500.00;
        producto1.stock = 15;
        
        
        Producto producto2 = new Producto();
        producto2.id = 2;
        producto2.nombre = "Mouse genius";
        producto2.precio = 15.00;
        producto2.stock = 20;
        
        Producto producto3 = new Producto();
        producto3.id = 3;
        producto3.nombre = "Televisor LG";
        producto3.precio = 750.00;
        producto3.stock = 5;
        
        Producto producto4 = new Producto();
        producto4.id = 4;
        producto4.nombre = "IPhone 16";
        producto4.precio = 1500.00;
        producto4.stock = 45;
        
        Producto producto5 = new Producto();
        producto5.id = 5;
        producto5.nombre = "Monitor Teros";
        producto5.precio = 250.00;
        producto5.stock = 6;
        
        //Obj Prove
        Provedor provedor1 = new Provedor();
        provedor1.idProvedor = 1;
        provedor1.nombreEmpresa = "TecnoMega";
        provedor1.telefono = 700456213;
        provedor1.direccion = "Av. Luis Gomes 12";
        provedor1.ciudad = "Quito";
        provedor1.pais = "Ecuador";
        
        Provedor provedor2 = new Provedor();
        provedor2.idProvedor = 2;
        provedor2.nombreEmpresa = "Cartimex";
        provedor2.telefono = 999887744;
        provedor2.direccion = "Av. Pedro Pascal 45";
        provedor2.ciudad = "Madrid";
        provedor2.pais = "España";
        
        Provedor provedor3 = new Provedor();
        provedor3.idProvedor = 3;
        provedor3.nombreEmpresa = "Intcomex";
        provedor3.telefono = 800444551;
        provedor3.direccion = "Av. Cruce de Rios";
        provedor3.ciudad = "New York";
        provedor3.pais = "Estados Unidos";
        
        Provedor provedor4 = new Provedor();
        provedor4.idProvedor = 4;
        provedor4.nombreEmpresa = "Impormel";
        provedor4.telefono = 100457984;
        provedor4.direccion = "Gran Vía de les Corts ";
        provedor4.ciudad = "Barcelona";
        provedor4.pais = "España";
        
        Provedor provedor5 = new Provedor();
        provedor5.idProvedor = 1;
        provedor5.nombreEmpresa = "IDC Mayorista";
        provedor5.telefono = 900415560;
        provedor5.direccion = "Av. Paseo de la Reforma";
        provedor5.ciudad = "Ciudad de México";
        provedor5.pais = "México";
        
        //Obj Cliente
        Cliente cliente1 = new Cliente();
        cliente1.cedula = 1004879546;
        cliente1.nombre = "Luis";
        cliente1.apellido = "Vera";
        cliente1.telefono = 987654321;
        cliente1.direccion = "Av. Libertador 456";
        cliente1.ciudad = "Quito";
        cliente1.pais = "Ecuador";
        
        Cliente cliente2 = new Cliente();
        cliente2.cedula = 1245687948;
        cliente2.nombre = "María";
        cliente2.apellido = "Gómez";
        cliente2.telefono = 456123456;
        cliente2.direccion = "Calle False123";
        cliente2.ciudad = "Buenos Aires";
        cliente2.pais = "Argentina";
        
        Cliente cliente3 = new Cliente();
        cliente3.cedula = 1006549877;
        cliente3.nombre = "Carlos";
        cliente3.apellido = "López";
        cliente3.telefono = 988774455;
        cliente3.direccion = "Av. Carrera 7";
        cliente3.ciudad = "Bogotá";
        cliente3.pais = "Colombia";
        
        Cliente cliente4 = new Cliente();
        cliente4.cedula = 1102345678;
        cliente4.nombre = "Luis";
        cliente4.apellido = "Torres";
        cliente4.telefono = 874445514;
        cliente4.direccion = "Av. de la Castellana 89";
        cliente4.ciudad = "Madrid";
        cliente4.pais = "España";
        
        Cliente cliente5 = new Cliente();
        cliente5.cedula = 1722334455;
        cliente5.nombre = "Elena";
        cliente5.apellido = "Torres";
        cliente5.telefono = 987665412;
        cliente5.direccion = "Paseo de la Reforma 200";
        cliente5.ciudad = "Santiago";
        cliente5.pais = "Chile";
        
        //Obj Vend
        Vendedor vendedor1 = new Vendedor();
        vendedor1.idVendedor = 1;
        vendedor1.nombre = "Andrés";
        vendedor1.apellido = "Morales";
        vendedor1.telefono = 987445611;
        vendedor1.sucursal = "Sucursal 1";
        
        Vendedor vendedor2 = new Vendedor();
        vendedor2.idVendedor = 2;
        vendedor2.nombre = "Sofía";
        vendedor2.apellido = "Ramírez";
        vendedor2.telefono = 945451115;
        vendedor2.sucursal = "Sucursal 2";
        
        Vendedor vendedor3 = new Vendedor();
        vendedor3.idVendedor = 3;
        vendedor3.nombre = "Valentina";
        vendedor3.apellido = "Cruz";
        vendedor3.telefono = 985552221;
        vendedor3.sucursal = "Sucursal 3";
        
        Vendedor vendedor4 = new Vendedor();
        vendedor4.idVendedor = 4;
        vendedor4.nombre = "Diego";
        vendedor4.apellido = "Morales";
        vendedor4.telefono = 974551364;
        vendedor4.sucursal = "Sucursal 4";
        
        Vendedor vendedor5 = new Vendedor();
        vendedor5.idVendedor = 5;
        vendedor5.nombre = "Javier";
        vendedor5.apellido = "Castro";
        vendedor5.telefono = 981965611;
        vendedor5.sucursal = "Sucursal 5";
        
                
    }
}
