// CLASSE OBSOLETA APÓS A IMPLEMENTAÇÃO DE PERSISTÊNCIA COM BANCO DE DADOS


package br.edu.ifto.web.dao;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifto.web.model.Produto;

/**
 * TODO: implemente um repositório em memória para os produtos.
 *
 * O repositório deverá permitir, no mínimo:
 * - listar todos os produtos;
 * - buscar um produto por id.
 */
public class ProdutoMemoriaRepository {
    // TODO: implementar o repositório.

    private List<Produto> produtos = new ArrayList<>();

    public ProdutoMemoriaRepository() {
        produtos.add(new Produto(1, "Notebook", "Notebook para trabalho e estudos", 3500.00, 50));
        produtos.add(new Produto(2, "Mouse", "Mouse óptico USB", 80.00, 40));
        produtos.add(new Produto(3, "Teclado Mecânico", "Teclado mecânico para produtividade", 250.00, 60));
        produtos.add(new Produto(4, "Monitor", "Monitor para estação de trabalho", 1200.00, 30));
        produtos.add(new Produto(5, "Headset", "Headset para aulas e reuniões", 180.00, 45));
    }

    // Método para listar todos os produtos
    public List<Produto> listarProdutos() {
        return produtos;
    }

    // Método para buscar produto por ID
    public Produto buscarProdutoId(int id) {
        for (Produto produto : produtos) {
            if(produto.getId() == id) {
                return produto;
            }
        }
    return null;
    }

}
