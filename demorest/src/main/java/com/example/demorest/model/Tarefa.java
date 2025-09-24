package com.example.demorest.model;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;


@Entity
public class Tarefa {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nomeDaTarefa;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private LocalDate dataDeEntrega;
	private String responsavel;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}	
	public String getNomeDaTarefa() {
		return nomeDaTarefa;
	}
	public void setNomeDaTarefa(String nomeDaTarefa) {
		this.nomeDaTarefa = nomeDaTarefa;
	}
	public LocalDate getDataDeEntrega() {
        return dataDeEntrega;
    }
    public void setDataDeEntrega(LocalDate dataDeEntrega) {
        this.dataDeEntrega = dataDeEntrega;
    }
    public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}
	@Override
	public String toString() {
		return "Contato [id=" + id + ", nomeDaTarefa=" + nomeDaTarefa + ", dataDeEntrega=" + dataDeEntrega + ", responsavel=" + responsavel + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, nomeDaTarefa, dataDeEntrega, responsavel);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(nomeDaTarefa, other.nomeDaTarefa) && Objects.equals(dataDeEntrega, other.dataDeEntrega) && Objects.equals(id, other.id)
				&& Objects.equals(responsavel, other.responsavel);
	}
}
