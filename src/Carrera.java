public class Carrera {
    private String nombre;
    private NodoEstudiante cabezaEstudiantes;
    private int cantidadEstudiantes;

    // Constructor con parámetros
    public Carrera(String nombre) {
        this.nombre = nombre;
        this.cabezaEstudiantes = null;
        this.cantidadEstudiantes = 0;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEstudiante(Estudiante estudiante) 
    {
        NodoEstudiante nuevoNodo = new NodoEstudiante(estudiante);//crear el nodo
        nuevoNodo.setSiguiente(this.cabezaEstudiantes);// lo engancha al que era la cabeza
        nuevoNodo = this.cabezaEstudiantes; // pasa a ser la cabeza
        this.cantidadEstudiantes++;
    }
    public void listarEstudiantes() 
    {
        NodoEstudiante actual = this.cabezaEstudiantes;
        while(actual != null)
        {
            System.out.println("---Estudiantes---");
            System.out.println(actual.getDato().getNombre());
        } 
    }
    public void buscarEstudiante(String nombreBuscado) 
    {
        NodoEstudiante actual = this.cabezaEstudiantes;
        while(actual != null)
        {
            if(actual.getDato().getNombre() == nombreBuscado)
            {
                System.out.println("Estudiante encontrado: "+ actual.getDato());
            }
        }
    }   

    public String toString() 
    {
        return "Carrera: " + nombre + ", Cantidad de Estudiantes: " + cantidadEstudiantes;
    }
}
