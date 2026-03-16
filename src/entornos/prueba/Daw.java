package entornos.prueba;

public class Daw extends Alumno{
	private boolean front;
	private boolean back;
	private boolean fullStack;
	
	public Daw(String n) {
		super(n);
		// TODO Auto-generated constructor stub
		this.back = false;
		this.front = false;
		this.fullStack = false;
	}
	
	// Para cambiar de Dam a Daw
	public Daw(Alumno a) {
		super(a.nia_propio, a.nombreAlumno);
		// TODO Auto-generated constructor stub
		this.back = false;
		this.front = false;
		this.fullStack = false;
	}

	@Override
	public String toString() {
		return "Daw - " + super.nombreAlumno + "[front=" + front + ", back=" + back + ", fullStack=" + fullStack + "]"+ "\n";
	}

	public boolean isFront() {
		return front;
	}

	public void setFront(boolean front) {
		this.front = front;
	}

	public boolean isBack() {
		return back;
	}

	public void setBack(boolean back) {
		this.back = back;
	}

	public boolean isFullStack() {
		return fullStack;
	}

	public void setFullStack(boolean fullStack) {
		this.fullStack = fullStack;
	}
}
