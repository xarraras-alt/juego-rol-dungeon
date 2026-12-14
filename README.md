# ⚔️ Proyecto UT4 - Juego de rol

## 🎯 Objetivos
* 📌 definir y utilizar constantes en diversas clases
* 🏗️ mejorar en el uso de constructores
* ⚙️ mejorar en el uso de parámetros
* 🔄 mejorar en la definición de métodos accesores y mutadores (getters y setters)
* 🔀 seguir trabajando con sentencias condicionales if - switch
* 🔁 implementar bucles while y for
* 📦 gestionar paquetes en un proyecto
* 📂 aprender a trabajar con distintos paquetes
* 🧩 gestionar múltiples objetos y sus interacciones
* 🧠 expresar el algoritmo correspondiente a un método
* 🎲 mejorar el uso de sistemas aleatorios - `Math.random()`
* 🖥️ mejorar la salida de mensajes de una aplicación - `printf` - `println` - `print` - `toString()`

---

## ⚠️ Antes de empezar
* 👤 Este ejercicio es para realizarlo de **forma individual**.
* ✅ Se valorará en la corrección que el programa esté probado (compila y ejecuta bien) y que esté claramente escrito y organizado (se respetan las reglas de estilo del lenguaje Java, nombres descriptivos, código no duplicado, ...).
* 💻 El ejercicio se realizará en IntelliJ.
* 📅 La fecha tope de entrega es el viernes 22 noviembre hasta las 23:59h. No se aceptarán entregas pasado el límite de entrega.
* 🚫 Se anulará automáticamente la corrección del ejercicio y se evaluará con un 0 si se detecta que ha sido copiado, dejado copiar a algún compañero/a o se han utilizado herramientas de inteligencia artificial.
* 📋 No se valorará el código que no siga las normas de entrega del ejercicio.
* 🗣️ El profesorado podrá convocar al alumnado para defender oralmente el proyecto en caso de duda. De no poder realizar una correcta defensa del proyecto, se evaluará con un 0.
* 🗜️ Se entregará en un archivo comprimido .zip con el formato `ProyectoUT4_Apellido1Apellido2Nombre.zip`

---

## 📖 Descripción:
El objetivo del proyecto es crear un pequeño juego de rol donde un jugador se mueve en un mapa interactivo, recoge pociones, y combate contra enemigos. El jugador podrá moverse en las direcciones norte, sur, este y oeste, interactuar con enemigos y objetos, y realizar ataques con elementos de azar. El juego termina cuando el jugador es derrotado.

---

## 📜 Reglas del juego:
1. 🗺️ El mapa tendrá un tamaño definido por el usuario al inicio (altura y anchura).
2. 📍 Tanto el jugador como los enemigos y las pociones estarán posicionados en coordenadas dentro del mapa (2 elementos nunca podrán ocupar las mismas coordenadas)
3. ⚔️ En el momento que un jugador y un enemigo estén adyacentes (de manera horizontal o vertical únicamente), entrarán en combate de manera automática. Si hay más de un enemigo adyacente, primero combatirá contra uno y después contra otro.
4. 💥 Los ataques se clasifican en 3 tipos:
   * **a. Tipo 1: Potente** → Daño entre 4 y 20, consume 10 de energía.
   * **b. Tipo 2: Medio** → Daño entre 2 y 12, consume 5 de energía.
   * **c. Tipo 3: Simple** → Daño entre 1 y 6, restaura 3 de energía.
   * **d.** Todos los ataques tienen una probabilidad de crítico definida en la constante `CRITICO_PROBABILIDAD`. Es decir, un ataque con crítico hace el doble de daño.
   * **e.** Todos los ataques tienen una probabilidad de pifia definida en la constante `PIFIA_PROBABILIDAD`. Es decir, un ataque con pifia hace 0 de daño.
5. 💀 Un combate terminará únicamente cuando el jugador o todos los enemigos implicados en el combate se quedan sin vida.
6. 🔄 Se utilizarán bucles while para el refresco de las interacciones y bucles for para el refresco del mapa.

---

## 🛠️ Especificaciones:

