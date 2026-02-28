package Programas10;

import java.util.Scanner;
class Contenedor{
	int valor;
}
public class Modu {
	static Scanner leer = new Scanner(System.in);
	public static void main(String[] args) {
		menuPrincipal();
		// TODO Auto-generated method stub
	}
		static  void menuPrincipal() {
		int opcion = 0;
		
		do {
		try {
		System.out.println("--- MENU PRINCIPAL ---");
		System.out.println("01. Calculadora Basica");
		System.out.println("02. Validacion de contraseña");
		System.out.println("03. Numeros primos");
		System.out.println("04. Suma de nuneros pares");
		System.out.println("05. Conversion de temperatura");
		System.out.println("06. Contador de vocales");
		System.out.println("07. Calculo de factoral");
		System.out.println("08. Juego de adivinanza");
		System.out.println("09. Paso por referencia");
		System.out.println("10. Tabla de multiplicar");
		System.out.println("11. Salir");
		System.out.print("Ingrese una opcion: ");
		opcion = Integer.parseInt(leer.next());	
		}catch(NumberFormatException e) {
			System.out.println("ERROR... Elija una opcion del 1 al 11, intente de nuevo");
			opcion = 0;
		}
	     }while(opcion < 1 || opcion > 11 );
		
		switch(opcion) {
		case 1: 
			calculadoraBasica();
			break;
		case 2: 
			validacionDeContraseña();
			break;
		case 3: 
			numerosPrimos();
			break;
		case 4:
			sumaNumerosPares();
			break;
		case 5:
			conversionDeTemperatura();
			break;
		case 6:
			contadorDeVocales();
			break;
		case 7: 
			calculoDeFactorial();
			break;
		case 8: 
			juegoDeAdivinanza();
			break;
		case 9: 
			pasoPorReferencia();
			break;
		case 10: 
			tablasDeMultiplicar();
			break;
		case 11:
			System.out.println("Saliendo del programa...");
			System.exit(0);
		}
	}
		static void calculadoraBasica() {
			int num1 = 0, num2 = 0, op = 0;
			boolean datoValido = false;
			
			while(!datoValido) {
				try {
			System.out.println("--- Calculadora Basica ---");
			System.out.print("Ingrese el primer numero: ");
			num1 = Integer.parseInt(leer.next());
			System.out.print("Ingrese el segundo numero: ");
			num2 = Integer.parseInt(leer.next());
			datoValido = true;
				}catch (NumberFormatException e) {
					System.out.println("ERROR.. Solo se permiten numeros enteros, intente de nuevo");
				}
			}
			
			do {
				try {
			System.out.println("1. Suma ");
			System.out.println("2. Resta ");
			System.out.println("3. Multiplicacion ");
			System.out.println("4. Division ");
			System.out.println("5. Regresar al menu principal... ");
			System.out.print("Ingrese una opcion:");
			op = leer.nextInt();
				}catch(NumberFormatException e) {
					System.out.println("ERROR... Solo se permite numeros del 1 al 5, intente de nuevo");
					op = 0;
				}
			}while(op < 1 || op > 5);
			switch(op) {
			case 1: 
				System.out.println("El resultado es: " + suma(num1, num2));
				subMenu();
				break;
			case 2: 
				System.out.println("El resultado es: " + resta(num1, num2));
				subMenu();
				break;
			case 3: 
				System.out.println("El resultado es: " + multiplicacion(num1, num2));
				subMenu();
				break;
			case 4:
				if(num2 != 0) System.out.println("El resultado es: " + division(num1, num2));
				else System.out.println("No se puede dividir entre 0...");
				subMenu();
				break;
			case 5:
				menuPrincipal();
			default:
				System.out.println("ERROR... Ingrese una opcion del 1 al 5, Intente de nuevo");
				calculadoraBasica();
				
				}
			}
	
		static int suma(int a, int b) {return a + b; }
		static int resta(int a, int b) {return a - b; }
		static int multiplicacion(int a, int b) {return a * b; }
		static double division(int a, int b) {return (double) a / b; }
			
		
		static void validacionDeContraseña() {
			String password = "1234";
			String correcta;
			do {
			System.out.println("--- Validacion de contraseña ---");
			System.out.print("Ingrese la contraseña correcta: ");
			correcta = leer.next();
			
			if(!correcta.equals(password)) {
				System.out.println("Acceso denegado. Intente de nuevo...");
			}
		}while(!correcta.equals(password));
			System.out.println("Acceso Concedido");
			subMenu();
		}
		
