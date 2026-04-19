package com.mycompany.elegantfantasy3;

import com.elegantfantasy.dao.ProductoDAO;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        dao.consultarProductos();

    }
}