### 1. 🧙‍♂️ Clase Jugador:
* **Atributos privados:**
  * `nombre`: Nombre del jugador.
  * `posX`, `posY`: Las coordenadas en el mapa del jugador. Nunca podrán ser coordenadas fuera del rango del mapa.
  * `vida`: Puntos de vida del jugador. Nunca podrá superar el valor definido en la constante `MAX_VIDA`.
  * `energia`: Puntos de energía del jugador. Nunca podrá superar el valor definido en la constante `MAX_ENERGIA`.
  * `enCombate`: Representa que el jugador está o no está en combate.
  * `enemigosDerrotados`: Contador que representa la cantidad de enemigos derrotados. Se deberá incrementar cada vez que un enemigo es derrotado.
  * `pocionesVida`, `poscionesEnergia`: Representan la cantidad correspondiente de pociones de tipo “Vida” y pociones de tipo “Energia” que tiene actualmente el jugador. Se deberá aumentar o disminuir esta cantidad si se recogen o se utilizan pociones del tipo correspondiente.
* **Constructor:**
  * Recibe el nombre del jugador. También inicializa la posición del jugador en el mapa.
* **Métodos:**
  * `actualizarPosicion(String tecla)`: Actualiza la posición del jugador en el mapa en función de la tecla recibida, si este no está en combate (W → Arriba, A → izq, S → Abajo, D → Derecha). Nunca podrá desplazarse más allá de las dimensiones del mapa.
  * `realizarAtaque(String tipoAtaque)`: El jugador intenta realizar uno de los ataques disponibles. En caso de no disponer de energía suficiente para ello, deberá mostrar un mensaje que indique que no tiene suficiente energía para ese tipo de ataque y volver a solicitar otro tipo de ataque. En caso de pifia o crítico, deberá mostrarse un mensaje que lo indique. Devolverá la cantidad de daño que vaya a realizar.
  * `usarPocion(String tipo)`: El jugador intenta utilizar una poción del tipo indicado. En caso de no disponer de más pociones de dicho tipo, se mostrará un mensaje. Recuperará una cantidad de puntos de vida o energía aleatoria entre 1 y `PUNTOS_POCION_VIDA` o 1 y `PUNTOS_POCION_ENERGIA`.
  * `recogerPocion(Pocion pocion)`: El jugador obtiene una poción del tipo correspondiente a la poción. Una nueva poción se generará en el mapa.
  * `toString()` o `pintarInfo()`: Devolverá (en el caso del toString) o mostrará por consola (en el caso de pintarInfo) la información del jugador con el siguiente formato OBLIGATORIO:

```text
---------------------------------------------------------
| VIDA: 123 ENERGIA: 16 POC. VIDA: 2 POC. ENERGIA: 5 |
---------------------------------------------------------
```

---

### 2. 👹 Clase Enemigo:
* **Atributos privados:**
  * `posX`, `posY`: Las coordenadas en el mapa del enemigo. Nunca podrán ser coordenadas fuera del rango del mapa.
  * `vida`: Puntos de vida del enemigo. Nunca podrá superar el valor definido en la constante `MAX_VIDA`.
  * `energia`: Puntos de energía del enemigo. Nunca podrá superar el valor definido en la constante `MAX_ENERGIA`.
  * `enCombate`: Representa que el enemigo está o no está en combate.
* **Constructores:**
  * Siempre llegarán parámetros para inicializar la posición del enemigo en el mapa.
  * Un constructor no tendrá parámetros que especifiquen puntos de vida ni energía, por lo que deberá asignar valores aleatoriamente entre `MAX_VIDA` y la mitad de dicho valor y `MAX_ENERGIA` y la mitad de dicho valor respectivamente.
  * El otro constructor si tendrá los puntos de vida y energía cómo parámetros.
* **Métodos:**
  * `actualizarPosicion(String haciaDonde)`: Actualiza la posición del enemigo en una de las 4 direcciones aleatoriamente, si este no está en combate. No podrá salirse del mapa ni situarse sobre una poción. PISTA: generar el atributo haciaDonde con los criterios previamente definidos.
  * `realizarAtaque()`: El enemigo intenta realizar uno de los ataques disponibles de manera aleatoria. En caso de no disponer de energía suficiente para ello, deberá volver a realizar una elección aleatoria hasta conseguir realizar un ataque con la energía disponible. En caso de pijia o crítico, deberá mostrarse un mensaje que lo indique. Devolverá la cantidad de daño que vaya a realizar.
  * `respawn(int x, int y)`: Cuando el enemigo sea derrotado, deberá actualizar la posición en el mapa a una distancia mínima de 3 cuadrículas del jugador. Deberá asignar una posición vacía. Deberá actualizar todos los atributos como si de un nuevo enemigo se tratase. PISTA: Calcular el x y el y ANTES de llamar al respawn.

