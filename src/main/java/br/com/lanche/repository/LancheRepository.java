package br.com.lanche.repository;

import br.com.lanche.models.Lanche;

import java.util.ArrayList;
import java.util.List;

public class LancheRepository {

    private List<Lanche> lanches = new ArrayList<>();

    public void adicionarLanche(Lanche lanche) {
        this.lanches.add(lanche);
    }

    public List<Lanche> buscarTodos() {
        return lanches;
    }

    public Lanche buscarPorId(int id) {
        return lanches.stream()
                .filter(lanche -> lanche.getId() == id)
                .findFirst()
                .get();
    }

    public void removerLanche(int id) {
        lanches.removeIf(lanche -> lanche.getId() == id);
    }

    public void atualizarLanche(Lanche lancheAtualizado) {
        Lanche lancheInMemory = buscarPorId(lancheAtualizado.getId());

        lancheInMemory.setCaminhoImagem("" + lancheAtualizado.getCaminhoImagem());
        lancheInMemory.setNome(lancheAtualizado.getNome());
        lancheInMemory.setPreco(lancheAtualizado.getPreco());

    }
}
