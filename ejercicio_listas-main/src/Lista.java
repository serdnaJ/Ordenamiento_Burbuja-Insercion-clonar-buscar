import java.util.ArrayList;

public class Lista {
    private ArrayList<Envio> envios;

    public Lista(){
        envios=new ArrayList<>();
    }

    public boolean agregar(Envio envio){
        if(envios.isEmpty()){//primer elemento
            envios.add(envio);
            return true;
        }else{//desde el segundo elemento
            if(envio.getCodigo()>envios.getLast().getCodigo()){
                envios.add(envio);
                return true;
            }
            return false;//repetido o es menor
        }
    }

    public int buscarCodigoBinario(int codigo){
        if(codigo<envios.getFirst().getCodigo() ||
        codigo>envios.getLast().getCodigo())
            return -1;//no existe

        int inf=0;
        int sup=envios.size()-1;
        int centro;

        while(inf<=sup){
            centro=(inf+sup)/2;
            if(codigo==envios.get(centro).getCodigo()){
                return centro;//indice en el que se encuentra
            }else if(codigo<envios.get(centro).getCodigo()){
                sup=centro-1; //izquierdo
            }else{
                inf=centro+1; //derecho
            }
        }
        return -1;//No se encontro
    }

    public Envio getValor(int indice) throws Exception {
        if(indice<0 || indice>=envios.size())
            throw new Exception("indice fuera de rango");
        return envios.get(indice);
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        for(Envio envio:envios){
            sb.append(envio.toString());
        }
        return sb.toString().length()!=0?sb.toString():"No hay elementos";
    }

    /*
    public void ordenar(){  // algoritmo burbuja
        Envio aux=new Envio(); // plato vacio que usas luego
        int n=envios.size(); // El total de la lista en n
        for(int i=0;i<n-1;i++){ // el numero de iteraciones que vamos a repetir
            for(int j=0;j<n-1-i;j++){ // comparar cada pareja de izq y derecha
                if(envios.get(j).getPeso()>envios.get(j+1).getPeso()){ // "Si el peso del envío de la izquierda es MAYOR que el peso del envío de la derecha... ¡los cambiamos de lugar!"
                    aux=envios.get(j+1); // le pone al plato el de la derecha
                    envios.set(j+1,envios.get(j)); // le cambia el valor de la izquierda por la derecha
                    envios.set(j,aux); // lo que estaba en el plato lo ponemos a la izq
                }
            }
        }
    }
     */

    public void ordenar(){  // Ordenamiento por Inserción
        Envio aux= new Envio();  /*Tu plato temporal (la mano derecha que sostiene la carta que vas a acomodar).*/
        int j; //El índice que usaremos para retroceder y revisar los elementos de la izquierda.
        for (int p=1;p<envios.size();p++){ //Empezamos en la posición 1 (el segundo envío) porque asumimos que el envío en la posición 0 ya está bien ahí solo. El bucle avanza hacia adelante seleccionando cuál es el siguiente envío a acomodar.
            j=p-1; //Inicializamos j justo en la posición de la izquierda del envío que vamos a mover.
            aux=envios.get(p); //aux = envios.get(p);:

            while (j>=0 && aux.getPeso()<envios.get(j).getPeso()){ //Mientras no me salga del inicio de la lista (j >= 0) Y el peso del envío que tengo guardado en aux sea MENOR que el envío que está a su izquierda..."
                envios.set(j+1,envios.get(j)); //Copiamos el envío de la izquierda (j) una posición hacia la derecha (j + 1). Lo arrastramos para hacer espacio.
                j--; //Restamos 1 a j para retroceder otra posición a la izquierda y seguir comparando
            }
            envios.set(j+1,aux); //Cuando el peso de aux ya no sea menor, o cuando lleguemos al principio de la lista (j = -1), el bucle while se rompe. El espacio vacío real quedó en j + 1, así que ahí metemos finalmente nuestro envío aux.
        }
    }
     /* Para evitar destruir el orden original de tus datos
     // (por ejemplo, si quieres mostrar los datos ordenados
     // en una ventana de Swing, pero mantenerlos intactos en la base de datos),
     // necesitas clonarla. */
    public Lista clonar(){
        Lista aux=new Lista();
        aux.envios=(ArrayList<Envio>) envios.clone();
        return aux;
    }
}