---

### 3. 🧪 Clase Pocion:
* **Atributos privados:**
  * `posX`, `posY`: Las coordenadas en el mapa de la poción. Nunca podrán ser coordenadas fuera del rango del mapa.
  * `tipo`: Puede ser “vida” o “energia”.
* **Constructor:**
  * Un constructor inicializa el tipo a un valor aleatorio al 50% para cada tipo y la posición que corresponde en el mapa.
  * El otro constructor tendrá un parámetro que indique el tipo de poción que se generará y la posición que corresponde en el mapa.
* **Métodos:**
  * `respawn(int x, int y)`: Cuando el jugador recoja la poción, esta deberá actualizar su posición en el mapa a una distancia mínima de 3 cuadrículas del jugador. Deberá asignar una posición vacía. Deberá actualizar todos sus atributos como si de una nueva poción se tratase. PISTA: Calcular el x y el y ANTES de llamar al respawn.

---

### 4. 🎮 Clase Juego:
* **Atributos privados:**
  * `jugador`: Representa el jugador.
  * `enemigo1`, `enemigo2`, `enemigo3`: Representan los 3 enemigos del mapa.
  * `pocion1`, `pocion2`, `pocion3`: Representan las 3 pociones del mapa.
  * `altura`, `anchura`: Valor de las dimensiones del mapa.
* **Constructor:**
  * Inicializa todas las variables. Cosas a tener en cuenta:
    1. Dos enemigos deberán tener la mitad de puntos de vida y energia que los definidos en `MAX_VIDA` y `MAX_ENERGIA` y otro enemigo deberá tener puntos de vida y energía aleatorios.
    2. Dos pociones deberán ser de tipos aleatorios y otra poción deberá ser de tipo “vida”.
    3. Las posiciones iniciales de cada elemento, pueden estar preestablecidas (es decir, no es necesario que sean aleatorias). Eso a vuestra elección.
* **Métodos:**
  * `realizarAccion()`: Realizará la acción que el usuario haya introducido (desplazamiento por el mapa, realizar un ataque, consumir una poción…). Mientras el juego no termine, el sistema quedará a la espera de que el jugador indique la acción que desea realizar. En función de la acción, se deberán actualizar posiciones, combate, etc.
  * `actualizarPosiciones(String tecla)`: Actualiza las posiciones del jugador y de todos los enemigos del mapa. Se deberá tener en cuenta si el desplazamiento de cualquier entidad provoca que se inicie un combate. En caso de que haya un combate en curso, no se actualizará ninguna posición.
  * `actualizarCombate(int tipoAtaque)`: Realiza los ataques de los enemigos involucrados y el jugador en el combate. Para ello, deberá tener en cuenta la acción del jugador en función del tipo de ataque seleccionado. Se deberá actualizar el combate hasta que o bien los enemigos involucrados hayan sido derrotados o el jugador haya perdido.
    1. En caso de que el combate haya terminado, se deberá mostrar un mensaje indicando el ganador del combate. Adicionalmente, si es el jugador quien ha perdido, deberá mostrarse un mensaje con el total de enemigos derrotados y la aplicación finalizará.
    2. Durante el combate, deberá mostrar por pantalla el estado del combate con el siguiente formato OBLIGATORIO:
       * a. Mensaje que indica que se está visualizando un combate
       * b. Tabla con el estado de cada combatiente
       * c. La última acción realizada por los combatientes
       * d. Acciones disponibles en el combate y un mensaje solicitando al jugador que introduzca la acción deseada a realizar.

