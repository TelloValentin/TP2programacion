import java.util.Comparator;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Universidad universidad = new Universidad();
        Universidad universidadLocal = universidad;

        Profesor p1 = new Profesor("Lopez", "Mariana");
        Profesor p2 = new Profesor("Alvarez", "Carlos");

        p1.agregarMateriaAsignada(new Materia("Programacion", 0));
        p2.agregarMateriaAsignada(new Materia("Matematica", 0));

        universidadLocal.agregarProfesorOrdenado(p1);
        universidadLocal.agregarProfesorOrdenado(p2);

        Estudiante e1 = new Estudiante("Martinez", "Ana");
        e1.agregarMateria(new Materia("Programacion", 8.5));
        e1.agregarMateria(new Materia("Matematica", 7.0));

        Estudiante e2 = new Estudiante("Garcia", "Luis");
        e2.agregarMateria(new Materia("Programacion", 9.0));
        e2.agregarMateria(new Materia("Matematica", 6.5));

        Estudiante e3 = new Estudiante("Lopez", "Sofia");
        e3.agregarMateria(new Materia("Programacion", 7.5));
        e3.agregarMateria(new Materia("Matematica", 8.0));

        universidadLocal.agregarEstudianteOrdenado(e1);
        universidadLocal.agregarEstudianteOrdenado(e2);
        universidadLocal.agregarEstudianteOrdenado(e3);

        ListaEnlazada<Estudiante> listaEstudiantes = universidadLocal.getEstudiantes();
        Nodo<Estudiante> actual = listaEstudiantes.getPrimero();
        while (actual != null) {
            Estudiante est = actual.dato;
            double promedio = est.calcularPromedio();
            System.out.println(est + " -> promedio: " + promedio);
            actual = actual.siguiente;
        }

        String apellidoBuscado = "Martinez";
        Estudiante encontrado = universidadLocal.buscarEstudiantePorApellidoBinary(apellidoBuscado);
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado);
        } else {
            System.out.println("No se encontro estudiante con apellido " + apellidoBuscado);
        }
    }
}

class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    Nodo(T dato) {
        this.dato = dato;
    }
}

class ListaEnlazada<T> {
    private Nodo<T> primero;
    private int tamaño = 0;

    public Nodo<T> getPrimero() {
        return primero;
    }

    public int tamaño() {
        return tamaño;
    }

    public int size() {
        return tamaño;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo<T> actual = primero;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public void agregarEnPosicion(int indice, T dato) {
        if (indice <= 0) {
            Nodo<T> nuevo = new Nodo<>(dato);
            nuevo.siguiente = primero;
            primero = nuevo;
            tamaño++;
            return;
        }
        if (indice >= tamaño) {
            agregar(dato);
            return;
        }
        Nodo<T> actual = primero;
        for (int i = 0; i < indice - 1; i++) {
            actual = actual.siguiente;
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tamaño++;
    }

    public void agregarOrdenado(T dato, Comparator<T> cmp) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (primero == null) {
            primero = nuevo;
            tamaño++;
            return;
        }
        if (cmp.compare(dato, primero.dato) <= 0) {
            nuevo.siguiente = primero;
            primero = nuevo;
            tamaño++;
            return;
        }
        Nodo<T> actual = primero;
        while (actual.siguiente != null && cmp.compare(dato, actual.siguiente.dato) > 0) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tamaño++;
    }

    public Object[] convertirAArray() {
        Object[] array = new Object[tamaño];
        Nodo<T> actual = primero;
        int i = 0;
        while (actual != null) {
            array[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return array;
    }

    public static <E> ListaEnlazada<E> convertirArrayALista(E[] array) {
        ListaEnlazada<E> nueva = new ListaEnlazada<>();
        for (E e : array) {
            nueva.agregar(e);
        }
        return nueva;
    }
}

class Materia {
    private String nombre;
    private double nota;

    Materia(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}

class Estudiante {
    String apellido;
    String nombre;
    ListaEnlazada<Materia> materias;

    Estudiante(String apellido, String nombre) {
        this.apellido = apellido;
        this.nombre = nombre;
        this.materias = new ListaEnlazada<>();
    }

    public void agregarMateria(Materia m) {
        materias.agregar(m);
    }

    public double calcularPromedioRecursivo(Nodo<Materia> actual, int contador, double suma) {
        if (actual == null) {
            return contador == 0 ? 0 : suma / contador;
        }
        Materia materia = actual.dato;
        return calcularPromedioRecursivo(actual.siguiente, contador + 1, suma + materia.getNota());
    }

    public double calcularPromedio() {
        return calcularPromedioRecursivo(materias.getPrimero(), 0, 0.0);
    }

    @Override
    public String toString() {
        return apellido + ", " + nombre;
    }
}

class Profesor {
    String apellido;
    String nombre;
    ListaEnlazada<Materia> materiasAsignadas;

    Profesor(String apellido, String nombre) {
        this.apellido = apellido;
        this.nombre = nombre;
        this.materiasAsignadas = new ListaEnlazada<>();
    }

    public void agregarMateriaAsignada(Materia m) {
        materiasAsignadas.agregar(m);
    }

    @Override
    public String toString() {
        return apellido + ", " + nombre;
    }
}

class Universidad {
    private ListaEnlazada<Estudiante> estudiantes;
    private ListaEnlazada<Profesor> profesores;

    Universidad() {
        estudiantes = new ListaEnlazada<>();
        profesores = new ListaEnlazada<>();
    }

    public ListaEnlazada<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public ListaEnlazada<Profesor> getProfesores() {
        return profesores;
    }

    public void agregarEstudianteOrdenado(Estudiante e) {
        estudiantes.agregarOrdenado(e, new Comparator<Estudiante>() {
            @Override
            public int compare(Estudiante o1, Estudiante o2) {
                return o1.apellido.compareToIgnoreCase(o2.apellido);
            }
        });
    }

    public void agregarProfesorOrdenado(Profesor p) {
        profesores.agregarOrdenado(p, new Comparator<Profesor>() {
            @Override
            public int compare(Profesor o1, Profesor o2) {
                return o1.apellido.compareToIgnoreCase(o2.apellido);
            }
        });
    }

    public Estudiante buscarEstudiantePorApellidoBinary(String apellido) {
        Object[] array = estudiantes.convertirAArray();
        Estudiante[] arr = Arrays.copyOf(array, array.length, Estudiante[].class);
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].apellido.compareToIgnoreCase(apellido);
            if (cmp == 0) return arr[mid];
            if (cmp < 0) low = mid + 1; else high = mid - 1;
        }
        return null;
    }
}