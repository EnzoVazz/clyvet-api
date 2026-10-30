package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovoPetDTO;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.repository.ConsultaRepository;
import br.com.fiap.clyvet.repository.PetRepository;
import br.com.fiap.clyvet.service.PetService;
import br.com.fiap.clyvet.service.TutorLogadoService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.beans.PropertyEditorSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/pets")
public class PetWebController {

    private final PetRepository petRepository;
    private final ConsultaRepository consultaRepository;
    private final PetService petService;
    private final TutorLogadoService tutorLogadoService;

    public PetWebController(PetRepository petRepository,
                            ConsultaRepository consultaRepository,
                            PetService petService,
                            TutorLogadoService tutorLogadoService) {
        this.petRepository = petRepository;
        this.consultaRepository = consultaRepository;
        this.petService = petService;
        this.tutorLogadoService = tutorLogadoService;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Integer.class, numeroVazioViraNulo(text -> Integer.valueOf(text)));
        binder.registerCustomEditor(Double.class, numeroVazioViraNulo(text -> Double.valueOf(text)));
    }

    @GetMapping
    public String exibir(Model model) {
        model.addAttribute("petDTO", new NovoPetDTO());
        carregarPets(model);
        return "pets";
    }

    @PostMapping
    public String cadastrar(@Valid @ModelAttribute("petDTO") NovoPetDTO petDTO,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirect) {
        if (bindingResult.hasErrors()) {
            carregarPets(model);
            return "pets";
        }

        Tutor tutor = tutorLogadoService.obterOuCriar();
        Pet pet = new Pet();
        pet.setNome(petDTO.getNome().trim());
        pet.setEspecie(petDTO.getEspecie().trim());
        String cor = petDTO.getCor();
        pet.setCor(cor == null || cor.isBlank() ? null : cor.trim());
        pet.setIdade(petDTO.getIdade());
        pet.setPeso(petDTO.getPeso());
        pet.setTutor(tutor);

        try {
            Pet salvo = petRepository.save(pet);
            redirect.addFlashAttribute("petCadastrado", salvo.getNome());
            return "redirect:/pets";
        } catch (DataIntegrityViolationException ex) {
            carregarPets(model);
            model.addAttribute("erroGeral", "Não foi possível salvar o pet. Confira os dados e tente de novo.");
            return "pets";
        }
    }

    @PostMapping("/{id}/remover")
    public String remover(@PathVariable Long id, RedirectAttributes redirect) {
        Tutor tutor = tutorLogadoService.obterOuCriar();
        Optional<Pet> petOpt = petRepository.findById(id);
        if (petOpt.isEmpty() || petOpt.get().getTutor() == null
                || !tutor.getId().equals(petOpt.get().getTutor().getId())) {
            redirect.addFlashAttribute("erroGeral", "Esse pet não está na sua lista.");
            return "redirect:/pets";
        }

        Pet pet = petOpt.get();
        if (!consultaRepository.findByPetId(id).isEmpty()) {
            redirect.addFlashAttribute("erroGeral", pet.getNome() + " já tem consulta marcada. O cadastro fica para o histórico.");
            return "redirect:/pets";
        }

        try {
            petRepository.delete(pet);
            redirect.addFlashAttribute("petRemovido", pet.getNome());
        } catch (DataIntegrityViolationException ex) {
            redirect.addFlashAttribute("erroGeral", pet.getNome() + " já tem atendimento registrado. O cadastro fica para o histórico.");
        }
        return "redirect:/pets";
    }

    private void carregarPets(Model model) {
        Tutor tutor = tutorLogadoService.obterOuCriar();
        List<Pet> pets = petRepository.findByTutorId(tutor.getId());
        Map<Long, String> alertas = new LinkedHashMap<>();
        for (Pet pet : pets) {
            alertas.put(pet.getId(), petService.gerarAlertaClinico(pet.getId()));
        }
        model.addAttribute("pets", pets);
        model.addAttribute("alertas", alertas);
    }

    private PropertyEditorSupport numeroVazioViraNulo(java.util.function.Function<String, Number> parser) {
        return new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.isBlank()) {
                    setValue(null);
                    return;
                }
                setValue(parser.apply(text.trim().replace(',', '.')));
            }
        };
    }
}
