package com.mycompany.webapp;

import com.mycompany.models.Product;
import java.io.IOException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "ProductServlet", urlPatterns = "/products")
public class ProductServlet extends HttpServlet {
    private List<Product> products = new ArrayList<>();
    private int idCounter = 1;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("products", products);
        req.getRequestDispatcher("list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));

        Product product = new Product(idCounter++, name, price);
        products.add(product);

        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.getWriter().write("Product added successfully");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));

        Product product = findById(id);
        if (product != null) {
            product.setName(name);
            product.setPrice(price);
            resp.getWriter().write("Product updated");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Product not found");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        boolean removed = products.removeIf(p -> p.getId() == id);

        if (removed) {
            resp.getWriter().write("Product deleted");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Product not found");
        }
    }

    private Product findById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}
