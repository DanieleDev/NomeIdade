package nomeIdade;

import java.time.OffsetDateTime;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		var baseYear = OffsetDateTime.now().getYear();
		var scan = new Scanner(System.in);
		System.out.println("Informe seu nome abaixo: ");
		var name = scan.next();
		System.out.println("Infome seu ano de nascimento: ");
		var year = scan.nextInt();
		var age = baseYear-year;
		System.out.printf("Olá, %s! Você tem %s anos \n", name, age);
		
		
		
	}

}
