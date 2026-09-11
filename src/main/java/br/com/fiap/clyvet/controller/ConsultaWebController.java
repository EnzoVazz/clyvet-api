package br.com.fiap.clyvet.controller;

import br.com.fiap.clyvet.dto.NovaConsultaDTO;
import br.com.fiap.clyvet.model.Clinica;
import br.com.fiap.clyvet.model.Consulta;
import br.com.fiap.clyvet.model.Pet;
import br.com.fiap.clyvet.model.Veterinario;
import br.com.fiap.clyvet.repository.ClinicaRepository;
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

import java.util.List;

@Controller
@RequestMapping("/agendamento")
public class ConsultaWebController {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private ClinicaRepository clinicaRepository;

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


        List<Clinica> clinicas = clinicaRepository.findAll();
        if (clinicas.isEmpty()) {
            bindingResult.reject("semClinica", "Não há nenhuma clínica cadastrada no sistema para vincular a consulta.");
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

        consultaRepository.save(consulta);

        model.addAttribute("mensagemSucesso", "Consulta agendada com sucesso! O agendamento foi salvo no sistema.");
        return "agendamento";
    }
}