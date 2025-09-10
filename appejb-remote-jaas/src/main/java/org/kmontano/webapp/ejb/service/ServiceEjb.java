package org.kmontano.webapp.ejb.service;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateful;
import jakarta.ejb.Stateless;
import org.kmontano.webapp.ejb.models.Producto;

import java.util.ArrayList;
import java.util.List;

@DeclareRoles({"ADMIN", "USER"})
@Stateful
public class ServiceEjb implements ServiceEjbRemote {
    private int contador;

    @RolesAllowed({"ADMIN", "USER"})
    public String saludar(String nombre){
        contador++;
        return "Hola que tal " + nombre;
    }

    @RolesAllowed({"ADMIN", "USER"})
    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("peras"));
        productos.add(new Producto("manzanas"));
        productos.add(new Producto("bananas"));
        return productos;
    }

    @RolesAllowed({"ADMIN"})
    @Override
    public Producto crear(Producto producto) {
        Producto p = new Producto(producto.getNombre());

        return p;
    }
}
