package model;

import java.text.DateFormat;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tbl_equipo_dental")
@Getter
@Setter
@DynamicInsert
@AllArgsConstructor
@NoArgsConstructor
public class EquipoDental {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nro_equipo")
	private Integer nroEquipo;
	
	@Column(name = "nombre")
	private String nombre;
	
	@Column(name = "costo")
	private double costo;
	
	@Column(name = "fec_adquisicion")
	private LocalDate fecAdquisicion;
	
	@Column(name = "estado")
	private String estado;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@Column(name = "id_dentista")
	private Dentista dentista;
	
}
