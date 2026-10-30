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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.util.List;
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

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Long.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(text == null || text.isBlank() ? null : Long.valueOf(text.trim()));
            }
        });
        binder.registerCustomEditor(Double.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.isBlank()) {
                    setValue(null);
                    return;
                }
                setValue(Double.valueOf(text.trim().replace(',', '.')));
            }
        });
    }

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("prontuarioDTO", new NovoProntuarioDTO());
        carregarConsultas(model);
        return "prontuario";
    }

    @PostMapping("/novo")
    @Transactional
    public String salvarProntuario(@Valid @ModelAttribute("prontuarioDTO") NovoProntuarioDTO prontuarioDTO,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirect) {

        if (bindingResult.hasErrors()) {
            carregarConsultas(model);
            if (prontuarioDTO.getIdConsulta() == null) {
                model.addAttribute("erroGeral", "Escolha a consulta antes de salvar.");
            }
            return "prontuario";
        }

        Optional<Consulta> consultaOpt = consultaRepository.findById(prontuarioDTO.getIdConsulta());
        if (consultaOpt.isEmpty() || consultaOpt.get().getProntuario() != null) {
            carregarConsultas(model);
            model.addAttribute("erroGeral", "Essa consulta não está na lista. Escolha um horário agendado.");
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

        String nomePet = pet.getNome() != null ? pet.getNome() : "pet";
        redirect.addFlashAttribute("mensagemSucesso", "Prontuário salvo. A consulta de " + nomePet + " passou para realizada.");
        return "redirect:/prontuario/novo";
    }

    private void carregarConsultas(Model model) {
        List<Consulta> consultas = consultaRepository.findSemProntuario();
        model.addAttribute("consultas", consultas);
        model.addAttribute("semConsultas", consultas.isEmpty());
    }
}