# Controle de Reservas em Hoteis

## Implementação de diagramas de classes

### Especificação dos Metodos

| Classe | Método | Especificação |
| --- | --- | --- |
| Hotel | Hotel() | \- Tem como parametro de entrada o código e o nome |
| Hotel | addValorHospedagem() | \- Tem como parâmetro de entrada o valor da hospedagem que deve ser adicionada ao total do faturamento |
| Reserva | Reserva() | \- Tem como parâmetro de entrada o código, o nome do hospede e a data de entrada |
| Reserva | encerrarReserva() | \- Tem como parâmetro de entrada a data de saída. calcula e devolve o valor da hospedagem |
| Data | Data() | \- Tem como parâmetro de entrada o dia, mes e o ano |
| Data | obterData() | \- Retorna a data no formato dd/mm/aaaa |
| Data | subtrairDatas() | \- Tem como parâmetro de entrada o endereço de um objeto do tipo data. Calcula e devolve a diferença, em dias entre as datas |
| Data | calcDiasCorridos() | 
\- Calcula e devolve os dias corridos de uma data a patir do ano de 1900 utilizando os seguintes criterios: ((ano-1)-1900)\*365.25)+Sum(MesesAnteriores)+dia 

Exemplo: Considere a data 23/04/2004. Qtde de Dias => ((2024-1)-1900)\*365,65+(31+28+31) + 23 = 37733,75. Obs.: Como 2004 é um ano bissexto e o mês 4 é posterior ao mês de fevereiro deve ser adicionado mais um dia ao valor 37733,75 resultando no valor 37734,75.

 |

### Considerações

*   As classes definidas no diagrama de classes devem ser inseridas no pacote fatec.poo.model
*   A multiplicadade 1..\* deve ser implementada utilizando a classe ArrayList.
*   Na associação binaria bídirecional deve ser utilizado o this.

## Implementação das classes - View

### Menu Opções

### Cadastro de Hotel

### Cadastro de Reserva

### Considerações

*   Inserir as GUI's no pacote fatec.poo.view
*   Fazer a programação para os eventes ActionPerformed para as opções de cada _Item de Menu_.

## Implementação das classes - Control

*   Insira a classe PreparaConexao do projeto prjExemplo\_OO\_GUI\_BD no pacote fatec.poo.control
*   Faça a implementação das classes DaoHotel e DaoReserva no pacote fatec.poo.control