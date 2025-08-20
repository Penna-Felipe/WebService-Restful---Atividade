package br.edu.ifgoias.academico.services;

import br.edu.ifgoias.academico.dto.AlunoDTO;
import br.edu.ifgoias.academico.dto.AlunoMapper;
import br.edu.ifgoias.academico.entities.Aluno;
import br.edu.ifgoias.academico.repositories.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRep;

    @Autowired
    private AlunoMapper mapper; /

    public List<AlunoDTO> findAll() {
        // Busca as entidades no repositório
        List<Aluno> alunos = alunoRep.findAll();
        // Converte a lista de entidades para uma lista de DTOs
        return alunos.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public AlunoDTO findById(Integer id) {
        // Busca a entidade ou lança uma exceção
        Aluno aluno = alunoRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));
        // Converte a entidade encontrada para DTO
        return mapper.toDTO(aluno);
    }

    public AlunoDTO insert(AlunoDTO dto) {
        // Converte o DTO recebido para uma entidade
        Aluno aluno = mapper.toEntity(dto);
        // Garante que o ID seja nulo para uma nova inserção
        aluno.setIdaluno(null); 
        // Salva a nova entidade no banco
        aluno = alunoRep.save(aluno);
        // Retorna o DTO correspondente à entidade salva (que agora tem um ID)
        return mapper.toDTO(aluno);
    }
    
    public void delete(Integer id) {
        if (!alunoRep.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado, impossível excluir.");
        }
        alunoRep.deleteById(id);
    }

    public AlunoDTO update(Integer id, AlunoDTO dto) {
        // Busca o aluno existente para garantir que ele existe antes de atualizar
        Aluno aluno = alunoRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado, impossível alterar."));

        // Atualiza os dados do aluno existente com os dados do DTO
        aluno.setNome(dto.getNome());
        aluno.setSexo(dto.getSexo());
        aluno.setDt_nasc(dto.getDt_nasc());
        
        // Salva a entidade atualizada
        aluno = alunoRep.save(aluno);
        
        // Retorna o DTO atualizado
        return mapper.toDTO(aluno);
    }
}