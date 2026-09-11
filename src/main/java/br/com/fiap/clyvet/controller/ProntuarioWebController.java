package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovoProntuarioDTO;
import br.com.fiap.clyvet.model.Consulta;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Prontuario;
import br.com.fiap.clyvet.repository.ConsultaRepository;
import br.com.fiap.clyvet.repository.PetRepository;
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
import java.util.Optional;

@Controller
@RequestMapping("/prontuario")
public class ProntuarioWebController {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private PetRepository petRepository;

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

        Optional<Consulta> consultaOpt = consultaRepository.findById(prontuarioDTO.getIdConsulta());
        if (consultaOpt.isEmpty()) {
            bindingResult.rejectValue("idConsulta", "error.idConsulta", "Consulta não encontrada com esse ID.");
            return "prontuario";
        }
        Consulta consulta = consultaOpt.get();

        Prontuario prontuario = new Prontuario();
        prontuario.setDiagnostico(prontuarioDTO.getDiagnostico());
        prontuario.setDataRegistro(LocalDate.now());
        prontuario.setPet(consulta.getPet());
        Prontuario prontuarioSalvo = prontuarioRepository.save(prontuario);

        consulta.setProntuario(prontuarioSalvo);
        consulta.setStatus("REALIZADA");
        consultaRepository.save(consulta);

        Pet pet = consulta.getPet();
        pet.setPeso(prontuarioDTO.getPeso());
        petRepository.save(pet);

        model.addAttribute("mensagemSucesso", "Prontuário médico salvo oficialmente no banco de dados!");
        return "prontuario";
    }
}