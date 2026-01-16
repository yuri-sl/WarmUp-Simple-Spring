package com.algacrm.api.algacrm_warmup.Repository;


import com.algacrm.api.algacrm_warmup.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
