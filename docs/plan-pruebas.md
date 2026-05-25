# Plan de Pruebas — MTG Tournament Manager

## 1. Información General

| Campo | Detalle |
|-------|---------|
| Proyecto | MTG Tournament Manager |
| Versión | 0.3 |
| Herramienta | JUnit 5 + JaCoCo |
| Fecha | 2025 |
| Autor | Fbaile96 |

## 2. Objetivo

Garantizar que todas las funcionalidades de las clases del modelo (Player, Tournament, Deck, Ubicacion) se comportan correctamente, cubriendo constructores, getters/setters y lógica de negocio.

## 3. Clases de Prueba

Las clases de prueba se encuentran en el paquete:
`src/test/java/Torneos/Objetos/`

Separadas del código fuente ubicado en:
`src/main/java/Torneos/`

---

## 4. Tabla de Pruebas

### 4.1 PlayerTest

| ID | Método de prueba | Descripción | Entrada | Salida esperada | Salida real | Resultado |
|----|-----------------|-------------|---------|-----------------|-------------|-----------|
| T01 | testConstructorConId | Constructor con ID asigna todos los campos | Player(1, "Carlos García", ...) | id=1, nombre="Carlos García" | id=1, nombre="Carlos García" | ✅ CORRECTO |
| T02 | testConstructorSinId | Constructor sin ID no asigna ID | Player sin id | id=0 | id=0 | ✅ CORRECTO |
| T03 | testConstructorVacio | Constructor vacío crea valores por defecto | new Player() | id=0, nombre=null | id=0, nombre=null | ✅ CORRECTO |
| T04 | testSetNombre | setNombre actualiza el nombre | "Nuevo Nombre" | "Nuevo Nombre" | "Nuevo Nombre" | ✅ CORRECTO |
| T05 | testSetEmail | setEmail actualiza el email | "nuevo@email.com" | "nuevo@email.com" | "nuevo@email.com" | ✅ CORRECTO |
| T06 | testSetPuntosRanking | setPuntosRanking actualiza los puntos | 500 | 500 | 500 | ✅ CORRECTO |
| T07 | testSetActivo | setActivo cambia el estado | false | false | false | ✅ CORRECTO |
| T08 | testSetAdministrador | setAdministrador otorga privilegios | true | true | true | ✅ CORRECTO |
| T09 | testVerificarPasswordCorrecta | Contraseña correcta devuelve true | "pass123" | true | true | ✅ CORRECTO |
| T10 | testVerificarPasswordIncorrecta | Contraseña incorrecta devuelve false | "wrongpass" | false | false | ✅ CORRECTO |
| T11 | testVerificarPasswordCaseSensitive | Sensible a mayúsculas | "PASS123" | false | false | ✅ CORRECTO |
| T12 | testVerificarPasswordVacia | Cadena vacía devuelve false | "" | false | false | ✅ CORRECTO |
| T13 | testNicknameNoNulo | Nickname no es nulo | Player creado | not null | not null | ✅ CORRECTO |
| T14 | testPuntosRankingNoNegativos | Puntos no negativos | Player con 100 puntos | >= 0 | 100 | ✅ CORRECTO |

### 4.2 TournamentTest

| ID | Método de prueba | Descripción | Entrada | Salida esperada | Salida real | Resultado |
|----|-----------------|-------------|---------|-----------------|-------------|-----------|
| T15 | testConstructorCompleto | Constructor completo asigna todos los campos | Tournament(1, "Grand Prix",...) | id=1, nombre="Grand Prix" | id=1, nombre="Grand Prix" | ✅ CORRECTO |
| T16 | testConstructorSinId | Constructor sin ID asigna campos principales | Tournament sin id | id=0 | id=0 | ✅ CORRECTO |
| T17 | testConstructorVacio | Constructor vacío crea valores por defecto | new Tournament() | id=0, nombre=null | id=0, nombre=null | ✅ CORRECTO |
| T18 | testSetNombre | setNombre actualiza el nombre | "Nuevo Torneo" | "Nuevo Torneo" | "Nuevo Torneo" | ✅ CORRECTO |
| T19 | testSetFormato | setFormato actualiza el formato | "Legacy" | "Legacy" | "Legacy" | ✅ CORRECTO |
| T20 | testSetPremio | setPremio actualiza el premio | 1000.0f | 1000.0f | 1000.0f | ✅ CORRECTO |
| T21 | testSetMaxJugadores | setMaxJugadores actualiza el máximo | 64 | 64 | 64 | ✅ CORRECTO |
| T22 | testSetInvitacion | setInvitacion actualiza el flag | true | true | true | ✅ CORRECTO |
| T23 | testNombreNoNulo | Nombre no es nulo | Tournament creado | not null | not null | ✅ CORRECTO |
| T24 | testMaxJugadoresPositivo | Máximo de jugadores positivo | 32 | > 0 | 32 | ✅ CORRECTO |
| T25 | testPremioNoNegativo | Premio no negativo | 500.0 | >= 0 | 500.0 | ✅ CORRECTO |
| T26 | testFechaInicioNoNula | Fecha inicio no nula | Tournament creado | not null | not null | ✅ CORRECTO |
| T27 | testFechaFinNoNula | Fecha fin no nula | Tournament creado | not null | not null | ✅ CORRECTO |

