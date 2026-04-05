/** Programa para ler o ano de nascimento de uma pessoa e informar, de acordo com a sua idade, se ela tem voto negado, opcional ou obrigatório, em Java, utilizando estrutura condicional alinhada.
 * @RaniMendes
 */
package com.estuturaencadeada.idadevoto;

import java.time.LocalDate;
import java.util.Scanner;

public class IdadeVoto {
    public static void main(String[] args) {

        //pegando o ano atual do sistema
        LocalDate anoSistema = LocalDate.now();

        //pegando o ano do sistema e armazenando em uma variável
        int ano = anoSistema.getYear();

        //criando um objeto da classe Scanner para ler a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        //criando uma variável para armazenar o ano de nascimento do usuário
        int anoNasc;

        //solicitando ao usuário que digite o ano de nascimento e armazenando o valor na variável anoNasc
        System.out.print("Digite seu ano de Nascimento: ");
        anoNasc = teclado.nextInt();

        //calculando a idade do usuário subtraindo o ano de nascimento do ano atual e armazenando o resultado na variável idade
        int idade = ano - anoNasc;

        //imprimindo a idade do usuário usando o método printf para formatar a saída
        System.out.printf("Você tem %d anos \n", idade);

        //verificando a idade do usuário para determinar se ele tem voto negado, opcional ou obrigatório usando estruturas condicionais aninhadas
        if(idade < 16){ //se a idade for menor que 16, o voto é negado
            System.out.print("Não Vota");
        } else {
            //se a idade for maior ou igual a 16 e menor que 18, ou se for maior que 70, o voto é opcional. Caso contrário, o voto é obrigatório.
            if((idade >= 16 && idade < 18) || (idade > 70)){ //nesse caso poderia adicionar apenas idade menor que 18 e idade maior que 70, porque idade maior que 16 vai ser sempre verdadeira por conta da condição anterior
                System.out.print("Voto Opcional");
            } else {
                System.out.print("Voto Obrigatório");
            }
        }
    }
}
