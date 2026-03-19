package br.com.angra.oakberry.produto;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProdutoService {

    private ProdutoRepository produtoRepository;
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    //Criar produto
    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }
    //Apagar produto
    public void deletarProdutoPorID(Long id){
        produtoRepository.deleteById(id);
    }
    //Renomear Produto
    public ProdutoModel atualizarNomeDoProdutoPorID(Long id, ProdutoModel produtoAtualizado){
        if (produtoRepository.existsById(id)){
            produtoAtualizado.setId(id);
            return produtoRepository.save(produtoAtualizado);
        }
        return null;
    }
}
