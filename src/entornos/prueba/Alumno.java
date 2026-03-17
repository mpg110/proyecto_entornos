package entornos.prueba;
import java.util.Objects;

public class Alumno {
	protected int nia_propio;
	protected static int nia = 0;
	protected String nombreAlumno;
	protected String empresa;
	
	public Alumno(String n) {
		this.nombreAlumno = n;
		this.empresa = "";
		this.nia_propio = nia;
		nia++;
	}
	
	public Alumno(int nia, String nombre) {
		this.nombreAlumno = nombre;
		this.nia_propio = nia;
	}

	public int getNia_propio() {
		return nia_propio;
	}

	public void setNia_propio(int nia_propio) {
		this.nia_propio = nia_propio;
	}

	public String getNombre() {
		return nombreAlumno;
	}

	public void setNombre(String nombre) {
		this.nombreAlumno = nombre;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	@Override
	public String toString() {
		return "Alumno [Nia_propio=" + nia_propio + ", Nombre=" + nombreAlumno + ", Empresa=" + empresa + "]" + "\n";
	}

	@Override
	public int hashCode() {
		return Objects.hash(empresa, nia_propio, nombreAlumno);
	}

	// Preguntar a Rocío si se sobre escribe el método, no se sobre carga, el equals que utilizas dentro del equals es distinto al 
	// equals que estas sobreescribiendo? Yo creo que si
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
	
		Alumno other = (Alumno) obj;
		return other.nombreAlumno.equals(this.nombreAlumno);
	}
}