		static void numerosPrimos() {
			int sumaP = 0;
			int numeroPrimo = 0;
			System.out.println("--- Numeros Primos ---");
			try {
			System.out.print("Ingrese el numero: ");
			numeroPrimo = Integer.parseInt(leer.next());
			}catch(NumberFormatException e) {
				System.out.println("ERROR... Debe Ingresar solo numeos enteros, intente de nuevo");
				numerosPrimos();
				
			}
			for(int i = 1; i <= numeroPrimo; i++) {
				
				if(numeroPrimo % i == 0) {
					sumaP++;
				}
			}
			if (sumaP == 2 ) {
				System.out.println("Su numero es primo");
				subMenu();
			}else {
				System.out.println("Su numero no es primo");
				subMenu();
			}
		}
		
		static void sumaNumerosPares() {
			int numPares = -1;
			int sumaTotal = 0;
			System.out.println("--- Suma de numeros pares ---");
			while(numPares != 0) {
				System.out.print("Ingrese numeros enteros (0 para finalizar): ");
				try {
					numPares = Integer.parseInt(leer.next());
					if(numPares % 2 == 0 && numPares != 0) {
						sumaTotal += numPares;
					}
				}catch(NumberFormatException e) {
					System.out.println("ERROR... Ingrese un numero entero, intente de nuevo");
					sumaNumerosPares();
				}
			}
			System.out.println("La suma de los numeros pares es: " + sumaTotal);
			subMenu();
		}
		
		static void conversionDeTemperatura() {
			int opconversion = 0;
			System.out.println("--- Conversion De Temperatura ---");
			System.out.println("1. Celsius a Fahrenheit");
			System.out.println("2. Fahrenheit a Celcius");
			try {
			System.out.print("Ingrese una opcion: ");
			opconversion = Integer.parseInt(leer.next());
			}catch(NumberFormatException e) {
				System.out.println("ERROR... Ingrese una opcion del 1 al 2, intente de nuevo");
				conversionDeTemperatura();
			}
			switch(opconversion) {
			case 1: 
				celciusAFarenheit();
				break;
			case 2: 
				fahrenheitACelcius();
				break;
			}
		}
		
		static void celciusAFarenheit() {
			try {
				System.out.print("Ingrese los grados celcius: ");
				double c = Double.parseDouble(leer.next());
				double f = (c * 9 / 5) + 32;
				System.out.printf("%.2f °C equivalen a %.2f °F\n", c, f);
				subMenu();
			}catch(NumberFormatException e) {
				System.out.println("ERROR... Ingrese un valor numerico valido, intente de nuevo");
				celciusAFarenheit();
			}
		}
		
		static void fahrenheitACelcius() {
			try {
			System.out.print("Ingrese los grados en Fahrenheit: ");
			double f = Double.parseDouble(leer.next());
			double c = (f - 32) * 5 / 9;
			System.out.printf("%.2f °F equivalen a %.2f °C\n", f, c);
			subMenu();
			}catch(NumberFormatException e) {
				System.out.println("ERROR... Ingrese un valor numerico valido, intente de nuevo");
				fahrenheitACelcius();
			}
		}
		
		static void contadorDeVocales() {
			if (leer.hasNextLine()) {
		        leer.nextLine(); 
		    }
			System.out.println("--- Contador de vocales ---");
			System.out.print("Ingrese una palabra: ");
			String palabra = leer.nextLine();
			int totalVocales = contarVocales(palabra);
			System.out.println("La cadena contiene " + totalVocales + " vocales.");
			subMenu();
		}
		
