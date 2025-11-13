package Controlador;

import Modelo.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SessionController {

    private Usuario usuarioActual;
    private final List<Usuario> usuarios;
    private static final String ARCHIVO_USUARIOS = "usuario.ser";

    // El constructor usa el flag booleano de retorno para evitar sobrescribir usuarios
    public SessionController() {
        this.usuarios = new ArrayList<>();

        boolean cargadoExitosamente = cargarUsuarios();

        if (!cargadoExitosamente || usuarios.isEmpty()) {
            usuarios.add(new Usuario("admin", "123", "Administrador"));
            usuarios.add(new Usuario("test", "123", "Jugador Test"));
            guardarUsuarios();
        }
    }

    // ÚNICA VERSIÓN DEL MÉTODO: Retorna boolean para controlar la sobrescritura
    private boolean cargarUsuarios() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_USUARIOS))) {
            List<Usuario> loadedUsers = (List<Usuario>) ois.readObject();
            this.usuarios.clear();
            this.usuarios.addAll(loadedUsers);
            return true; // Éxito en la carga
        } catch (FileNotFoundException e) {
            return false; // El archivo no existe
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false; // Falló la lectura
        }
    }

    public boolean iniciarSesion(String u, String p) {
        for (Usuario user : usuarios) {
            if (user.validarCredenciales(u, p)) {
                this.usuarioActual = user;
                return true;
            }
        }
        return false;
    }

    public void registrarUsuario(String u, String p, String n) {
        if (u == null || u.isBlank() || p == null || p.isBlank() || n == null || n.isBlank()) {
            throw new IllegalArgumentException("Todos los campos son requeridos.");
        }
        if (usuarioExiste(u)) {
            throw new IllegalArgumentException("El nombre de usuario '" + u + "' ya está en uso.");
        }

        Usuario nuevoUsuario = new Usuario(u, p, n);
        this.usuarios.add(nuevoUsuario);
        guardarUsuarios();
    }

    public void eliminarUsuario(Usuario u) {
        if (this.usuarios.remove(u)) {
            guardarUsuarios();
        }
    }

    public void cerrarSesion() { usuarioActual = null; }
    public boolean hayUsuario() { return usuarioActual != null; }
    public Usuario getUsuarioActual() { return usuarioActual; }
    public String getNombreUsuario() { return hayUsuario() ? usuarioActual.getNombre() : ""; }

    private boolean usuarioExiste(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_USUARIOS))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}