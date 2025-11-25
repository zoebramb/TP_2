public class Profesor extends Persona implements MiembroUniversidad
{
    private String especialidad;
    private int añosExperiencia;
    private NodoMateriaAsignada cabezaMateriaAsignada;

    public Profesor(String nombre, String apellido, int edad, String documento, String especialidad, int añosExperiencia) 
    {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.cabezaMateriaAsignada = null;
    }
    // Getters y Setters
    public String getEspecialidad() 
    {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) 
    {
        this.especialidad = especialidad;
    }
    public int getAñosExperiencia() 
    {
        return añosExperiencia;
    }  
    public void setAñosExperiencia(int añosExperiencia) 
    {
        this.añosExperiencia = añosExperiencia;
    }
    public NodoMateriaAsignada getCabezaMateriaAsignada() 
    {
        return cabezaMateriaAsignada;
    }
    public void setCabezaMateriaAsignada(NodoMateriaAsignada cabezaMateriaAsignada) 
    {
        this.cabezaMateriaAsignada = cabezaMateriaAsignada;
    }
    
    //Método para asignar materias
    public void asignarMateria(Materia materia) 
    {
        NodoMateriaAsignada nuevoNodo = new NodoMateriaAsignada(materia);
        nuevoNodo.setSiguiente(this.cabezaMateriaAsignada);
        this.cabezaMateriaAsignada = nuevoNodo;
    }

    public String toString()
    {
        return "Profesor: " + getNombre() + " " + getApellido() + ", Especialidad: " + especialidad + ", Años de Experiencia: " + añosExperiencia;
    }

    //Para implementar la interfaz
    public String obtenerRol()
    {
        return "Profesor";
    }
    public String obtenerInformacionCompleta()
    {
        return this.toString();
    }


}