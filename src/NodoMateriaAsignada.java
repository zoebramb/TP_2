public class NodoMateriaAsignada 
{
    private Materia dato;
    private NodoMateriaAsignada siguiente;

    public NodoMateriaAsignada(Materia dato)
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

    public NodoMateriaAsignada getSiguiente()
    {
        return siguiente;
    }
    public void setSiguiente(NodoMateriaAsignada siguiente)
    {
        this.siguiente = siguiente;
    }

}
