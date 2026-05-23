import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Alumno> listaAlumnos = new ArrayList<>();

        Alumno alumno1 = new Alumno("Juan", 5);
        Alumno alumno2 = new Alumno("Maria", 6);
        Alumno alumno3 = new Alumno("Jose", 2);

        listaAlumnos.add(alumno1);
        listaAlumnos.add(alumno2);
        listaAlumnos.add(alumno3);

        System.out.println(listaAlumnos);

        System.out.println("Nombre en el índice 3: " + listaAlumnos.get(2).getNombre());

        //  Remover a María
        listaAlumnos.remove(1);

        System.out.println("Alumno eliminado del indice 2. \n" + listaAlumnos);

        System.out.println(listaAlumnos);

        //Cambiamos el anombre del alumno Juan, a Juan Manuel
        listaAlumnos.get(0).setNombre("Juan Manuel");

        System.out.println("El alumno modificado cambio a: " + listaAlumnos.get(0).getNombre());

        //  Sustituimos por completo al alumno Juan Manuel por José
        alumno1.setNombre("Oscar");
        listaAlumnos.set(0, alumno1);

        System.out.println("El nombre del alumno 1 cambió a Oscar");

        System.out.println("El tamaño de la lista es: " + listaAlumnos.size());

        System.out.println(listaAlumnos);

        for (int i = 0; i < listaAlumnos.size(); i++) {
            System.out.println("El alumno en el índice " + i + " es: " + listaAlumnos.get(i));
        }

        for (Alumno alumnoo: listaAlumnos){
            System.out.println(" " + alumnoo.getNombre());
        }

        for (int j = 1; j <= 10; j++){
            System.out.println("Secuencia de números: " + j);
        }


    }
}