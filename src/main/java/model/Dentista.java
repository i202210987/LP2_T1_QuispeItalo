package model;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tbl_dentista")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Dentista {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_dentista")
	@EqualsAndHashCode.Include
	private Integer idDentista;
	
	@Column(name = "cop")
	private String cop;
	
	@Column(name = "nombre_completo")
	private String nombreCompleto;
	
	@Column(name = "fecha_inicio_contrato")
	private LocalDate fecInicioContrato;
	
	@Column(name = "turno")
	private String turno;
	
	@Column(name = "correo")
	private String correo;
	
	@Column(name = "id_especialidad")
	private Integer idEspecialidad;
	
	@Override
	public String toString() {
		return nombreCompleto;
	}

}

