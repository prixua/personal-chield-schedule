# Personal Chield Scheduled

App pessoal para alinhamento de agendas entre envolvidos

## Stack 
Kotlin KMP apenas androind, sem necessidade de iOS
Gradle
Java 21 (se necessário)
todo o fluxo deve ser em kotlin

## Código
utilize boas práticas comerciais de código
isole e desacople o máximo possível, utilizando princípios SOLID

# Testes
Nunca escreva testes

# Documentação
não escreva documentação, o código deve ser autoexplicativo
não crie readme do projeto

## Envolvidos
- Agenda do Eliéser com Lavínia/Natália
- Agenda da Cláudia com Miguel/Gabriel
- Agenda do Eleutério

## Regras

### Agenda do Eliéser com Lavínia/Natália
Ficam com o Eliéser dois dias seguidos e com o Eliéser nos finais de semana a cada 15 dias.
Os dias que não estão com o Eliéser ficam com a Mãe delas.
Ex.:
Eliéser fia 22/04 a 23/04 com a Lavínia/Natália,
Mãe delas fica 24/04 a 26/04 - fim de semana com a Mãe delas
Eliéser fica 27/04 a 28/04 com a Lavínia/Natália
Mãe delas fica 29/04 a 30/04
Eliéser fica 01/05 a 03/05 com a Lavínia/Natália - fim de semana com a Lavínia/Natália
fluxo se repete

### Agenda da Cláudia com Miguel/Gabriel
Cláudia fica com os filhos Miguel e Gabriel de segunda a sexta-feira, e nos finais de semana a cada 15 dias.
Nos dias que não estão com a Cláudia, os filhos ficam com o Pai deles.
Ex.:
Cláudia fica 27/04 a 08/05 com o Miguel/Gabriel 
Pai deles fica 09/05 a 10/05 - fim de semana com o Pai deles
Cláudia fica 11/05 a 22/05 com o Miguel/Gabriel
Pai deles fica 23/05 a 24/05 - fim de semana com o Pai deles
fluxo se repete

### Agenda do Eleutério
Trabalha um dia sim e um dia não, indiferente de domingos e feriados
Dia 25/04 - Eleutério folga
Dia 26/04 - Eleutério trabalha
fluxo se repete

## Regra de negócio
- O app deve receber uma data fixa e mostrar a agenda de cada um dos envolvidos para aquela data
- O app deve mostrar a agenda dois dias antes e dois dias depois da data fixa
- O funcionamento das datas deve respeitar os exmplos passados acima, as datas informadas acima são as datas reais de início do fluxo.
- Deve existir um arquivo de configuração a ser usado para definir as datas de início do fluxo, e o app deve calcular as agendas a partir dessas datas de início, e não a partir da data fixa informada pelo usuário.
- O arquivo de configuração deve ser um arquivo JSON
- O arquivo de configuração deve permitir informar um array de comportamentos para cada um dos envolvidos, e o app deve calcular as agendas a partir desses comportamentos, e não a partir das regras de negócio descritas acima (porém o arquivo de configuração pode iniciar exatamente as datas contidas acima, é um exemplo real). 
- Os comportamentos devem ser informados no formato de um array de objetos, onde cada objeto deve conter as seguintes informações:
  - data de início do comportamento
  - data de fim do comportamento
  - descrição do comportamento
