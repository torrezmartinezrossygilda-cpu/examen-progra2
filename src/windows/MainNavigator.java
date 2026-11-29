
package windows;

public class MainNavigator {

    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // El operador == compara referencias, no el contenido de las cadenas.
        // equals() permite comprobar si los textos tienen el mismo valor.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}

