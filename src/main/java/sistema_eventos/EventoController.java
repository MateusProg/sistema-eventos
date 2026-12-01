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
@RequestMapping("/api/eventos")
@Tag(name = "Evento", description = "Gerenciamento de eventos")
public class EventoController {
	
	@Autowired
	private EventoRepository eventoRepository;
	
	@GetMapping
	@Operation(summary = "Pegar Eventos", description = "Retorna uma lista de eventos cadastrados no sistema")
	public List<Evento> listarEventos(){
		return eventoRepository.findAll();
	}
	
	@PostMapping
	@Operation(summary = "Salvar Evento", description = "Persiste um evento no banco de dados")
	public Evento criarEvento(@RequestBody Evento evento) {
		return eventoRepository.save(evento);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Deletar Evento", description = "Deleta um evento persistido no banco de dados a partir do ID")
	public void deletarEvento(@PathVariable Long id) {
		eventoRepository.deleteById(id);
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Atualizar Evento", description = "Atualiza um evento persistido no banco de dados a partir do ID")
	public Evento atualizarEvento(@PathVariable Long id, @RequestBody Evento novoEvento) {
		Optional<Evento> optionalEvento = eventoRepository.findById(id);
		if (optionalEvento.isPresent()) {
			
			Evento evento = optionalEvento.get();
	        evento.setNome(novoEvento.getNome());
	        evento.setData(novoEvento.getData());
	        evento.setLocal(novoEvento.getLocal());
	        evento.setParticipantes(novoEvento.getParticipantes());
	        return eventoRepository.save(novoEvento);
	        
	    }
		return null;
	}

}
