package br.com.angra.oakberry.inventario;

import br.com.angra.oakberry.item.ItemModel;
import br.com.angra.oakberry.item.ItemRepository;
import br.com.angra.oakberry.item.ItemService;
import br.com.angra.oakberry.produto.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Service
public class InventarioService {

    private InventarioRepository inventarioRepository;
    private ItemRepository itemRepository;
    private ProdutoRepository produtoRepository;
    private ItemService itemService;

    public InventarioService(InventarioRepository inventarioRepository
            ,ItemRepository itemRepository
            ,ProdutoRepository produtoRepository
            ,ItemService itemService) {

        this.inventarioRepository = inventarioRepository;
        this.itemRepository = itemRepository;
        this.produtoRepository = produtoRepository;
        this.itemService = itemService;
    }

    //Criar inventário
    public InventarioModel criarInventarioDeHoje(){
        InventarioModel inventarioNovo = new InventarioModel();
        inventarioNovo.setData(LocalDate.now());

        List<ItemModel> listaDeItens = itemRepository.findAll();
        inventarioNovo.setItens(listaDeItens);
        return inventarioNovo;
    }
    //Atualizar item
    public ItemModel atualizarItemPorId(Long id, ItemModel itemNovo){
        return itemService.atualizarItemPorId(itemNovo,id);
    }
    //Apagar item
    public void apagarItemPorId(Long id){
        itemService.apagarItem(id);
    }
    //Mostrar inventário
    public InventarioModel mostrarInventarioDoDia(){
        LocalDate localDate = LocalDate.now();
        List<InventarioModel> listaInventario = inventarioRepository.findAll();
        for (InventarioModel inventario : listaInventario){
            if (inventario.getData().isEqual(localDate)){
                return inventario;
            }
        }
        return null;
    }
    //Mostrar inventário por data
    public InventarioModel mostrarInventarioPorData(LocalDate localDate){
        List<InventarioModel> listaInventario = inventarioRepository.findAll();
        for (InventarioModel inventario : listaInventario){
            if (inventario.getData().isEqual(localDate)){
                return inventario;
            }
        }
        return null;
    }

}
