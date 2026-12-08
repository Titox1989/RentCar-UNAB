CAR-REnt - Sistema de arriendo de vehículos con cuotas

Entorno: Apache NetBeans IDE 31, proyecto Java con Ant.
Requisito: JDK 21 o superior compatible con el IDE. No requiere base de datos ni bibliotecas externas.

Ejecución desde NetBeans:
1. Descomprimir el ZIP.
2. Abrir File > Open Project y seleccionar la carpeta CarRent.
3. Seleccionar Clean and Build y luego Run Project (F6).
4. Alternativamente, ejecutar principal/Main.java con Run File (Shift+F6).

Ejecución alternativa desde una terminal ubicada en CarRent:
java -jar dist/CarRent.jar

Operación:
Registrar clientes, ingresar arriendos con 1 a 6 cuotas y pagar cuotas pendientes.
El sistema verifica vigencia del cliente y disponibilidad del vehículo.
Los montos se expresan en pesos enteros; el residuo de la división se suma a la última cuota.

Datos iniciales de prueba:
11111111-1 Juan Perez (vigente); 22222222-2 Maria Gonzalez (vigente);
33333333-3 Pedro Soto (no vigente).
Vehículos disponibles: ABCD12, EFGH34, NPQR78. Arrendado: JKLM56.

Los datos se mantienen en ArrayList durante la ejecución y se reinician al cerrar.
Paquetes: modelo (POO), controlador (operaciones), vista (Swing y POE), principal (inicio).