### 4.3 DeckTest

| ID | Método de prueba | Descripción | Entrada | Salida esperada | Salida real | Resultado |
|----|-----------------|-------------|---------|-----------------|-------------|-----------|
| T28 | testConstructorConId | Constructor con ID asigna todos los campos | Deck(1, "Deck Rojo",...) | id=1, nombre="Deck Rojo" | id=1, nombre="Deck Rojo" | ✅ CORRECTO |
| T29 | testConstructorSinId | Constructor sin ID no asigna ID | Deck sin id | id=0 | id=0 | ✅ CORRECTO |
| T30 | testConstructorVacio | Constructor vacío crea valores por defecto | new Deck() | id=0, nombre=null | id=0, nombre=null | ✅ CORRECTO |
| T31 | testSetNombre | setNombre actualiza el nombre | "Deck Verde" | "Deck Verde" | "Deck Verde" | ✅ CORRECTO |
| T32 | testSetCartasTotales | setCartasTotales actualiza el número | 75 | 75 | 75 | ✅ CORRECTO |
| T33 | testSetPorcentajeTierras | setPorcentajeTierras actualiza el % | 40 | 40 | 40 | ✅ CORRECTO |
| T34 | testSetValido | setValido actualiza la validez | false | false | false | ✅ CORRECTO |
| T35 | testSetPlayerId | setPlayerId asigna el jugador | 5 | 5 | 5 | ✅ CORRECTO |
| T36 | testSetPlayerNickname | setPlayerNickname asigna nickname | "NuevoJugador" | "NuevoJugador" | "NuevoJugador" | ✅ CORRECTO |
| T37 | testNombreNoNulo | Nombre no es nulo | Deck creado | not null | not null | ✅ CORRECTO |
| T38 | testCartasTotalesPositivo | Cartas totales positivo | 60 | > 0 | 60 | ✅ CORRECTO |
| T39 | testPorcentajeTierrasRango | Porcentaje entre 0 y 100 | 33 | 0-100 | 33 | ✅ CORRECTO |
| T40 | testFechaEnvioNoNula | Fecha envío no nula | Deck creado | not null | not null | ✅ CORRECTO |

### 4.4 UbicacionTest

| ID | Método de prueba | Descripción | Entrada | Salida esperada | Salida real | Resultado |
|----|-----------------|-------------|---------|-----------------|-------------|-----------|
| T41 | testConstructorConId | Constructor con ID asigna todos los campos | Ubicacion(1, "Magic Store",...) | id=1, nombre="Magic Store" | id=1, nombre="Magic Store" | ✅ CORRECTO |
| T42 | testConstructorSinId | Constructor sin ID no asigna ID | Ubicacion sin id | id=0 | id=0 | ✅ CORRECTO |
| T43 | testConstructorVacio | Constructor vacío crea valores por defecto | new Ubicacion() | id=0, nombre=null | id=0, nombre=null | ✅ CORRECTO |
| T44 | testSetNombre | setNombre actualiza el nombre | "Nuevo Local" | "Nuevo Local" | "Nuevo Local" | ✅ CORRECTO |
| T45 | testSetCiudad | setCiudad actualiza la ciudad | "Barcelona" | "Barcelona" | "Barcelona" | ✅ CORRECTO |
| T46 | testSetDireccion | setDireccion actualiza la dirección | "Avenida Nueva 20" | "Avenida Nueva 20" | "Avenida Nueva 20" | ✅ CORRECTO |
| T47 | testSetCodigoPostal | setCodigoPostal actualiza el código | 28080 | 28080 | 28080 | ✅ CORRECTO |
| T48 | testSetPrecioAlquiler | setPrecioAlquiler actualiza el precio | 300.0 | 300.0 | 300.0 | ✅ CORRECTO |
| T49 | testSetEsTienda | setEsTienda actualiza el flag | false | false | false | ✅ CORRECTO |
| T50 | testNombreNoNulo | Nombre no es nulo | Ubicacion creada | not null | not null | ✅ CORRECTO |
| T51 | testPrecioAlquilerNoNegativo | Precio no negativo | 150.0 | >= 0 | 150.0 | ✅ CORRECTO |
| T52 | testCiudadNoNula | Ciudad no es nula | Ubicacion creada | not null | not null | ✅ CORRECTO |
| T53 | testCodigoPostalPositivo | Código postal positivo | 50001 | > 0 | 50001 | ✅ CORRECTO |

---

## 5. Resumen

| Clase | Total tests | Correctos | Incorrectos |
|-------|-------------|-----------|-------------|
| PlayerTest | 14 | 14 | 0 |
| TournamentTest | 13 | 13 | 0 |
| DeckTest | 13 | 13 | 0 |
| UbicacionTest | 13 | 13 | 0 |
| **TOTAL** | **53** | **53** | **0** |
