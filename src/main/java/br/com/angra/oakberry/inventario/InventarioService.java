package br.com.angra.oakberry.inventario;

import br.com.angra.oakberry.item.ItemModel;
import br.com.angra.oakberry.item.ItemRepository;
import br.com.angra.oakberry.item.ItemService;
import br.com.angra.oakberry.produto.ProdutoModel;
import br.com.angra.oakberry.produto.ProdutoRepository;
import br.com.angra.oakberry.produto.ProdutoService;
import org.springframework.data.domain.Sort;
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
    private ProdutoService produtoService;

    public InventarioService(InventarioRepository inventarioRepository
            ,ItemRepository itemRepository
            ,ProdutoRepository produtoRepository
            ,ItemService itemService
            ,ProdutoService produtoService) {

        this.inventarioRepository = inventarioRepository;
        this.itemRepository = itemRepository;
        this.produtoRepository = produtoRepository;
        this.itemService = itemService;
        this.produtoService = produtoService;
    }

    //Criar inventário
    public InventarioModel criarInventarioDeHoje(){
        InventarioModel inventarioNovo = new InventarioModel();
        inventarioNovo.setData(LocalDate.now());

        List<ItemModel> listaDeItens = itemRepository.findAll();
        if (listaDeItens.size() != 0){
            listaDeItens.forEach(i -> i.setQuantidade(0));
            inventarioNovo.setItens(listaDeItens);
        }
        return inventarioNovo;
    }
    //Atualizar item
    public ItemModel atualizarItemPorId(Long id, ItemModel itemNovo){
        return itemService.atualizarItemPorId(itemNovo,id);
    }
    //Adicionar item
    public InventarioModel adicionarItem(ProdutoModel produtoModel){
        itemService.adicionarItem(produtoModel);
        InventarioModel inventarioModel = new InventarioModel();
        List<ItemModel> listaItens = itemRepository.findAll();
        inventarioModel.setItens(listaItens);
        inventarioModel.setData(LocalDate.now());
        List<InventarioModel> listaInventario = inventarioRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        InventarioModel ultimoInventario = listaInventario.get(0);
        Long idUltimoInventario = ultimoInventario.getId();
        inventarioModel.setId(idUltimoInventario);
        return inventarioModel;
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
