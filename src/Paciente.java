import java.time.LocalDate;

public class Paciente {

    private String nombre;
    private int edad;
    private double peso;
    private double presionArterial;       // en KG
    private boolean estable;

    public Paciente() {
    }

    public Paciente(String nombre, int edad, double peso, double presionArterial, boolean estable) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.presionArterial = presionArterial;
        this.estable = estable;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPresionArterial() {
        return presionArterial;
    }

    public void setPresionArterial(double presionArterial) {
        this.presionArterial = presionArterial;
    }

    public boolean isEstable() {
        return estable;
    }

    public void setEstable(boolean estable) {
        this.estable = estable;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", presionArterial=" + presionArterial +
                ", estable=" + estable +
                '}';
    }

    public Void cumplirAños(){
        setEdad(getEdad()+1);
        System.out.println("Cumplio un año");
        return null;
    }

    public int aumentarPeso(double cantidad){
        if (cantidad>0){
            setPeso(getPeso()+cantidad);
            System.out.println("El peso ha sido modificado:");
        }else {
            System.out.println("No se permiten cantidades negativas");
        }
        return aumentarPeso(cantidad);
    }

    public int disminuirPeso(double cantidad){
        if (cantidad>0){
            setPeso(getPeso()-cantidad);
            System.out.println("El peso ha sido modificado:");
        }else {
            System.out.println("No se permiten cantidades negativas");
        }
        return disminuirPeso(cantidad);
    }

    public double aumentarPresion(double valor){
        if (valor>0){
            setPeso(getPresionArterial()+valor);
            System.out.println("La presion ha sido modificada:");
        }else {
            System.out.println("No se permiten cantidades negativas");
        }
        return aumentarPresion(valor);
    }

    public double disminuirPresion(double valor){
        if (valor>0){
            setPeso(getPresionArterial()-valor);
            System.out.println("La presion ha sido modificada:");
        }else {
            System.out.println("No se permiten cantidades negativas");
        }
        return disminuirPresion(valor);
    }

    public boolean empeorarEstado(){
        if (!isEstable()){
            setEstable(false);
            System.out.println("Estado: no estable");
        }else {
            System.out.println("El estado actual es: no estable");
        }
        return empeorarEstado();
    }

    public boolean mejorarEstado(){
        if (!isEstable()){
            setEstable(true);
            System.out.println("Estado: estable");
        }else {
            System.out.println("El estado actual es:estable");
        }
        return mejorarEstado();
    }

    public Void mostrarHistoriaClinica(){
        System.out.println("-------Informacion del Paciente-------");
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: *"+getEdad()+"*");
        System.out.println("Peso: "+getPeso());
        System.out.println("Peso: "+getPeso()+"Kg");
        System.out.println("Estable: "+(isEstable()?"Si":"No"));
        return null;
    }

}
