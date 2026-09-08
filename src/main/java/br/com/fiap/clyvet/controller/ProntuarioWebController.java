package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovoProntuarioDTO;
import br.com.fiap.clyvet.model.Prontuario;
import br.com.fiap.clyvet.repository.ProntuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.time.LocalDate;

@Controller
@RequestMapping("/prontuario")
public class ProntuarioWebController {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("prontuarioDTO", new NovoProntuarioDTO());
        return "prontuario";
    }

    @PostMapping("/novo")
    public String salvarProntuario(@Valid @ModelAttribute("prontuarioDTO") NovoProntuarioDTO prontuarioDTO,
                                   BindingResult bindingResult, Model model) {
        
        if (bindingResult.hasErrors()) {
            return "prontuario";
        }

        Prontuario prontuario = new Prontuario();
        // A sua entidade Prontuario só tem Diagnostico e Data (ignoramos peso e consulta no banco)
        prontuario.setDiagnostico(prontuarioDTO.getDiagnostico());
        prontuario.setDataRegistro(LocalDate.now()); 

        prontuarioRepository.save(prontuario);

        model.addAttribute("mensagemSucesso", "Prontuário médico salvo oficialmente no banco de dados!");
        return "prontuario";
    }
}