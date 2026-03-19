package br.com.angra.oakberry.item;

import br.com.angra.oakberry.produto.ProdutoModel;
import br.com.angra.oakberry.produto.ProdutoRepository;
import br.com.angra.oakberry.produto.ProdutoService;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private ItemRepository itemRepository;
    private ProdutoRepository produtoRepository;

    public ItemService(ItemRepository itemRepository, ProdutoRepository produtoRepository) {
        this.itemRepository = itemRepository;
        this.produtoRepository = produtoRepository;
    }

    //criar item
    public ItemModel criarItem(ItemModel itemModel,Long id){
        if (produtoRepository.existsById(id)){
            ItemModel itemNovo = new ItemModel();
            itemNovo.setQuantidade(itemModel.getQuantidade());
            itemNovo.setProduto(produtoRepository.getById(id));
            return itemRepository.save(itemNovo);
        }else {
            return null;
        }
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
