package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovaConsultaDTO;
import br.com.fiap.clyvet.model.Clinica;
import br.com.fiap.clyvet.model.Consulta;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Tutor;
import br.com.fiap.clyvet.model.Veterinario;
import br.com.fiap.clyvet.repository.ClinicaRepository;
import br.com.fiap.clyvet.repository.ConsultaRepository;
import br.com.fiap.clyvet.repository.PetRepository;
import br.com.fiap.clyvet.repository.VeterinarioRepository;
import br.com.fiap.clyvet.service.TutorLogadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/agendamento")
public class ConsultaWebController {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private ClinicaRepository clinicaRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Autowired
    private TutorLogadoService tutorLogadoService;

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("consultaDTO", new NovaConsultaDTO());
        carregarOpcoes(model);
        return "agendamento";
    }

    @PostMapping("/novo")
    public String processarAgendamento(@Valid @ModelAttribute("consultaDTO") NovaConsultaDTO consultaDTO,
                                       BindingResult bindingResult, Model model) {

        carregarOpcoes(model);

        if (bindingResult.hasErrors()) {
            return "agendamento";
        }

        if (petRepository.findById(consultaDTO.getIdPet()).isEmpty()) {
            model.addAttribute("erroGeral", "Esse pet não está cadastrado. Escolha um nome da lista.");
            return "agendamento";
        }

        if (veterinarioRepository.findById(consultaDTO.getIdVeterinario()).isEmpty()) {
            model.addAttribute("erroGeral", "Esse veterinário não está cadastrado. Escolha um nome da lista.");
            return "agendamento";
        }

        List<Clinica> clinicas = clinicaRepository.findAll();
        if (clinicas.isEmpty()) {
            model.addAttribute("erroGeral", "Não há nenhuma clínica cadastrada no sistema para vincular a consulta.");
            return "agendamento";
        }
        Clinica clinica = clinicas.get(0);

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(consultaDTO.getDataHora());
        consulta.setStatus("AGENDADA");

        Pet pet = new Pet();
        pet.setId(consultaDTO.getIdPet());
        consulta.setPet(pet);

        Veterinario vet = new Veterinario();
        vet.setId(consultaDTO.getIdVeterinario());
        consulta.setVeterinario(vet);

        consulta.setClinica(clinica);

        try {
            Consulta consultaSalva = consultaRepository.save(consulta);
            model.addAttribute("consultaCriada", consultaSalva.getId());
            carregarOpcoes(model);
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("erroGeral", "Não foi possível agendar. Confira se o pet e o veterinário existem no banco.");
        }
        return "agendamento";
    }

    @PostMapping("/{id}/cancelar")
    @Transactional
    public String cancelar(@PathVariable Long id, RedirectAttributes redirect) {
        Tutor tutor = tutorLogadoService.obterOuCriar();
        Optional<Consulta> consultaOpt = consultaRepository.findById(id);
        if (consultaOpt.isEmpty()) {
            redirect.addFlashAttribute("erroGeral", "Essa consulta não está na sua lista.");
            return "redirect:/agendamento/novo";
        }

        Consulta consulta = consultaOpt.get();
        Pet pet = consulta.getPet();
        boolean doTutor = pet != null && pet.getTutor() != null && tutor.getId().equals(pet.getTutor().getId());
        boolean aindaAgendada = consulta.getProntuario() == null && "AGENDADA".equalsIgnoreCase(consulta.getStatus());
        if (!doTutor || !aindaAgendada) {
            redirect.addFlashAttribute("erroGeral", "Essa consulta não pode ser cancelada.");
            return "redirect:/agendamento/novo";
        }

        consulta.setStatus("CANCELADA");
        consultaRepository.save(consulta);
        redirect.addFlashAttribute("consultaCancelada", pet.getNome());
        return "redirect:/agendamento/novo";
    }

    private void carregarOpcoes(Model model) {
        Tutor tutor = tutorLogadoService.obterOuCriar();
        List<Pet> pets = petRepository.findByTutorId(tutor.getId());
        List<Veterinario> veterinarios = veterinarioRepository.findAll();
        List<Consulta> agendadas = consultaRepository.findAgendadasDoTutor(tutor.getId());
        model.addAttribute("pets", pets);
        model.addAttribute("veterinarios", veterinarios);
        model.addAttribute("agendadas", agendadas);
        model.addAttribute("semPets", pets.isEmpty());
        if (veterinarios.isEmpty() && !model.containsAttribute("erroGeral")) {
            model.addAttribute("erroGeral", "Não há veterinário cadastrado para receber a consulta.");
        }
    }
}