package controlador;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Repositorio generico respaldado por {@link ArrayList} para reutilizar
 * operaciones basicas de registro, busqueda, listado, actualizacion y
 * eliminacion sobre cualquier entidad del dominio.
 *
 * @param <T> tipo de entidad administrada por el repositorio
 */
public class RepositorioGenerico<T> {

    private final ArrayList<T> elementos;

    /**
     * Crea un repositorio generico vacio.
     */
    public RepositorioGenerico() {
        this.elementos = new ArrayList<>();
    }

    /**
     * Registra un nuevo elemento en el repositorio.
     *
     * @param elemento entidad a registrar (no puede ser {@code null})
     * @throws IllegalArgumentException si {@code elemento} es {@code null}
     */
    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento a registrar no puede ser nulo.");
        }
        elementos.add(elemento);
    }

    /**
     * Retorna una copia de la lista de todos los elementos registrados
     * para preservar el encapsulamiento interno.
     *
     * @return lista con los elementos almacenados
     */
    public List<T> listarTodos() {
        return new ArrayList<>(elementos);
    }

    /**
     * Busca el primer elemento que cumpla con el criterio indicado.
     *
     * @param criterio predicado de busqueda (no puede ser {@code null})
     * @return el primer elemento coincidente, o {@code null} si no existe
     * @throws IllegalArgumentException si {@code criterio} es {@code null}
     */
    public T buscarUno(Predicate<T> criterio) {
        return buscarEnLista(elementos, criterio);
    }

    /**
     * Busca todos los elementos que cumplan con el criterio indicado.
     *
     * @param criterio predicado de filtrado (no puede ser {@code null})
     * @return lista con los elementos que cumplen el criterio
     * @throws IllegalArgumentException si {@code criterio} es {@code null}
     */
    public List<T> buscarVarios(Predicate<T> criterio) {
        return filtrarLista(elementos, criterio);
    }

    /**
     * Verifica si existe al menos un elemento que cumpla el criterio.
     *
     * @param criterio predicado de verificacion
     * @return {@code true} si existe al menos una coincidencia
     */
    public boolean existe(Predicate<T> criterio) {
        return buscarUno(criterio) != null;
    }

    /**
     * Reemplaza el primer elemento que cumpla el criterio por uno nuevo.
     *
     * @param criterio      predicado para localizar el elemento
     * @param nuevoElemento entidad de reemplazo (no puede ser {@code null})
     * @return {@code true} si se encontro y actualizo el elemento
     * @throws IllegalArgumentException si {@code criterio} o {@code nuevoElemento} son {@code null}
     */
    public boolean actualizar(Predicate<T> criterio, T nuevoElemento) {
        validarCriterio(criterio);
        if (nuevoElemento == null) {
            throw new IllegalArgumentException("El nuevo elemento no puede ser nulo.");
        }
        for (int i = 0; i < elementos.size(); i++) {
            if (criterio.test(elementos.get(i))) {
                elementos.set(i, nuevoElemento);
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina el primer elemento que cumpla el criterio indicado.
     *
     * @param criterio predicado para localizar el elemento a eliminar
     * @return {@code true} si se elimino algun elemento
     * @throws IllegalArgumentException si {@code criterio} es {@code null}
     */
    public boolean eliminar(Predicate<T> criterio) {
        validarCriterio(criterio);
        for (int i = 0; i < elementos.size(); i++) {
            if (criterio.test(elementos.get(i))) {
                elementos.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna la cantidad de elementos registrados.
     *
     * @return numero total de elementos
     */
    public int contar() {
        return elementos.size();
    }

    /**
     * Indica si el repositorio no contiene elementos.
     *
     * @return {@code true} si esta vacio
     */
    public boolean estaVacio() {
        return elementos.isEmpty();
    }

    /**
     * Elimina todos los elementos del repositorio.
     */
    public void limpiar() {
        elementos.clear();
    }

    /**
     * Metodo generico reutilizable para buscar el primer elemento coincidente
     * dentro de cualquier lista.
     *
     * @param <E>      tipo de los elementos de la lista
     * @param origen   lista fuente (no puede ser {@code null})
     * @param criterio predicado de busqueda (no puede ser {@code null})
     * @return el primer elemento coincidente, o {@code null} si no existe
     */
    public static <E> E buscarEnLista(List<E> origen, Predicate<E> criterio) {
        if (origen == null) {
            throw new IllegalArgumentException("La lista origen no puede ser nula.");
        }
        validarCriterio(criterio);
        for (E elemento : origen) {
            if (criterio.test(elemento)) {
                return elemento;
            }
        }
        return null;
    }

    /**
     * Metodo generico reutilizable para filtrar elementos de cualquier lista
     * devolviendo un nuevo {@link ArrayList}.
     *
     * @param <E>      tipo de los elementos de la lista
     * @param origen   lista fuente (no puede ser {@code null})
     * @param criterio predicado de filtrado (no puede ser {@code null})
     * @return nueva lista con los elementos que cumplen el criterio
     */
    public static <E> List<E> filtrarLista(List<E> origen, Predicate<E> criterio) {
        if (origen == null) {
            throw new IllegalArgumentException("La lista origen no puede ser nula.");
        }
        validarCriterio(criterio);
        ArrayList<E> resultado = new ArrayList<>();
        for (E elemento : origen) {
            if (criterio.test(elemento)) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }

    private static <E> void validarCriterio(Predicate<E> criterio) {
        if (criterio == null) {
            throw new IllegalArgumentException("El criterio de busqueda no puede ser nulo.");
        }
    }
}
