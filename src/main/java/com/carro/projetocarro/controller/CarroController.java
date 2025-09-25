package com.carro.projetocarro.controller;

import org.springframework.web.bind.annotation.RequestMapping;

public class CarroController {
    @Controller
@RequestMapping("/carros")
public class CarroController {

    // Injeção de dependência da service de carros
    @Autowired
    private CarroService carroService;

    // Método para salvar um carro
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Carro carro) {
        carroService.save(carro);
        return "redirect:/carros/listar";
    }

    // Método para listar todos os carros
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Carro> carros = carroService.findAll();
        model.addAttribute("carros", carros);
        return "carro/listarCarro";
    }

    // Método para abrir o formulário de carro
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("carro", new Carro());
        return "carro/formularioCarro";
    }

    // Método para excluir um carro pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Integer id) {
        carroService.deleteById(id);
        return "redirect:/carros/listar";
    }

    // Método para abrir o formulário de edição de carros
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable("id") Integer id, Model model) {
        Carro carro = carroService.findById(id);
        model.addAttribute("carro", carro);
        return "carro/formularioCarro";
    }
}
}
