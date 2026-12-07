# Requisitos de Sistema (HUs)
## Como usuario quiero consultar los puntos de agua que tengo cercanos
Cualquier persona, haya iniciado sesión o no, puede ver desde la pantalla de inicio un mapa centrado en el barrio de El Llano (Gijón) con las fuentes disponibles, es decir, las fuentes que están operativas. El mapa incluye una leyenda que explica los símbolos utilizados.

Al seleccionar una fuente se muestran su nombre, su ubicación y la fecha de su última revisión (o una indicación de que nunca ha sido revisada).

## Como usuario quiero poder registrarme en emaApp
Una persona sin cuenta puede registrarse indicando su nombre, su correo electrónico y una contraseña, que debe escribir dos veces. El correo no puede estar ya registrado por otra persona. La contraseña debe tener al menos 8 caracteres y combinar letras, números y caracteres especiales (por ejemplo, @ o !).

Si algún dato no es válido (contraseñas que no coinciden, contraseña poco segura o correo ya utilizado), se le informa del problema para que lo corrija. Quien se registra queda con el perfil de usuario ciudadano. Junto al botón de registro siempre se ofrece la opción de iniciar sesión para quien ya tiene cuenta.

## Como usuario quiero poder iniciar y cerrar sesión en emaApp
Un usuario registrado puede iniciar sesión con su correo y su contraseña para acceder a las funciones que le corresponden según su perfil (ciudadano, empleado de la EMA o administrador). Cada perfil llega a su pantalla principal: el ciudadano y el administrador, a su mapa de puntos de agua; el empleado, a su ruta. Solo las cuentas activas pueden entrar.

Si las credenciales no son correctas, el mensaje es siempre el mismo («Login incorrecto, revise su usuario/contraseña») y no revela si lo erróneo es la contraseña o la existencia de la cuenta. A partir del tercer intento fallido consecutivo la cuenta se bloquea temporalmente: 1 minuto tras el tercero, 2 tras el cuarto, 4 tras el quinto, y así duplicando el tiempo con cada nuevo fallo. Mientras dura el bloqueo se informa del tiempo que queda. Un inicio de sesión correcto reinicia la cuenta de fallos.

Una vez dentro, las opciones «Registro» e «Inicio de sesión» del menú se sustituyen por «Salir de sesión», y cada perfil solo ve las opciones que le corresponden. Al cerrar la sesión se vuelve a la parte pública y nadie que use el mismo equipo puede continuar con las credenciales anteriores.

## Como usuario quiero poder añadir, eliminar y obtener mis puntos de agua favoritos
Cada usuario registrado tiene una única lista de puntos de agua favoritos. Puede añadir un punto a la lista, acompañándolo opcionalmente de una nota personal; consultar o modificar esa nota; ver cuándo lo añadió; eliminarlo de la lista; y consultar la lista completa con la nota de cada punto. Un mismo punto no puede aparecer dos veces en la lista, y cada usuario solo puede ver y modificar la suya.

En su pantalla principal, el usuario ve en el mapa las fuentes operativas y sus favoritos, diferenciados por tipo de marcador y color, con su significado en la leyenda. Desde el menú puede filtrar el mapa para ver todos los puntos, solo las fuentes operativas o solo sus favoritos.

## Como empleado de la EMA quiero consultar la ruta que tengo asignada, así como el detalle de los puntos de agua que la componen
Cada equipo tiene asignadas rutas de inspección formadas por puntos de agua. Una ruta se revisa con una periodicidad determinada, contada en días desde su fecha de inicio. Un punto tiene la revisión vencida cuando su última revisión es anterior a esa periodicidad o cuando nunca ha sido revisado.

Al iniciar sesión, el empleado accede a su pantalla «Mi ruta», donde ve sobre un mapa el nombre de la ruta de su equipo y sus puntos de agua, distinguiendo los que tienen la revisión al día de los que la tienen vencida. Al seleccionar un punto ve sus últimas mediciones (cinco por defecto, pudiendo elegir cuántas). Los puntos de la ruta pueden filtrarse y ordenarse por la fecha de su última revisión, por su estado de revisión y por los valores de su última medición (por ejemplo, cloro libre entre dos valores).

## Como empleado de la EMA quiero abrir una incidencia
El empleado puede comunicar una incidencia sobre un punto de agua de su ruta, ya sea desde el propio punto o desde el menú (eligiendo entonces el punto afectado). Debe indicar un título que la describa, un tipo (salubridad, distribución u otra) y una descripción de no más de 500 caracteres; si algún dato no es válido, se le avisa para que lo corrija. La incidencia se crea en estado ABIERTA y queda a cargo del administrador, a la espera de ser asignada.

