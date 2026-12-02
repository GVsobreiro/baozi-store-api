package br.com.baozistore.baozi_store_api.repository;

import br.com.baozistore.baozi_store_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}