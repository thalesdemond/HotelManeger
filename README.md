# Controle de Reservas em Hoteis

## Implementação de diagramas de classes

### Especificação dos Metodos

| Classe | Método              | Especificação |
|--------|---------------------|---------------|
|Hotel   | Hotel()             | - Tem como parametro de entrada o código e o nome |
|Hotel   | addValorHospedagem()| - Tem como parâmetro de entrada o valor da hospedagem que deve ser adicionada ao total do faturamento |
|Reserva | Reserva()           | - Tem como parâmetro de entrada o código, o nome do hospede e a data de entrada |
|Reserva | encerrarReserva()   | - Tem como parâmetro de entrada a data de saída. calcula e devolve o valor da hospedagem |
|Data    | Data()              | - Tem como parâmetro de entrada o dia, mes e o ano |
|Data    | obterData()         | - Retorna a data no formato dd/mm/aaaa |
|Data    | subtrairDatas()     | - Tem como parâmetro de entrada o endereço de um objeto do tipo data. Calcula e devolve a diferença, em dias entre as datas |
|Data    | calcDiasCorridos()  | - Calcula e devolve os dias corridos de uma data a patir do ano de 1900 utilizando os seguintes criterios: ((ano-1)-1900)*365.25)+Sum(MesesAnteriores)+dia. |
|Data    | calcDiasCorridos()  | - Calcula e devolve os dias corridos de uma data a patir do ano de 1900 utilizando os seguintes criterios: ((ano-1)-1900)*365.25)+Sum(MesesAnteriores)+dia |
