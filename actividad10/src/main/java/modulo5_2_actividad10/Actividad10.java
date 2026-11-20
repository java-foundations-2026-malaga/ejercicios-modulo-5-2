package modulo5_2_actividad10;

public class Actividad10 {
    public static void main(String[] args) {
        int numberOfGoals = 3;
        // TODO: usa el operador ternario.
        //Imprime I scored N goal si numberOfGoals es 1 y I scored N goals en cualquier otro caso. 
        //Elige entre singular y plural con el operador ternario ?:, sin usar if.
         
        System.out.println(numberOfGoals == 1 ? "I scored "+numberOfGoals+" goal": "I scored "+numberOfGoals+" goals");
    }
}
