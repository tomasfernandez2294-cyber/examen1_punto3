/*3.- Realizar una clase que represente una tabla de posiciones. Agregue tres métodos que considere útiles para su manejo. Considere además una estructura anexa/adicional que permita ordenar la tabla una vez que se hayan hecho todas las modificaciones que considera deben hacerse con los métodos que ha definido.
Considere esta tabla de base para resolver la consigna.
 */
public class ejercicio3 {
    
    public static class tabla{
        String equipo;
        int pj;
        int pg;
        int pp;
        int dif;
        int puntos;

        //constructor
        tabla(String equipo,int pj, int pg, int pp, int dif,int puntos){
            this.equipo=equipo;
            this.pj=pj;
            this.pg=pg;
            this.pp=pp;
            this.dif=dif;
            this.puntos=puntos;
        }

        //metodo para mostrar
        void mostrar(){
            System.out.println("Equipo: "+equipo+"| Partidos jugados: "+pj+"| Partidos ganados: "+pg+"| Partidos perdidos: "+pp+"| Diferencia de puntos: "+dif+"| Puntos totales: "+puntos);
            /*System.out.println("Partidos jugados: "+pj);
            System.out.println("Partidos ganados: "+pg);
            System.out.println("Partidos perdidos: "+pp);
            System.out.println("Diferencia de puntos: "+dif);
            System.out.println("Puntos totales: "+puntos);*/
        }

        //deberia crear un metodo para que me calcule la diferencia y los puntos

        //otro metodo que ordene quien tiene mas puntos
        int burbuja(tabla[] club,int vuelta){
            if(vuelta>=2)//si da dos vueltas sin cambios se termino de ordenar
                return 0;
                boolean bandera=false;
            //toma el ultimo valor y lo compare con el anterior
            for(int i=0;i<=club.length-1;i++){//llega hasta el ante-ultimo
                    if(club[i].puntos<club[i].puntos){
                        tabla aux=club[i];
                        club[i]=club[i+1];
                        club[i+1]=aux;
                        bandera=true;//si se produce un cambio 
                    }
            }
            if (bandera) {
                return burbuja(club, 0);//si es verdadero recursividad y el contador a 0
            }else{
                return burbuja(club, vuelta+1);//si no se produjo cambios le sumo 1
            }
        }
    }
    public static void main(String[] args) {
        tabla[] club = new tabla[7];
        club[0]= new tabla("Racing", 10, 10, 0, 0, 30);
        club[1]= new tabla("Anastasia", 0, 0, 0, 0, 0);
        club[2]= new tabla("Nacional", 0, 0, 0, 0, 0);
        club[3]= new tabla("Pacaembu", 0, 0, 0, 0, 0);
        club[4]=new tabla("Praga", 0, 0, 0, 0, 0);
        club[5]=new tabla("Caju", 0, 0, 0, 0, 0);
        club[6]= new tabla("Independiente", 0, 0, 0, 0, 0);
        //muestro la tabla
        System.out.println("Equipo | pj | pg | pp | dif | puntos");
        for(int i=0;i<=club.length;i++){
            club[i].mostrar();
        }

    }
}