Para un mismo punto de agua solo puede haber una incidencia sin cerrar abierta en los tres días naturales anteriores: los avisos posteriores se añaden como comentario a la primera, se informa al empleado de la referencia de la incidencia existente y se le permite consultarla y comentarla. El empleado puede consultar y comentar siempre las incidencias que ha creado, aunque estén asignadas a otra persona. Tras crear la incidencia, se le lleva al listado de sus incidencias.

## Como empleado de la EMA quiero listar las incidencias que se me han asignado
Desde la opción «Mis incidencias», el empleado ve las incidencias que ha creado o que tiene asignadas. Por defecto se muestran las que no están cerradas, aunque también puede ver las cerradas. Puede filtrarlas entre asignadas y creadas, y por estado, tipo y punto de agua, y ordenarlas por fecha de creación o de último cambio de estado.

Cada incidencia aparece con un resumen (punto afectado, tipo, estado, autor y antigüedad). Al seleccionarla se accede a su detalle completo, con sus comentarios y su historial de eventos.

## Como empleado de la EMA quiero gestionar el estado de mis incidencias asignadas
En el detalle de una incidencia asignada a él y en estado ASIGNADA, el empleado dispone de la opción «Gestionar», que le permite:
- Pedir más información al autor mediante un comentario: la incidencia pasa a PENDIENTE_RESPUESTA.
- Cerrarla definitivamente aportando obligatoriamente un comentario de resolución: la incidencia pasa a CERRADA, sin pasar por PENDIENTE_RESPUESTA. Antes de cerrarla se le pide confirmación, porque una incidencia cerrada no puede reabrirse ni admite nuevos comentarios.

Cualquier otro cambio de estado no está permitido. Todo cambio de estado, asignación o reasignación queda registrado indicando qué cambió, quién lo hizo y cuándo.

## Como empleado de la EMA quiero aportar comentarios a una incidencia
Mientras una incidencia está en estado ASIGNADA o PENDIENTE_RESPUESTA, pueden comentarla el empleado al que está asignada, quien la creó y quienes han avisado de lo mismo sobre ese punto de agua. Los comentarios no pueden estar vacíos ni superar los 500 caracteres.

Al comentar, el estado cambia automáticamente en dos casos: si la incidencia está ASIGNADA y comenta el empleado asignado, pasa a PENDIENTE_RESPUESTA; si está PENDIENTE_RESPUESTA y comenta quien la creó, vuelve a ASIGNADA.

El detalle de la incidencia muestra el histórico completo, con los comentarios y los eventos (cambios de estado, asignaciones y reasignaciones), con su contenido, autor, fecha y hora. Comentarios y eventos se distinguen claramente por su aspecto. Cuando la incidencia no admite comentarios, el sistema de comentarios aparece deshabilitado.

## Como empleado de la EMA quiero añadir una medición a un punto de agua
El empleado puede registrar una medición de un punto de agua de su ruta, desde el propio punto en «Mi ruta» o desde el menú (eligiendo el punto). La medición incluye cloro libre, turbidez, pH, conductividad y, opcionalmente, observaciones. Queda registrada con la fecha y hora en que se hizo y con el empleado que la efectuó, y actualiza la fecha de la última revisión del punto. Al terminar, se le lleva a «Mi ruta», donde ve reflejada la nueva fecha.

Cada parámetro tiene un rango aceptable y un rango admisible (todos los límites son inclusivos):

| Parámetro | Rango aceptable | Rango admisible | Unidad |
|---|---|---|---|
| Cloro libre residual | 0,2 a 1,0 | 0 a 5 | mg/L |
| Turbidez | 0 a 5 | 0 a 1000 | UNF |
| pH | 6,5 a 9,5 | 0 a 14 | — |
| Conductividad | 0 a 2500 | 0 a 10000 | µS/cm a 20 °C |

Un valor fuera del rango admisible es imposible y la medición se rechaza, informando al empleado de los valores que debe corregir. Un valor admisible pero fuera del rango aceptable se registra igualmente y el sistema abre automáticamente una incidencia de salubridad en ese punto, avisando al empleado de que se ha creado. Si ya existía una incidencia reciente sobre ese punto (misma regla de los tres días de «abrir una incidencia»), se le indica su referencia y puede comentarla.

## Como empleado de la EMA quiero solicitar permisos y vacaciones
Cada empleado dispone de 30 días naturales de vacaciones al año y de 12 días de asuntos propios. Desde la opción «Permisos > Solicitar» del menú, el empleado ve cuántos días le quedan en el año en curso, elige el tipo de permiso (vacaciones o asuntos propios) y los días que desea, ya sean días sueltos, rangos o una combinación de ambos; cada uno se tramita como una solicitud independiente. Si el formulario tiene errores, se le muestran para que los corrija.

