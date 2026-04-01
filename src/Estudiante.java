import java.util.Scanner;

public class Estudiante {
    private String nombre;
    private String paralelo;
    private String cedula;
    private int edad;
    //MATEMATICA,NATURALES,SOCIALES,QUIMICA
    private float[] notas=new float[4];

    public void ingresarDatos(){
        Scanner teclado=new Scanner(System.in);

        System.out.println("ingrese el nombre: ");
        nombre=teclado.nextLine();
        System.out.println("ingrese el paralelo: ");
        paralelo=teclado.nextLine();
        System.out.println("ingrese el cedula: ");
        cedula=teclado.nextLine();
        System.out.println("ingrese la edad: ");
        edad=teclado.nextInt();
        ingresarNotas();
    }


    public void ingresarNotas(){
            Scanner teclado=new Scanner(System.in);
        for(int i=0; i<notas.length; i++){
            System.out.println("ingrese las notas de la materia"+(i+1));
            notas[i]=teclado.nextFloat();

        }
    }
    public void mostrarDatos(){
        System.out.println("nombre" +nombre);
        System.out.println("Paralelo"+paralelo);
        System.out.println("Cedula"+cedula);
        System.out.println("Edad"+edad);
        for(int i=0;i<notas.length;i++){
            System.out.println("Materia "+(i+1)+ "nota"+notas[i]);
        }
        System.out.println("promedio"+promedio());
    }

    public float promedio(){
        float acum=0;
        for(int i=0;i<notas.length;i++){
            acum=acum+notas[i];

        }
        return acum/notas.length;
    }
}


