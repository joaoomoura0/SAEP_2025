package br.com.SAEP.controller;

import br.com.SAEP.model.Movimento;
import br.com.SAEP.service.MovimentoService;
import br.com.SAEP.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/app/gestao")
public class GestaoController {

    @Autowired
    private MovimentoService movimentoService;

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public String gestao(Model model) {
        model.addAttribute("movimentos", movimentoService.listarTodos());
        model.addAttribute("produtos", produtoService.listarTodos());
        model.addAttribute("produtosBaixos", movimentoService.listarProdutosComEstoqueBaixo());
        model.addAttribute("movimento", new Movimento());
        return "gestao";
    }

    @PostMapping("/registrar")
    public String registrar(@ModelAttribute Movimento movimento) {
        movimentoService.salvar(movimento);
        return "redirect:/app/gestao";
    }
}
