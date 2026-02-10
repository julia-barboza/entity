package projeto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vacinacao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String codigo;
	private String validade;
	private String periodo;
	
	public Vacinacao() {}
	
	public Vacinacao(String codigo, String validade, String período) {
		this.codigo = codigo;
		this.periodo = período;
		this.validade = validade;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getValidade() {
		return validade;
	}

	public void setValidade(String validade) {
		this.validade = validade;
	}

	public String getPeríodo() {
		return periodo;
	}

	public void setPeríodo(String período) {
		this.periodo = período;
	}
}
