package br.com.angra.oakberry.inventario;

import br.com.angra.oakberry.item.ItemModel;
import br.com.angra.oakberry.produto.ProdutoModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.angra.oakberry.item.ItemModel;
import br.com.angra.oakberry.item.ItemRepository;
import br.com.angra.oakberry.item.ItemService;
import br.com.angra.oakberry.produto.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    private InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    //Criar inventario
    @PostMapping("/criar")
    public InventarioModel criarInventarioDeHoje(){
        return inventarioService.criarInventarioDeHoje();
    }

    //AtualizarInventario
    @PutMapping("/atualizar/item/{id}")
    public ItemModel atualizarItemPorId(@PathVariable Long id, @RequestBody ItemModel itemNovo){
        return inventarioService.atualizarItemPorId(id,itemNovo);
    }

    //Apagar item
    @PutMapping("/apagar/{id}")
    public void ApagarItemPorId(@PathVariable Long id){
        inventarioService.apagarItemPorId(id);
    }

    //mostrar inventário
    @GetMapping("/mostrar")
    public InventarioModel mostrarInventarioDoDia(){
        return inventarioService.mostrarInventarioDoDia();
    }

    //Mostrar inventário da data especifica
    @GetMapping("/mostrar/data/{localDate}")
    public InventarioModel mostrarInventarioPorData(@PathVariable LocalDate localDate){
        return inventarioService.mostrarInventarioPorData(localDate);
    }
    //Criar item novo
    @PutMapping("/criar/item")
    public InventarioModel criarItem(ProdutoModel produtoModel){
        return inventarioService.adicionarItem(produtoModel);
    }

}
