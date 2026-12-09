/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = "";
        do {
            informe = String.format("%s\n%d",informe,contador);
            suma= suma + contador;
        
            contador = contador + 1;
        } while (contador <= 10); 
        System.out.printf("%s\nLa suma es %d\n", informe, suma);
    }

}
/*
31. Se guarda el valor previo de informe + el valor de contador
1
2
3
4
5
6
7
8
9
10
La suma es 55
32. Se sobreescribe informe sin tomar en cuenta los valores previos
10
La suma es 55
*/
