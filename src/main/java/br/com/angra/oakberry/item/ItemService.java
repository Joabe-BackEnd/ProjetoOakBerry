package br.com.angra.oakberry.item;

import br.com.angra.oakberry.produto.ProdutoModel;
import br.com.angra.oakberry.produto.ProdutoRepository;
import br.com.angra.oakberry.produto.ProdutoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private ItemRepository itemRepository;
    private ProdutoRepository produtoRepository;

    public ItemService(ItemRepository itemRepository, ProdutoRepository produtoRepository) {
        this.itemRepository = itemRepository;
        this.produtoRepository = produtoRepository;
    }

    //criar item
    public ItemModel adicionarItem(ProdutoModel produtoModel){
        ItemModel itemNovo = new ItemModel();
        itemNovo.setQuantidade(0);
        itemNovo.setProduto(produtoRepository.save(produtoModel));
        return itemRepository.save(itemNovo);
    }
    //apagar item por id
    public void apagarItem(Long id){
        itemRepository.deleteById(id);
    }
    //atualizar item
    public ItemModel atualizarItemPorId(ItemModel itemAtualizado, Long id){
        if (itemRepository.existsById(id)){
            itemAtualizado.setId(id);
            return itemRepository.save(itemAtualizado);
        }
        return null;
    }
}
