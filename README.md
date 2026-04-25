# Práctica de Pruebas Unitarias - SmartWallet

**Nombre:** Darwin Guachamin
**Universidad:** Escuela Politécnica Nacional

## Descripción
Este proyecto consiste en la implementación de una billetera digital denominada `SmartWallet`. El sistema gestiona depósitos, retiros y lógica de negocio específica como:
* **Cashback:** 1% en depósitos superiores a $100.
* **Límites:** Saldo máximo de $5,000 para usuarios de tipo "Standard".
* **Estados:** Desactivación automática de la cuenta si el saldo llega a cero tras un retiro.

El proyecto incluye una suite de pruebas unitarias exhaustiva utilizando **JUnit 5** para garantizar la integridad de las reglas de negocio.

## Requisitos
* **Java:** Versión 17 o superior.
* **Gestor de dependencias:** Maven.

## Cómo ejecutar los tests
Para validar el funcionamiento del proyecto y ejecutar la suite de pruebas desde la terminal, sitúate en la raíz del proyecto y utiliza:

```bash
mvn test