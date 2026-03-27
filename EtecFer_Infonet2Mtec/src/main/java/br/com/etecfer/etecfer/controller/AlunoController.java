package br.com.etecfer.etecfer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;





import br.com.etecfer.etecfer.entity.Aluno;
import br.com.etecfer.etecfer.service.AlunoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
@RequestMapping("/alunos")

public class AlunoController {
    

    @Autowired
    private AlunoService alunoService;

    @PostMapping("/salvar")
    public String salvar(@RequestBody Aluno aluno) {
    alunoService.save(aluno);

        return "redirect:/alunos/listar";
    }
    @PostMapping("/listar")
    public String lista(Model model) {
 List <Aluno> alunos = alunoService.findAll();
 model.addAttribute("alunos", alunos);
 
        return "/alunos/ListarAlunos";
    }
    @GetMapping("/criar")
    public String criarForm(Model model) {
        return "aluno/formularioAluno";
    }
       
}
