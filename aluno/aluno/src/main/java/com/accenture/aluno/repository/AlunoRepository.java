package com.accenture.aluno.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.accenture.aluno.model.Aluno;

@Repository
public interface AlunoRepository  extends CrudRepository<Aluno, Integer>{

}
