/*
 * Proyecto: Implementación de Lista Doblemente Enlazada con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una Lista Doblemente Enlazada utilizando un arreglo estático.
 */
package pkg23630159_19;

import java.util.*;

public class Main {

    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);
    static Herramienta[] herramientas = new Herramienta[4];
    static int Contador = 0;

    public static int Buscar(String N) {
        for (int i = 0; i < Contador; i++) {
            if (herramientas[i].getNombre().equals(N)) {
                return i;
            }
        }
        return -1;
    }

    public static void Insertar(Herramienta x) {
        if (Contador >= herramientas.length) {
            System.out.println("Lista Llena");
        } else {
            if (Contador == 0) {
                herramientas[Contador] = x;
                Contador++;
            } else {
                System.out.println("Elemento de referencia:");
                String N = cad.nextLine();
                int Indice = Buscar(N);

                if (Indice == -1) {
                    System.out.println("No se encuentra el elemento de referencia");
                } else {
                    System.out.println("[1] Insertar por la izquierda [2] Insertar por la derecha");
                    int Opcion = num.nextInt();
                    if (Opcion == 1) {
                        for (int i = Contador; i > Indice; i--) {
                            herramientas[i] = herramientas[i - 1];
                        }
                        herramientas[Indice] = x;
                    } else if (Opcion == 2) {
                        for (int i = Contador; i > Indice + 1; i--) {
                            herramientas[i] = herramientas[i - 1];
                        }
                        herramientas[Indice + 1] = x;
                    }
                    Contador++;
                }
            }
        }
    }

    public static void Eliminar() {
        if (Contador == 0) {
            System.out.println("Lista Vacia");
        } else if (Contador == 1) {
            herramientas[0] = null;
            Contador--;
            System.out.println("Elemento eliminado");
        } else {
            System.out.println("Ingrese el nombre de referencia");
            String referencia = cad.nextLine();
            int Indice = Buscar(referencia);
            if (Indice == -1) {
                System.out.println("Elemento de referencia no encontrado");
            } else {
                System.out.println("[1] Eliminar el elemento a la izquierda [2] Eliminar el elemento a la derecha");
                int Opcion = num.nextInt();
                if (Opcion == 1) {
                    if (Indice == 0) {
                        System.out.println("Esta vacio por la izquierda");
                    } else {
                        for (int i = Indice - 1; i < Contador - 1; i++) {
                            herramientas[i] = herramientas[i + 1];
                        }
                        herramientas[Contador - 1] = null;
                        Contador--;
                        System.out.println("Elemento a la izquierda eliminado");
                    }
                } else if (Opcion == 2) {
                    if (Indice == Contador - 1) {
                        System.out.println("Esta acio por la derecha");
                    } else {
                        for (int i = Indice + 1; i < Contador - 1; i++) {
                            herramientas[i] = herramientas[i + 1];
                        }
                        herramientas[Contador - 1] = null;
                        Contador--;
                        System.out.println("Elemento a la derecha eliminado");
                    }
                }
            }
        }
    }

    public static void Recorrer() {
        if (Contador == 0) {
            System.out.println("Lista Vacia");
        } else {
            System.out.println("[1] Recorrer desde el inicio [2] Recorrer desde el final");
            int Opcion = num.nextInt();
            System.out.println("codigo \tNombre \tExis. \tPrecio \tEspec ");
            if (Opcion == 1) {
                for (int i = 0; i < Contador; i++) {
                    System.out.print(herramientas[i].getCodigo() + "\t");
                    System.out.print(herramientas[i].getNombre() + "\t");
                    System.out.print(herramientas[i].getExistencia() + "\t");
                    System.out.print(herramientas[i].getPrecio() + "\t");
                    System.out.println(herramientas[i].getEspecificacion() + "\t");
                }
            } else if (Opcion == 2) {
                for (int i = Contador - 1; i >= 0; i--) {
                    System.out.print(herramientas[i].getCodigo() + "\t");
                    System.out.print(herramientas[i].getNombre() + "\t");
                    System.out.print(herramientas[i].getExistencia() + "\t");
                    System.out.print(herramientas[i].getPrecio() + "\t");
                    System.out.println(herramientas[i].getEspecificacion() + "\t");
                }
            }
        }
    }

    public static void main(String[] args) {
        int op = 0;
        while (op != 4) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Recorrer");
            System.out.println("4. Terminar");
            op = num.nextInt();
            num.nextLine();
            switch (op) {
                case 1:
                    System.out.println("Insertar");
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(num.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(cad.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(num.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(num.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(cad.nextLine());
                    Insertar(x);
                    break;
                case 2:
                    Eliminar();
                    break;
                case 3:
                    System.out.println("Recorrer");
                    Recorrer();
                    break;
                case 4:
                    System.out.println("Terminar");
                    break;
            }
        }
    }
}
