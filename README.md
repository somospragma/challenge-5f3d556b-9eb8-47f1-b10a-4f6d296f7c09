# Aplicando Principios de POO en un Sistema de Gestión de Productos

Necesitamos desarrollar un sistema para gestionar productos en una tienda en línea. Cada producto tiene atributos como nombre, precio, stock y categoría. El sistema debe permitir la creación de productos, actualización de stock y consulta de productos por categoría. Para lograr esto, es fundamental aplicar los principios de la Programación Orientada a Objetos (POO) como herencia, polimorfismo, encapsulamiento y abstracción.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Principios de Programación Orientada a Objetos |
| **Nivel** | trainee-l3 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definir la estructura básica del sistema

**Objetivo:** Establecer las clases base y las relaciones entre ellas

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identificar los atributos y comportamientos básicos de un producto.
- Crear una clase base para representar un producto.
- Definir las relaciones entre las clases (herencia, asociación).

**Entregable:** Diagrama de clases y descripciones de las relaciones

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo los productos pueden compartir atributos y comportamientos.
- Considera cómo la herencia puede ayudar a reutilizar código.

</details>

### Fase 2: Implementar encapsulamiento y abstracción

**Objetivo:** Asegurar que los datos de los productos estén protegidos y que las operaciones sean consistentes

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Aplicar encapsulamiento para proteger los atributos de las clases.
- Definir métodos abstractos para operaciones comunes en la clase base.
- Implementar estos métodos en las clases derivadas.

**Entregable:** Código de las clases con encapsulamiento y métodos abstractos implementados

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el encapsulamiento implica hacer privados los atributos y proporcionar métodos públicos para acceder y modificarlos.
- Los métodos abstractos en la clase base aseguran que todas las clases derivadas implementen ciertas operaciones.

</details>

### Fase 3: Aplicar polimorfismo en la gestión de productos

**Objetivo:** Permitir que diferentes tipos de productos se manejen de manera uniforme

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Usar polimorfismo para tratar diferentes tipos de productos de manera uniforme.
- Crear una lista de productos que pueda contener diferentes tipos de productos.
- Implementar métodos para actualizar el stock y consultar productos por categoría.

**Entregable:** Código que demuestra el uso de polimorfismo en la gestión de productos

<details>
<summary>Pistas de conocimiento</summary>

- El polimorfismo te permite tratar objetos de diferentes clases de manera uniforme.
- Piensa en cómo puedes usar métodos de la clase base para operar sobre objetos de clases derivadas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la herencia en POO y cómo se aplica en este reto?
- **paraQueSirve**: ¿Para qué sirve el encapsulamiento en la gestión de productos?
- **comoSeUsa**: ¿Cómo se usa el polimorfismo para manejar diferentes tipos de productos?
- **erroresComunes**: ¿Qué errores comunes se pueden cometer al aplicar estos principios de POO?
- **queDecisionesImplica**: ¿Qué decisiones implica el uso de métodos abstractos en la clase base?

## Criterios de Evaluacion

- Definir correctamente las clases base y derivadas con herencia.
- Aplicar encapsulamiento para proteger los atributos de las clases.
- Definir y implementar métodos abstractos en la clase base.
- Usar polimorfismo para tratar diferentes tipos de productos de manera uniforme.
- Implementar métodos para actualizar el stock y consultar productos por categoría.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
