### Centro de Mensajería en la Nube — Implementación en Java

#### Requisitos
- Java 17+

#### Ejecutar
Compilar y correr desde el directorio del proyecto:
```bash
javac -d out $(find src -name "*.java")
java -cp out caso3.Principal --config config.txt
```

#### Archivo `config.txt`
```
num_clients=3
messages_per_client=8
num_spam_filters=2
num_delivery_servers=2
inbox_capacity=10
outbox_capacity=10
# tiempos de cuarentena (segundos)
quarantine_min_seconds=10
quarantine_max_seconds=20
```

La simulación crea hilos para clientes, filtros de spam, manejador de cuarentena y servidores de entrega, y muestra métricas al finalizar.


