package br.com.angra.oakberry.inventario;

import br.com.angra.oakberry.item.ItemModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.angra.oakberry.item.ItemModel;
import br.com.angra.oakberry.item.ItemRepository;
import br.com.angra.oakberry.item.ItemService;
import br.com.angra.oakberry.produto.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RestController
@RequestMapping("/sistema")
public class InventarioController {

    private InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    //Criar inventario
    @PostMapping
    public InventarioModel criarInventarioDeHoje(){
        return inventarioService.criarInventarioDeHoje();
    }

    //AtualizarInventario
    @PutMapping
    public ItemModel atualizarItemPorId(Long id, ItemModel itemNovo){
        return inventarioService.atualizarItemPorId(id,itemNovo);
    }

    //Apagar item
    @PutMapping("/apagar/{id}")
    public void ApagarItemPorId(@PathVariable Long id){
        inventarioService.apagarItemPorId(id);
    }

    //mostrar inventário
    @GetMapping
    public InventarioModel mostrarInventarioDoDia(){
        return inventarioService.mostrarInventarioDoDia();
    }

    //Mostrar inventário da data especifica
    public InventarioModel mostrarInventarioPorData(LocalDate localDate){
        return inventarioService.mostrarInventarioPorData(localDate);
    }

}
