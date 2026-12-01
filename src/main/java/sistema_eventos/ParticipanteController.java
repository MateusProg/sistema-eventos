package sistema_eventos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/participantes")
@Tag(name = "Participante", description = "Gerenciamento de participantes")
public class ParticipanteController {
	
	@Autowired
	private ParticipanteRepository participanteRepository;
	
	@GetMapping
	@Operation(summary = "Pegar Participantes", description = "Retorna uma lista de participantes cadastrados no sistema")
	public List<Participante> listarParticipantes(){
		return participanteRepository.findAll();
	}
	
	@PostMapping
	@Operation(summary = "Salvar Participante", description = "Persiste um participante no banco de dados")
	public Participante criarParticipante(@RequestBody Participante participante) {
		return participanteRepository.save(participante);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Deletar Participante", description = "Deleta um participante persistido no banco de dados a partir do ID")
	public void deletarParticipante(@PathVariable Long id) {
		participanteRepository.deleteById(id);
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Atualizar Participante", description = "Atualiza um participante persistido no banco de dados a partir do ID")
	public Participante atualizarParticipante(@PathVariable Long id, @RequestBody Participante novoParticipante) {
		Optional<Participante> optionalParticipante = participanteRepository.findById(id);
		if (optionalParticipante.isPresent()) {
			
			Participante participante = optionalParticipante.get();
	        participante.setNome(novoParticipante.getNome());
	        participante.setCpf(novoParticipante.getCpf());
	        participante.setIdade(novoParticipante.getIdade());
	        participante.setEventos(novoParticipante.getEventos());
	        return participanteRepository.save(novoParticipante);
	        
	    }
		return null;
	}

}
