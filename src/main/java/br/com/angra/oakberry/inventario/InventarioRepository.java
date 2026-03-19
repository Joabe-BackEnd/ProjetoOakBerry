package br.com.angra.oakberry.inventario;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioRepository extends JpaRepository<InventarioModel,Long> {
}