```text
******************************************
* ESTAS EN COMBATE CONTRA UN ENEMIGO *
******************************************

          JUGADOR   ENEMIGO
VIDA:     123       57
ENERGIA:  16        1
POC. V.:  2         0
POC. E.:  5         0

El jugador ha realizado un ATAQUE BASICO y ha hecho [10] de dano, ¡menudo critico!
El enemigo ha realizado un ATAQUE POTENTE y ha hecho [0] de dano, ¡Que pifia!

1=Ataque Basico (+3E)   2=Ataque Medio (-5E)   3=Ataque Potente (-10E)
V=Tomar pocion de vida   E=Tomar pocion de energia

¿Que accion quieres realizar?
```

  * `validarPosicion(int x, int y)`: Analiza la posición indicada y devuelve `true` si la posición está libre y `false` si la posición está ocupada o es inalcanzable.
  * `estaLejosDelJugador(int x, int y)`: Analiza la posición indicada y devuelve `true` si la posición está fuera del rango de 3 casillas del jugador y `false` si la posición está dentro de dicha distancia.
  * `mostrarMapa()`: Muestra por pantalla la información del jugador, el mapa del juego y las acciones posibles en el mapa con el siguiente formato OBLIGATORIO:
    1. La representación de la información del jugador mediante el método toString
    2. Un mapa en dónde las líneas estén separadas por guiones “-” y las columnas por rayas verticales “|”. El contenido de cada casilla podrá ser uno de los siguientes valores:
       * a. Vacío porque no hay nada
       * b. Una “J” AZUL indicando la ubicación del jugador
       * c. Una “E” ROJA indicando la ubicación de un enemigo
       * d. Una “P” Verde indicando la ubicación de una poción
    3. El mapa deberá mostrarse en función de las dimensiones indicadas para el mapa (en este ejemplo, 20x6).
    4. Por último, deberá mostrarse una leyenda con las acciones disponibles en el mapa y solicitar al usuario que introduzca la acción deseada a realizar.

```text
---------------------------------------------------------
| VIDA: 123 ENERGIA: 16 POC. VIDA: 2 POC. ENERGIA: 5 |
---------------------------------------------------------

| E |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   | P |   |   |   |
---------------------------------------------------------------------------------
|   |   |   |   | J |   |   | E |   |   |   |   |   |   |   |   |   |   |   |   |
---------------------------------------------------------------------------------
|   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |
---------------------------------------------------------------------------------
|   |   |   |   |   |   | P |   |   |   |   |   |   |   | P |   |   |   |   |   |
---------------------------------------------------------------------------------
|   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |
---------------------------------------------------------------------------------
|   |   | E |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |
---------------------------------------------------------------------------------

W=Arriba    A=Izquierda   S=Abajo   D=Derecha
V=Tomar pocion de vida    E=Tomar pocion de energia

¿Que accion quieres realizar? 4
```

---

### 5. 🔧 Clase util.Util:
Esta clase contendrá TODAS las constantes necesarias para la correcta ejecución del juego.

* **Constantes mínimas mencionadas:**
  * `MAX_VIDA`: Vida máxima que puede tener un jugador o enemigo.
  * `MAX_ENERGIA`: Energía máxima que puede tener un jugador o enemigo.
  * `PUNTOS_POCION_VIDA`: Puntos máximos de vida que restablecerá una poción de vida.
  * `PUNTOS_POCION_ENERGIA`: Puntos máximos de energía que restablecerá una poción de energía.
  * `CRITICO_PROBABILIDAD`: Probabilidad de realizar un ataque crítico.
  * `PIFIA_PROBABILIDAD`: Probabilidad de que un ataque sea pifia.
* **Constructor:**
  * ¿Qué constructor necesitará esta clase?
* **Métodos:**
  * ¿Considerás la necesidad de algún método estático?

---

## 💡 Consideraciones:
* 🧪 En el momento que un jugador se sitúa encima de una poción, está será recogida automáticamente.
* 🧹 Para dar una sensación de “refresco” en la pantalla del juego y que no interfieran los mensajes anteriores, prueba a crear un método (¿Puede que estático?) que lo único que haga sea imprimir 50 líneas en blanco antes de mostrar nada por consola.
* ⚙️ Deberás emplear accesores y mutadores (getters y setters) para aquellos atributos que sean necesarios.
* 🛡️ ¿Te atreves a incluir algún sistema de defensa/armadura?

---

## 📊 Rúbrica
| **Clase** | **Criterio** | **Puntuación** |
|---|---|---|
|  |  |  |
|  |  |  |
|  |  |  |
|  |  |  |
|  |  |  |
| **Penalizaciones** | Error de compilación | `-5.0` |
| **Penalizaciones** | Cada tabulación mal colocada | `-0.1` |
| **Penalizaciones** | Cada error camelCase | `-0.1` |
| **Penalizaciones** | Cada getters, setters y toString innecesario | `-0.1` |
| **Penalizaciones** | Cada atributo local o global no utilizado | `-0.1` |
| **Penalizaciones** | Cada “this.” no empleado correctamente | `-0.1` |
