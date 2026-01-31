package com.bakery.controllers;



import com.bakery.entities.Product;
import com.bakery.service.ProductService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;


import java.util.List;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {

    @Inject
    ProductService service;

    @GET
    public List<Product> listProducts() {
        return service.listAll();
    }

    @POST
    @Transactional
    public void addProduct(Product product) {
        service.addProduct(product);
    }

    @PUT
    @Transactional
    public void updateProduct(Product product) {
        service.updateProduct(product);
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void deleteProduct(@PathParam("id") Long id) {
        service.deleteProduct(id);
    }
}
