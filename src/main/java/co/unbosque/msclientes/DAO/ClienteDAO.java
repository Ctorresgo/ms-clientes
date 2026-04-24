package co.unbosque.msclientes.DAO;

import org.springframework.data.mongodb.repository.MongoRepository;
import co.unbosque.msclientes.DTO.Cliente;

public interface ClienteDAO extends MongoRepository<Cliente, String> {

}