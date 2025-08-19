package br.com.lanche.service;

import br.com.lanche.models.Lanche;

public class LancheService {

    private static final String PASTA_IMAGENS = "src/main/resources/imagens/";

    private static String salvarImagem(Lanche lanche) {

        return PASTA_IMAGENS + lanche.getCaminhoImagem();
    }
}
