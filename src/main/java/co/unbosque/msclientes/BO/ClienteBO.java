package co.unbosque.msclientes.BO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import co.unbosque.msclientes.DAO.ClienteDAO;
import co.unbosque.msclientes.DTO.Cliente;

@RestController
@CrossOrigin(origins = "*")
public class ClienteBO {

    @Autowired
    ClienteDAO clienteDAO;

    @GetMapping("/clientes/listar")
    public List<Cliente> listar() {
        return clienteDAO.findAll();
    }

    @PostMapping("/clientes/guardar")
    public void guardar(@RequestBody Cliente cliente) {
        clienteDAO.save(cliente);
    }

    @PutMapping("/clientes/actualizar")
    public void actualizar(@RequestBody Cliente cliente) {
        clienteDAO.save(cliente);
    }

    @DeleteMapping("/clientes/eliminar/{id}")
    public void eliminar(@PathVariable String id) {
        clienteDAO.deleteById(id);
    }
}