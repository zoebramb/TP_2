public class NodoMateria 
{
    private Materia dato;
    private NodoMateria siguiente;    

    public NodoMateria(Materia dato)
    {
        this.dato = dato;
        this.siguiente = null;
    }

    public Materia getDato()
    {
        return dato;
    }
    public void setDato(Materia dato)
    {
        this.dato = dato;
    }

    public NodoMateria getSiguiente()
    {
        return siguiente;
    }
    public void setSiguiente(NodoMateria siguiente)
    {
        this.siguiente = siguiente;
    }
}
