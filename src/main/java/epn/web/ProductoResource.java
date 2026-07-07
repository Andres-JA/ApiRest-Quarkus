package epn.web;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.NotFoundException;
import java.util.List;

@Path("/productos")
public class ProductoResource {

    @GET
    public List<Producto> listar() {
        return Producto.listAll();
    }

    @GET
    @Path("/{id}")
    public Producto obtener(@PathParam("id") Long id) {
        return Producto.findById(id);
    }

    @POST
    @Transactional
    public Response crear(@Valid Producto producto) {
        producto.persist();
        return Response.status(Response.Status.CREATED).entity(producto).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Producto actualizar(@PathParam("id") Long id, @Valid Producto producto) {
        Producto entity = Producto.findById(id);
        if (entity == null) {
            throw new NotFoundException("Producto no encontrado con id: " + id);
        }
        entity.nombre = producto.nombre;
        entity.descripcion = producto.descripcion;
        entity.precio = producto.precio;
        entity.stock = producto.stock;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {
        Producto entity = Producto.findById(id);
        if (entity == null) {
            throw new NotFoundException("Producto no encontrado con id: " + id);
        }
        entity.delete();
        return Response.noContent().build();
    }
}
