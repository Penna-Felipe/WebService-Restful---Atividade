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
        List<Aluno> alunos = alunoRep.findAll();
        return alunos.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public AlunoDTO findById(Integer id) {
        Aluno aluno = alunoRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));
        return mapper.toDTO(aluno);
    }

    public AlunoDTO insert(AlunoDTO dto) {
        Aluno aluno = mapper.toEntity(dto);
        aluno.setIdaluno(null); 
        aluno = alunoRep.save(aluno);
        return mapper.toDTO(aluno);
    }
    
    public void delete(Integer id) {
        if (!alunoRep.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado, impossível excluir.");
        }
        alunoRep.deleteById(id);
    }

    public AlunoDTO update(Integer id, AlunoDTO dto) {
        Aluno aluno = alunoRep.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado, impossível alterar."));

        aluno.setNome(dto.getNome());
        aluno.setSexo(dto.getSexo());
        aluno.setDt_nasc(dto.getDt_nasc());
        
        aluno = alunoRep.save(aluno);
        
        return mapper.toDTO(aluno);
    }
}