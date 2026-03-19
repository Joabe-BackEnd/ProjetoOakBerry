package br.com.angra.oakberry.item;

import br.com.angra.oakberry.inventario.InventarioModel;
import br.com.angra.oakberry.produto.ProdutoModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "tb_item")
@AllArgsConstructor
@NoArgsConstructor
public class ItemModel {

    @Column(name = "item_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "produto_id")
    private ProdutoModel produto;
    @ManyToOne
    @JoinColumn(name = "inventario_id")
    private InventarioModel inventario;
    @Column(name = "item_quantidade")
    private int quantidade;
}
