package entornos.prueba;

public class DAM extends Alumno{
	private boolean basesDatos;
	private boolean movil;
	private boolean escritorio;
	
	public DAM(String n) {
		super(n);
		// TODO Auto-generated constructor stub
		this.basesDatos = false;
		this.escritorio = false;
		this.movil = false;
	}
	// Para cambiar de Daw a Dam
	public DAM(Alumno a) {
		super(a.nia_propio, a.nombreAlumno);
		this.basesDatos = false;
		this.escritorio = false;
		this.movil = false;
	}

	public boolean isBbdd() {
		return basesDatos;
	}

	public void setBbdd(boolean bbdd) {
		this.basesDatos = bbdd;
	}

	public boolean isMovil() {
		return movil;
	}

	public void setMovil(boolean movil) {
		this.movil = movil;
	}

	public boolean isEscritorio() {
		return escritorio;
	}

	public void setEscritorio(boolean escritorio) {
		this.escritorio = escritorio;
	}

	@Override
	public String toString() {
		return "Dam - " + super.nombreAlumno + "[bbdd=" + basesDatos + ", movil=" + movil + ", escritorio=" + escritorio + "]" + "\n";
	}
}