- Ex.:
```json

{
  "elieser": {
    "behaviors": [
      {
        "startDate": "2024-04-22",
        "endDate": "2024-04-23",
        "description": "Eliéser com Lavínia/Natália",
        "isPresent": true
      },
      {
        "startDate": "2024-04-24",
        "endDate": "2024-04-26",
        "description": "Mãe delas",
        "isPresent": false
      },
      {
        "startDate": "2024-04-27",
        "endDate": "2024-04-28",
        "description": "Eliéser com Lavínia/Natália",
        "isPresent": true
      },
      {
        "startDate": "2024-04-29",
        "endDate": "2024-04-30",
        "description": "Mãe delas",
        "isPresent": false
      },
      {
        "startDate": "2024-05-01",
        "endDate": "2024-05-03",
        "description": "Eliéser com Lavínia/Natália",
        "isPresent": true
      }
    ]
  },
  "claudia": {
    "behaviors": [
      {
        "startDate": "2024-04-27",
        "endDate": "2024-05-08",
        "description": "Cláudia com Miguel/Gabriel",
        "isPresent": true
      },
      {
        "startDate": "2024-05-09",
        "endDate": "2024-05-10",
        "description": "Pai deles",
        "isPresent": false
      },
      {
        "startDate": "2024-05-11",
        "endDate": "2024-05-22",
        "description": "Cláudia com Miguel/Gabriel",
        "isPresent": true
      },
      {
        "startDate": "2024-05-23",
        "endDate": "2024-05-24",
        "description": "Pai deles",
        "isPresent": false
      }
    ]
  },
  "eleuterio": {
    "behaviors": [
      {
        "startDate": "2024-04-25",
        "endDate": "2024-04-25",
        "description": "Eleutério folga",
        "isPresent": false
      },
      {
        "startDate": "2024-04-26",
        "endDate": "2024-04-26",
        "description": "Eleutério trabalha",
        "isPresent": true
      },
      {
        "startDate": "2024-04-27",
        "endDate": "2024-04-27",
        "description": "Eleutério folga",
        "isPresent": false
      },
      {
        "startDate": "2024-04-28",
        "endDate": "2024-04-28",
        "description": "Eleutério trabalha",
        "isPresent": true
      },
      {
        "startDate": "2024-04-29",
        "endDate": "2024-04-29",
        "description": "Eleutério folga",
        "isPresent": false
      }
    ]
  }
}
```
- json para determinar padrões
```json
{"description": "Eliéser está COM a Lavínia/Natália", "isPresent": true}
{"description": "Eliéser está SEM a Lavínia/Natália", "isPresent": false}
{"description": "Cláudia está COM o Miguel/Gabriel", "isPresent": true}
{"description": "Cláudia está SEM o Miguel/Gabriel", "isPresent": false}
{"description": "Eleutério trabalha", "isPresent": true}
{"description": "Eleutério folga", "isPresent": false}
```

- app precisa ciclar após o último comportamento, ou seja, após o último comportamento do arquivo de configuração, o app deve voltar para o primeiro comportamento e continuar ciclando os comportamentos até chegar na data fixa informada pelo usuário.
- criar um bundle com as regras de agenda exatamente igual ao exemplo fornecido acima. Se a regra mudar, o bundle deve ser atualizado, e o app deve continuar funcionando corretamente a partir do novo bundle. O bundle deve ser criado a partir do arquivo de configuração, ou seja, o app deve ler o arquivo de configuração e criar o bundle a partir dele, e não o contrário.


## Funcionamento do app
- O app deve receber a data fixa através de um input do tipo datepicker, e deve mostrar

Ex.:

Informe a data: 27/04 

Exemplo de resposta:

Dias anteriores:
25/04 - Eleutério folga
        Cláudia está SEM o Miguel/Gabriel
        Eliéser está SEM a Lavínia/Natália
26/04 - Eleutério trabalha
        Cláudia está SEM o Miguel/Gabriel
        Eliéser está SEM a Lavínia/Natália
Dia escolhido:
27/04 - Segunda-feira
        Eliéser está COM a Lavínia/Natália
        Cláudia está COM o Miguel/Gabriel
        Eleutério folga
Dias posteriores:
28/04 - Eleutério trabalha
        Cláudia está COM o Miguel/Gabriel
        Eliéser está COM a Lavínia/Natália
29/04 - Eleutério folga
        Cláudia está COM o Miguel/Gabriel
        Eliéser está SEM a Lavínia/Natália
- quando todos estão com `isPresent`true, significa que o Eleutério trabalho, a Cláudia está com o Miguel/Gabriel e o Eliéser está com a Lavínia/Natália, este é o padrão
- quando todos estão com `isPresent`false, significa que o Eleutério folga, a Cláudia está sem o Miguel/Gabriel e o Eliéser está sem a Lavínia/Natália, este é o padrão

### Formatação da resposta
- A resposta deve ser formatada similar ao mostrado acima
- os dias anteriores e posteriores devem usar uma escala de cinza mais clara, e o dia escolhido deve usar uma escala de cinza mais escura e negrito
- A seleção da data deve usar um datepicker, e a resposta deve ser atualizada dinamicamente conforme a data for selecionada
- O datepicker deve permitir a seleção de datas futuras e passadas

