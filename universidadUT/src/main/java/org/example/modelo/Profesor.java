package org.example.modelo;

public class Profesor extends PersonaUT implements Ensenador, Evaluador {

    private int numExpediente;
    private String puesto;
    private double sueldo;

    public Profesor() {
    }

    public Profesor(int numExpediente, String nombre, String curp, String puesto, double sueldo) {
        super(nombre, curp);
        setNumExpediente(numExpediente);
        setPuesto(puesto);
        setSueldo(sueldo);
    }

    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        if (numExpediente > 2000000000 && numExpediente < 2140000000) {
            this.numExpediente = numExpediente;
        } else {
            System.out.println("Número de expediente no válido");
        }
    }

    public String getPuesto() {
        return puesto.toUpperCase();
    }

    public void setPuesto(String puesto) {
        if (puesto == null || puesto.isBlank()) {
            System.out.println("El puesto es requerido.");
        } else {
            this.puesto = puesto;
        }
    }

    public double getSueldo() {
        String sueldoFormato = String.format("%.2f", this.sueldo);
        return Double.parseDouble(sueldoFormato);
    }

    public void setSueldo(double sueldo) {
        if (sueldo > 0) {
            this.sueldo = sueldo;
        } else {
            System.out.println("El sueldo debe ser mayor que 0.");
        }
    }
    @Override
    public String mostrarTipoPersona(){
        return "-----PROFESOR-------";
    }

    @Override
    public String toString(){

        return mostrarTipoPersona()+"\n"+
                "Número de expediente: "+getNumExpediente()+"\n"+
                super.toString()+
                "Puesto: "+getPuesto()+"\n"+
                "Sueldo: "+getSueldo()+"\n"+
                "----------------------------------";
    }

    @Override
    public String ensenar() {
        return "El profesor está enseñando.";
    }

    @Override
    public String evaluar() {
        return "El profesor está evaluando.";
    }
}