		static int contarVocales(String cadena){
			int contador = 0;
			cadena = cadena.toLowerCase();
			
			for(int i = 0 ; i < cadena.length(); i++) {
				char letra = cadena.charAt(i);
				
				if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u' || letra == 'á' || letra == 'é' || letra == 'í' || letra == 'ó' || letra == 'ú') {
					contador++;
				}
			}
			return contador; 
		}
		
		static void calculoDeFactorial() {
			int numFactorial;
			System.out.println("--- Calculo Factorial ---");
			try {
			System.out.print("Ingrese un numero que no sea negativo: ");
			numFactorial = Integer.parseInt(leer.next());
			if(numFactorial <= 0) {
				System.out.println("ERROR... el numero no puede ser negativo, intente de nuevo");
				calculoDeFactorial();
			}else {
			System.out.println("El resultado de " + numFactorial + " es: " + calcularFactorial(numFactorial));
			subMenu();
			}
		}catch(NumberFormatException e) {
			System.out.println("ERROR... Ingrese un valor numerico positivo, intente de nuevo");
				calculoDeFactorial();
			}
		}
		
		static long calcularFactorial(int numfac) {
			long factorial = 1;
			
			for(int i = 1; i <= numfac; i++) {
				factorial *= i;
			}
			return factorial;
		}
		
		static void juegoDeAdivinanza() {
			int numeroSecreto = (int ) (Math.random() * 100) + 1;
			int intentos = 0;
			int intentosRealizados = 0;
			
			System.out.println("--- Juego De Adivinanza ---");
			System.out.println("He pensado en un numero del 1 al 100");
			System.out.println("Intenta adivinarlo");
			do {
				System.out.print("Introduce un numero: ");
				try {
					intentos = Integer.parseInt(leer.next());
					intentosRealizados++;
					
					if(intentos < numeroSecreto ) {
						System.out.println("El numero secreto es MAYOR");
					}else if(intentos > numeroSecreto) {
						System.out.println("El numero secreto es MENOR");
					}else {
						System.out.println("Felicidades has adivinado el numero");
						System.out.println("Te tomo " + intentosRealizados + " intentos en adivinarlo...");
					}
				}catch(NumberFormatException e) {
					System.out.println("ERROR... Solo se permiten numeros enteros, intente de nuevo");
					juegoDeAdivinanza();
				}
			}while(intentos !=numeroSecreto);
			System.out.println("FIN DEL JUEGO");
			subMenu();	
		}
		
		static void pasoPorReferencia() {
			
			Contenedor a = new Contenedor();
		    Contenedor b = new Contenedor();
			System.out.println("--- Paso Por Referencia (Simulado) ---");
			try {
			System.out.print("Ingrese un valor para A: ");
			a.valor = Integer.parseInt(leer.next());
			System.out.print("Ingrese un valor para B: ");
			b.valor = Integer.parseInt(leer.next());
			}catch(NumberFormatException e) {
				System.out.println("ERROR... Ingrese un valor numerico valido, intente de nuevo");
				pasoPorReferencia();
			}
			System.out.println("\nAntes del intercambio:");
		    System.out.println("A = " + a.valor + ", B = " + b.valor);
		    intercambiar(a, b);
		    System.out.println("\nDespués del intercambio:");
		    System.out.println("A = " + a.valor + ", B = " + b.valor);
		    System.out.println("");
		    subMenu();
		}
		
		static void intercambiar(Contenedor x, Contenedor y) {
			int temporal = x.valor;
		    x.valor = y.valor;
		    y.valor = temporal;
		}
		
		static void tablasDeMultiplicar() {
			System.out.println("--- Tablas de multiplicar ---");
			try {
			System.out.print("Ingrese la tabla de multiplicar deseada: ");
			int tablamult = Integer.parseInt(leer.next());
			System.out.println("--- TABLA DE MULTIPLICAR " + tablamult + " ---");
			for(int i = 1; i <= 10; i++) {
				System.out.println(tablamult + " x " + i + " = " + (tablamult * i));
			}
			subMenu();
				}catch(NumberFormatException e) {
				System.out.println("ERROR... Ingrese un valor numerico entero, intente de nuevo");
				tablasDeMultiplicar();
			}
		}
		
		static void subMenu(){
			int subMenu = 0;
			do {
			try {
			System.out.println("1. Volver al menu principal");
			System.out.println("2. Salir del programa");
			System.out.print("Ingrese una opcion: ");
			subMenu = Integer.parseInt(leer.next());
			}catch(NumberFormatException e) {
				System.out.println("ERROR... solo se permite numeros del 1 al 2, intente de nuevo");
			}
		}while(subMenu < 1 || subMenu > 2);
			switch(subMenu) {
			case 1: 
				menuPrincipal();
			case 2: 
				System.exit(0);
			}
			
		}
		
}

