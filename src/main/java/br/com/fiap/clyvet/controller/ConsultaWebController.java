package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovaConsultaDTO;
import br.com.fiap.clyvet.model.Consulta;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Veterinario;
import br.com.fiap.clyvet.model.Clinica;
import br.com.fiap.clyvet.repository.ConsultaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/agendamento")
public class ConsultaWebController {

    @Autowired
    private ConsultaRepository consultaRepository;

    @GetMapping("/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("consultaDTO", new NovaConsultaDTO());
        return "agendamento";
    }

    @PostMapping("/novo")
    public String processarAgendamento(@Valid @ModelAttribute("consultaDTO") NovaConsultaDTO consultaDTO,
                                       BindingResult bindingResult, Model model) {
        
        if (bindingResult.hasErrors()) {
            return "agendamento";
        }

        Consulta consulta = new Consulta();
        // Na sua entidade o nome do campo é dataConsulta
        consulta.setDataConsulta(consultaDTO.getDataHora());
        consulta.setStatus("AGENDADA");
        
        Pet pet = new Pet();
        pet.setId(consultaDTO.getIdPet()); // A sua entidade usa setId()
        consulta.setPet(pet);
        
        Veterinario vet = new Veterinario();
        vet.setId(consultaDTO.getIdVeterinario());
        consulta.setVeterinario(vet);

        // A sua Entidade Consulta exige uma Clinica (nullable = false).
        // Vamos fixar o ID 1 para o fluxo do formulário web funcionar sem erros no Oracle
        Clinica clinica = new Clinica();
        clinica.setId(1L);
        consulta.setClinica(clinica);

        consultaRepository.save(consulta);

        model.addAttribute("mensagemSucesso", "Consulta agendada com sucesso! O agendamento foi salvo no sistema.");
        return "agendamento";
    }
}