La concesión es automática si se cumplen las tres condiciones siguientes:
- El periodo solicitado no coincide con otro permiso ya concedido al mismo empleado.
- El empleado tiene días suficientes del tipo solicitado en el año natural correspondiente.
- Al menos una persona de su mismo equipo está disponible durante todo el periodo, de modo que la ruta del equipo quede cubierta.

Si alguna no se cumple, la solicitud se deniega indicando el motivo concreto. Tras solicitarla, se le lleva al listado de sus permisos, donde aparece con su estado (CONCEDIDO o DENEGADO) y, si procede, el motivo de la denegación.

## Como empleado de la EMA quiero ver los permisos y las vacaciones que tengo solicitados
Desde «Permisos > Consultar», el empleado ve sus permisos concedidos, denegados o revocados, por defecto los del año en curso, con su estado y el motivo de denegación cuando proceda, y los días que le restan de cada tipo.

Junto al listado se muestra un calendario, por defecto del mes actual y con posibilidad de elegir cualquier mes pasado o futuro. Marca con colores distintos los días de trabajo (con sus horas), los fines de semana, los permisos y las vacaciones. Los empleados trabajan de lunes a viernes con el mismo horario todos los días: jornada completa de 8 horas o media de 4. Los días cubiertos por un permiso concedido no cuentan como laborables.

## Como administrador quiero consultar los puntos de agua del sistema
Al iniciar sesión, el administrador llega a «Puntos de agua», donde ve en un mapa todos los puntos del sistema con marcadores diferenciados. Los colores indican su estado y la ruta a la que pertenecen, y la leyenda explica colores y símbolos. Al seleccionar un punto se muestran su nombre, su ubicación, su estado, la fecha de su última revisión y su ruta.

El administrador puede filtrar el mapa por ruta, equipo, empleado asignado, tipo de punto, fecha de revisión, si tiene incidencias sin cerrar y si tiene la revisión vencida.

## Como administrador quiero crear/eliminar rutas y añadirles puntos de agua
Desde la opción «Rutas», el administrador ve el listado de todas las rutas. Puede crear una indicando su nombre, su equipo, su periodicidad de revisión y su fecha de inicio, y añadirle puntos de agua que no pertenezcan a otra ruta. Una ruta puede tener como máximo 15 puntos.

Cada ruta del listado permite editarla, para añadir o quitar puntos o asignarla a otro equipo, o eliminarla previa confirmación. El sistema informa de los problemas que puedan surgir: superar los 15 puntos, añadir un punto que ya pertenece a otra ruta, o eliminar una ruta que todavía tiene puntos (primero hay que quitárselos).

## Como administrador quiero crear/eliminar equipos y asignar/desasignar empleados de la EMA
Desde la opción «Equipos», el administrador ve el listado de todos los equipos, con sus integrantes y las rutas que tienen asignadas. Puede crear un equipo indicando su nombre y eligiendo a sus integrantes entre los empleados que no pertenecen a ningún otro equipo. Un empleado no puede estar en dos equipos y una ruta no puede estar asignada a más de un equipo.

Cada equipo del listado permite editarlo, para asignar empleados sin equipo o desasignar a alguno de los actuales (siempre que quede al menos uno), o eliminarlo. Antes de eliminarlo se pide confirmación y se advierte de que todos sus miembros quedarán sin equipo. Un equipo con rutas asignadas no puede eliminarse. El sistema informa de los problemas que puedan surgir, como un nombre de equipo repetido, quitar al último integrante o eliminar un equipo con rutas.

## Como administrador quiero asignar una incidencia a un empleado de la EMA
Una incidencia recién creada está ABIERTA y a cargo del administrador, a la espera de asignarse al empleado adecuado. Desde la opción «Incidencias», el administrador ve el listado de todas las del sistema. Por defecto se muestran las ABIERTAS, pendientes de asignación, y puede filtrarlas por estado, tipo, punto de agua, equipo y rango de fechas.

Al seleccionar una incidencia ve su detalle, con sus comentarios y su historial de eventos, incluidas las asignaciones y reasignaciones. Si está ABIERTA se ofrece «Asignar» y si está ASIGNADA, «Reasignar»; en ambos casos elige entre los empleados de la EMA. Al confirmar, la incidencia pasa a ASIGNADA y el cambio aparece de inmediato en su historial. En los demás estados no se puede asignar. Todas las asignaciones y reasignaciones quedan registradas para su consulta posterior.
