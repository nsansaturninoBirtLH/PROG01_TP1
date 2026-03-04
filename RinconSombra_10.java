/******************************************************************************************************************
 * 
 * Nombre: XXX 
 * Fecha: XX/XX/XXXX 
 * Modulo: Programacion. 
 * UD: UD1 Estructura de un programa informático 
 * Tarea: Tarea Evaluacion 01. Realiza un programa en Java.
 * 
 * Descripcion del programa: visualiza por consola una canción acumulativa
 *
 * Enlace autoevaluacion:
 * 
 *******************************************************************************************************************/


public class RinconSombra_10 {

	//Metodo principal main: Utiliza 5 metodos para estructurar el programa por estrofas
   public static void main(String[] args) {
      estrofa1(); //Llamada al metodo estrofa1()
      estrofa2(); //Llamada al metodo estrofa2()
      estrofa3(); //Llamada al metodo estrofa3()
      estrofa4(); //Llamada al metodo estrofa4()
      estrofa5(); //Llamada al metodo estrofa5()
   }
	
	/*Creamos los metodos para cada una de las estrofas.
	 *Cada estrofa incluye las lineas que no se repiten mas un metodo para las 
	  lineas que se van a repetir en las estrofas siguientes 
	 */
	
	//Estrofa 1
   public static void estrofa1(){
      System.out.println("Se encontraba el sauce en su rincón,");
      System.out.println("Vino el roble y le hizo sombra,");
      estrofaFinal();
   }
	
	//Estrofa 2
   public static void estrofa2() {
      System.out.println("Se encontraba el roble en su rincón,");
      System.out.println("Vino el abedul y le hizo sombra,");
      estribillo2();
   }
	
	//Estrofa 3
   public static void estrofa3() {
      System.out.println("Se encontraba el abedul en su rincón,");
      System.out.println("Vino el pino y le hizo sombra,");
      estribillo3();
   }
	
	//Estrofa 4
   public static void estrofa4(){
      System.out.println("Se encontraba el pino en su rincón,");
      System.out.println("Vino el cedro y le hizo sombra,");
      estribillo4();
   }
	
	//Estrofa 5
   public static void estrofa5() {
      System.out.println("Se encontraba el cedro en su rincón,");
      System.out.println("Vino el haya y le hizo sombra,");
      estribillo5();
   }
	
	
	//Creamos los metodos con todas las lineas que se van a repetir
	
	//Estribillo 2
	/*Incluyen la linea nueva que sa va a repetir en las siguientes estrofas mas 
	  la llamada al metodo estrofaFinal() para que escriba la estrofa final
	 */
   public static void estribillo2() {
      System.out.println("Sombreo el abedul al roble,");
      estrofaFinal();
   }
	
	//Estribillo 3
	/*Incluyen la linea nueva que sa va a repetir en las siguientes estrofas mas la
	  llamada al metodo estribillo2() para que escriba la/s linea/s mas el final  
	*/
   public static void estribillo3() {
      System.out.println("Sombreo el pino al abedul,");
      estribillo2();
   }
	
	//Estribillo 4
	/*Incluyen la linea nueva que sa va a repetir en las siguientes estrofas mas la
	  llamada al metodo estribillo3() para que escriba la/s linea/s mas el final  
	*/
   public static void estribillo4() {
      System.out.println("Sombreo el cedro al pino,");
      estribillo3();
   }
	
	//Estribillo5
	/*Incluyen la linea nueva que sa va a repetir en las siguientes estrofas mas la
	  llamada al metodo estribillo4() para que escriba la/s linea/s mas el final  
	*/
   public static void estribillo5() {
      System.out.println("Sombreo el haya al cedro,");
      estribillo4();
   }
	
	//Estribillo Final
	/*Incluyen las lineas nuevas que sa van a repetir en las siguientes estrofas mas
	  el println, para que nos añada un 'Enter' entre estrofa y estrofa
	*/
   public static void estrofaFinal() {
      System.out.println("Sombreo el roble al sauce,");
      System.out.println("El sauce a la sombra se quedo.");
      System.out.println();
   }
	
}
