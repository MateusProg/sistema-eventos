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
@RequestMapping("/api/locais")
@Tag(name = "Local", description = "Gerenciamento de locais")
public class LocalController {
	
	@Autowired
	private LocalRepository localRepository;
	
	@GetMapping
	@Operation(summary = "Pegar Locais", description = "Retorna uma lista de locais cadastrados no sistema")
	public List<Local> listarLocais(){
		return localRepository.findAll();
	}
	
	@PostMapping
	@Operation(summary = "Salvar Local", description = "Persiste um local no banco de dados")
	public Local criarLocal(@RequestBody Local local) {
		return localRepository.save(local);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Deletar Local", description = "Deleta um local persistido no banco de dados a partir do ID")
	public void deletarLocal(@PathVariable Long id) {
	    localRepository.deleteById(id);
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Atualizar Local", description = "Atualiza um local persistido no banco de dados a partir do ID")
	public Local atualizarLocal(@PathVariable Long id, @RequestBody Local novoLocal) {
		Optional<Local> optionalLocal = localRepository.findById(id);
		if (optionalLocal.isPresent()) {
			
			Local local = optionalLocal.get();
	        local.setNome(novoLocal.getNome());
	        local.setEndereco(novoLocal.getEndereco());
	        local.setTamanho(novoLocal.getTamanho());
	        return localRepository.save(novoLocal);
	        
	    }
		return null;
	}

}
