package br.com.lanche.application;

import br.com.lanche.models.Lanche;
import br.com.lanche.repository.LancheRepository;
import br.com.lanche.service.LancheService;

public class LancheApplication {
    private LancheService lancheService = new LancheService();
    private LancheRepository lancheRepository = new LancheRepository();

    public LancheApplication() {
        LancheService lancheService = new LancheService();
        LancheRepository lancheRepository = new LancheRepository();
    }

    public void adicionar(Lanche lanche) {
        lancheRepository.adicionarLanche(lanche);

    }
}
