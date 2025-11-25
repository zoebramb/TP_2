public class NodoEstudiante 
{
    private Estudiante dato;
    private NodoEstudiante siguiente;

    public NodoEstudiante(Estudiante dato)
    {
        this.dato = dato;
        this.siguiente = null;
    }

    //getter y setter
    public Estudiante getDato()
    {
        return dato;
    }
    public void setDato(Estudiante dato)
    {
        this.dato = dato;
    }

    public NodoEstudiante getSiguiente()
    {
        return siguiente;
    }
    public void setSiguiente(NodoEstudiante siguiente)
    {
        this.siguiente = siguiente;
    }
}