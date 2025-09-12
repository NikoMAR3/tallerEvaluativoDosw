# Taller Evaluativo DOSW 2025-2

#### Nikolas Martinez Rivera

## Analisis estatico inicial
![img.png](images/img.png)

## Diagrama de Contexto

![img.png](images/diagramaContexto.png)

## Diagrama de Casos de Uso

![img.png](images/diagramaCasos.png)

- Como cliente quiero anadir un producto para mantener control de stock sobre ese producto

- Como cliente quiero modificar el stock de un producto para mantener seguimiento de stock

- Como cliente quiero consultar el stock de un producto para saber si todavia quedan unidades

- Como cliente quiero conocer si un producto pasa una cota minima de stock para reabastecer


## Diagrama de Clases

![Diagrama de clases.png](images/Diagrama%20de%20clases.png)

## Acerca del diseño

Para el diseño hice uso de dos patrones, `observer` y `factory`.

### Justificacion

`Observer` 

El uso de observer estaba muy claro desde la lectura del documento del taller, 
claramente el como se enuncia el requerimiento en la guia, " cada vez que un producto 
sea actualizado es necesario que se notifique a los dos agentes que serán implementados " 
observer de manual.

`Factory`

Use factory mas como decision personal ya que estoy leyendo Head First Patterns y pues 
voy en la parte en la que hablan de factory methods entonces dije, voy a usarlo pues me 
permitiria tener loose coupling y facilitaria la inyeccion de dependencias, mas que todo 
fue por eso, por que queria entregar un diseño mas extensible que solo hacer product como una 
clase concreta que ademas iria encontra del IOC.

Respecto a lo demas en el diseño pues priorice el principio de "program to an interface
not an implementation" y por eso tengo varias interfaces y una clase abstracta.

## Prueba del funcionamiento

![img.png](images/pruebaFuncionamiento.png)
![img.png](images/pruebasAceptadas.png)

## Imagenes SonarQube

![img.png](images/sonar.png)

Ahi se puede apreciar que se cumple con el requisito de la cobertura, respecto a las issues aceptadas,
solo son relacionadas a los system prints pues dice que mejor use logs pero no entendi.

Ahora para la ejecucion de la aplicacion solo basta colocar mvn spring-boot:run.
