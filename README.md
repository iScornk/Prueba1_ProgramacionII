# Prueba Unidad 1 Programación II

**Autor:** Sebastián Enrique Cornejo Chanqueo

**Profesora:** Carolina Desiree Tapia Bahamonde

**Curso:** Programación II

**Unidad:** Fundamentos de Kotlin y Android

## 1. Introducción y Propósito
El presente documento detalla la construcción de una aplicación móvil para dispositivos Android orientada a la toma de pedidos en un establecimiento gastronómico chileno. La solución permite al personal de servicio gestionar las comandas de los platillos principales ('Pastel de Choclo' y 'Cazuela de Vacuno') de forma eficiente, integrando cálculos automáticos de propinas y un sistema dinámico de facturación.

## 2. Contexto y Requerimientos
Se requiere una herramienta que automatice el cálculo de pedidos y permita al cliente visualizar el desglose total de su cuenta.

**Requerimientos Técnicos Implementados:**
* **Arquitectura:** Separación estricta de lógica (clases de modelo) e interfaz (Activity).
* **Navegación:** Implementación de flujos de trabajo mediante múltiples Activities vinculadas por Intents.
* **Diseño:** Uso de ConstraintLayout para una interfaz responsiva y botones personalizados.
* **Moneda:** Aplicación de NumberFormat con localización 'es-CL' para pesos chilenos.

## 3. Explicación del Código

### 3.1 Clases de Modelo
Se creó un paquete independiente denominado 'modelo'. La clase 'CuentaMesa' actúa como el núcleo lógico, gestionando una lista de productos y aplicando los métodos de cálculo para propinas del 10% y totales.

### 3.2 Navegación y Descuentos
Al presionar el botón de pagar, se utiliza un Intent para transferir el total a la PagoActivity. En esta pantalla, se implementó una lógica reactiva que aplica un 15% de descuento automático cuando el usuario selecciona 'Efectivo' como método de pago.

## 4. Evidencia de Funcionamiento

https://github.com/user-attachments/assets/137fca19-66e4-4d12-9eb8-4f4d7a01079e

