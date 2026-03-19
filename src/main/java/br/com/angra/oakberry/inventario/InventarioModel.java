package br.com.angra.oakberry.inventario;

import br.com.angra.oakberry.item.ItemModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tb_inventario")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventarioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "data")
    private LocalDate data;
    @OneToMany(mappedBy = "inventario")
    @JsonIgnore
    private List<ItemModel> itens;
}
