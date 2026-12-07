# ChargeEV (demo em Java)

Demonstração bem simples do ChargeEV, feita com Java Swing.
Não tem banco de dados: tudo fica em listas na memória (`Dados.java`).
Os cadastros de motorista e de ponto de recarga validam os campos (`Validacao.java`).

## Como executar

Dê dois cliques em `executar.bat`, ou no terminal:

```
javac -encoding UTF-8 -cp lib\* -d bin src\*.java
java -cp "bin;lib\*" Main
```

O visual usa a biblioteca [FlatLaf](https://www.formdev.com/flatlaf/) e o mapa da busca usa
[JXMapViewer2](https://github.com/msteiger/jxmapviewer2) com OpenStreetMap (precisa de internet).
Os `.jar` ficam na pasta `lib/`.

## Criar o executável (ChargeEV.exe)

Dê dois cliques em `criar-exe.bat`. Ele gera a pasta `dist\ChargeEV\` com o `ChargeEV.exe`,
que abre com dois cliques e já traz o Java junto: dá para copiar a pasta inteira para outro
computador, mesmo sem Java instalado. Rode de novo sempre que mudar o código.

Para criar o executável é preciso o JDK 21 (que tem o `jpackage`). O ícone fica em `icone\chargeev.ico`.

## Arquivos

| Arquivo | O que faz |
|---|---|
| `Main.java` | Abre a janela com as abas |
| `Dados.java` | Listas na memória + dados de exemplo |
| `Motorista.java`, `Veiculo.java` | Classes do motorista e do veículo |
| `PontoDeRecarga.java` | Classe do ponto de recarga |
| `Reserva.java` | Classe da reserva |
| `TelaMotorista.java` | F1 – Cadastrar motorista e veículo |
| `TelaPonto.java` | F2 – Cadastrar ponto de recarga |
| `TelaBusca.java` | F4 – Buscar pontos com filtros e ver no mapa |
| `MapaPontos.java` | Mapa com os pontos de recarga (usado na busca) |
| `Validacao.java` | Regras de validação dos formulários (CPF, e-mail, números) |
| `TelaReserva.java` | F5 – Reservar e pagar a taxa |
| `TelaRecarga.java` | F6 – Iniciar recarga e acompanhar em tempo real |
| `TelaMonitoramento.java` | F10 – Monitorar pontos e demanda de energia |

## Roteiro sugerido para a apresentação

1. **F1**: cadastre um motorista novo.
2. **F4**: busque pontos com conector CCS2.
3. **F5**: reserve o Ponto 03 pagando com Pix.
4. **F6**: inicie a recarga no Ponto 03 e veja a bateria subir.
5. **F10**: com o Ponto 01 e o Ponto 03 em uso, a demanda passa de 75 kW e aparece o alerta.
