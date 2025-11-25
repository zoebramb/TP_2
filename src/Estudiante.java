public class Estudiante extends Persona implements MiembroUniversidad
{
    private String carrera;
    private float promedio;
    //private Materia[] materias; ya no es mas array
    private NodoMateria cabezaMateria;
    private int cantidadMaterias;

    public Estudiante(String nombre,String apellido,int edad,String carrera,float promedio, String documento)
    {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.cabezaMateria = null; 
        this.cantidadMaterias = 0; 
    }
    //getter y setter de carrera
    public String getCarrera()
    {
        return carrera;
    }
    public void setCarrera(String carrera)
    {
        this.carrera = carrera;
    }
    //getter y setter de promedio
    public float getPromedio()
    {
        return promedio;
    }
    public void setPromedio(float promedio)
    {
        // aceptar valores entre 0 y 10 (inclusive)
        if(promedio >= 0 && promedio <= 10)
        {
            this.promedio = promedio;
        }
        else
        {
            System.out.println("El promedio debe estar entre 0 y 10");
        }
    }
    public NodoMateria getCabezaMateria()
    {
        return cabezaMateria;
    }
    public void setCabezaMateria(NodoMateria cabezaMateria)
    {
        this.cabezaMateria = cabezaMateria;
    }

    //método para agregar materias
    public void agregarMateria(Materia materia)
    {
        NodoMateria nuevoNodo = new NodoMateria(materia);//crear el nodo}
        nuevoNodo.setSiguiente(this.cabezaMateria);//enganchar el nodo
        this.cabezaMateria = nuevoNodo;
        this.cantidadMaterias++;
    }

    //Metodo para mostrar las materias
    public void mostrarMaterias()
    {
        NodoMateria actual = this.cabezaMateria;
        while (actual != null) 
        {
            System.out.println("--- Materias ---");    
            System.out.println(actual.getDato().getNombre());
            actual = actual.getSiguiente();
        }
    }
    public String toString()
    {
        return "Estudiante: " + getNombre() + " " + getApellido() + ", Carrera: " + carrera + ", Promedio: " + promedio;
    }

    //para implementar la interfaz
    public String obtenerRol()
    {
        return "Estudiante";
    }

    public String obtenerInformacionCompleta()
    {
        return this.toString();
    }

    //Implementacion de funciones recursivas vs iterativas

    public double calcularPromedioRecursivo(NodoMateria actual)
    {
        //caso base, cuando llegue al ultimo termina
        if (actual == null)
        {
            return 0;//hace la vuelta
        }

        //paso recursivo 
        //llama al siguiente nodo
        double paso = calcularPromedioRecursivo(actual.getSiguiente());

        //va sumando
        double suma = actual.getDato().getCalificacion() + paso;

        if (actual == this.cabezaMateria)// cuando ya esta en el primer nodo de vuelta, devuelve el promedio
        {
            return suma/ this.cantidadMaterias;
        }

        return suma;// si no estoy en el indice 0 devuelvo la suma para que siga sumando
    }

    public double calcularPromedioIterativo()
    {
        if(this.cantidadMaterias == 0 || cabezaMateria == null) return 0; // para evitar un dividir por 0

        double suma = 0;
        NodoMateria actual = this.cabezaMateria; //empezamor en la cabeza
        while (actual != null) 
        {
            suma += actual.getDato().getCalificacion();
            actual = actual.getSiguiente();// llamar al siguiente!!!    
        }

        double promedio = suma/this.cantidadMaterias;
        return promedio;
    }
}