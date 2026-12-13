# Proyecto-final-Novashopx
# 🛒 NOVASHOP
## Sistema de Gestión de Productos, Inventario y Pedidos

### 🎓 INFORMACIÓN ACADÉMICA

- **Universidad:** Universidad Internacional del Ecuador (UIDE)
- **Carrera:** Ingeniería en Sistemas de la Información
- **Asignatura:** Programación Orientada a Objetos
- **Paralelo:** 1-SIN-3A
- **Docente:** Héctor Guillermo Avalos Silva
- **Estudiante:** Denzel Bruce Ango Rodríguez
- **Fecha:** 13 de diciembre de 2026
- **Proyecto:** Trabajo final individual

---

## 📖 1. INTRODUCCIÓN

NovaShop es un sistema de gestión comercial desarrollado en Java que permite administrar productos, consultar inventarios y registrar pedidos.

El proyecto integra conocimientos de programación orientada a objetos, colecciones, interfaces, servicios web REST y serialización JSON.

Fue desarrollado utilizando Apache NetBeans y Spring Boot.

El sistema cuenta con ocho servicios web que permiten realizar diferentes operaciones relacionadas con la administración comercial.

---

## 🎯 2. OBJETIVO GENERAL

Desarrollar un sistema de gestión comercial utilizando Java y los principios de programación orientada a objetos, implementando servicios web REST para administrar productos, inventarios y pedidos.

### Objetivos específicos

- Aplicar los principios de programación orientada a objetos.
- Implementar clases, objetos, atributos y métodos.
- Utilizar interfaces para organizar el código.
- Implementar ocho servicios web REST.
- Utilizar JSON para intercambiar información.
- Gestionar productos e inventarios.
- Registrar y consultar pedidos.

---

## 💻 3. TECNOLOGÍAS UTILIZADAS

| Tecnología | Utilización |
|---|---|
| Java | Desarrollo del sistema |
| Apache NetBeans | Entorno de programación |
| Spring Boot | Desarrollo de servicios web |
| Maven | Gestión del proyecto |
| JSON | Intercambio de información |
| GitHub | Almacenamiento del código |
| REST | Comunicación mediante servicios web |

---

## ⚙️ 4. FUNCIONALIDADES PRINCIPALES

NovaShop permite:

✅ Registrar productos.

✅ Consultar productos disponibles.

✅ Buscar productos mediante su identificador.

✅ Actualizar información de productos.

✅ Eliminar productos.

✅ Consultar el inventario.

✅ Registrar pedidos.

✅ Consultar pedidos.

✅ Validar información ingresada.

✅ Intercambiar datos mediante JSON.

---

## 🌐 5. SERVICIOS WEB IMPLEMENTADOS

El proyecto contiene ocho servicios web REST.

| N.º | Método HTTP | Endpoint | Funcionalidad |
|---|---|---|---|
| 1 | GET | /productos | Consultar productos |
| 2 | GET | /productos/{id} | Buscar producto por ID |
| 3 | POST | /productos | Registrar producto |
| 4 | PUT | /productos/{id} | Actualizar producto |
| 5 | DELETE | /productos/{id} | Eliminar producto |
| 6 | GET | /pedidos | Consultar pedidos |
| 7 | POST | /pedidos | Registrar pedido |
| 8 | GET | /inventario | Consultar inventario |

### ✅ Estado de las pruebas

Los ocho servicios web fueron implementados en los controladores Java.

**Resultado de las pruebas realizadas por el desarrollador:**

- Servicios web probados: 8.
- Servicios reportados como funcionales: 8.
- Formato de intercambio: JSON.
- Resultado general: satisfactorio.

Las pruebas se realizaron en el entorno local del proyecto, según la comprobación efectuada por el desarrollador.

---

## 🧩 6. PROGRAMACIÓN ORIENTADA A OBJETOS

El sistema utiliza los siguientes conceptos:

### Encapsulamiento

Los atributos de las clases Producto y Pedido son privados y se administran mediante métodos getters y setters.

### Abstracción

Se utiliza la interfaz IVenta para definir el método realizarVenta().

### Implementación de interfaces

La clase Pedido implementa la interfaz IVenta.

### Colecciones

Se utiliza ArrayList para almacenar productos y pedidos durante la ejecución del programa.

### Clases principales

- Producto.java
- Pedido.java
- IVenta.java
- NovaShop.java
- NovaShopApplication.java
- ProductoController.java
- PedidoController.java
- Main.java

---

## 📦 7. EJEMPLO DE SERIALIZACIÓN JSON

El sistema permite representar productos mediante JSON.

**Ejemplo de producto:**

- ID: 1
- Nombre: Laptop
- Precio: 800.00
- Stock: 10

**Ejemplo de pedido:**

- ID: 1
- Producto: Laptop
- Cantidad: 2
- Total: 1600.00

Estos datos pueden intercambiarse mediante los servicios REST implementados.

---

## ▶️ 8. EJECUCIÓN DEL PROYECTO

Para ejecutar NovaShop:

1. Abrir Apache NetBeans.
2. Cargar el proyecto NovaShop.
3. Comprobar las dependencias de Spring Boot.
4. Ejecutar la clase NovaShopApplication.java.
5. Esperar a que el servidor se inicie correctamente.
6. Abrir un navegador.
7. Ingresar las direcciones de los servicios web.

### Ejemplos

**Consultar productos:**

http://localhost:8080/productos

**Consultar inventario:**

http://localhost:8080/inventario

**Consultar pedidos:**

http://localhost:8080/pedidos

Para las operaciones POST, PUT y DELETE se puede utilizar Postman.

---

## 🚀 9. VISIÓN DEL FUTURO: NOVASHOP 2030

Como propuesta de evolución, NovaShop podría incorporar nuevas tecnologías.

### Inteligencia artificial

Permitiría recomendar productos y analizar las preferencias de los clientes.

### Inventario inteligente

Facilitaría el seguimiento automático de existencias.

### Aplicación móvil

Permitiría administrar productos y pedidos desde teléfonos inteligentes.

### Automatización comercial

Ayudaría a mejorar los procesos de ventas y administración.

Estas funcionalidades representan una visión futura del proyecto.

---

## 📚 10. APRENDIZAJES OBTENIDOS

Durante el desarrollo de NovaShop se fortalecieron conocimientos relacionados con:

- Programación en Java.
- Programación orientada a objetos.
- Creación de clases e interfaces.
- Utilización de colecciones.
- Desarrollo de servicios web.
- Serialización JSON.
- Manejo de errores.
- Organización del código.
- Uso de GitHub.

También se adquirió experiencia en la identificación y corrección de errores de programación.

---

## 🏆 11. CONCLUSIONES

NovaShop permitió integrar los conocimientos adquiridos durante las ocho semanas de la asignatura Programación Orientada a Objetos.

Se desarrolló un sistema que permite administrar productos, consultar inventarios y gestionar pedidos mediante Java y servicios web REST.

La implementación de ocho servicios web permitió aplicar conceptos de comunicación entre aplicaciones y representación de información mediante JSON.

El proyecto demuestra la importancia de organizar correctamente el código y aplicar los principios de programación orientada a objetos.

Como mejora futura, se propone incorporar una base de datos, autenticación de usuarios y nuevas funcionalidades comerciales.

---

## 👨‍💻 12. AUTOR

**Denzel Bruce Ango Rodríguez**

Ingeniería en Sistemas de la Información

Universidad Internacional del Ecuador

**Asignatura:** Programación Orientada a Objetos

**Docente:** Héctor Guillermo Avalos Silva

**Fecha:** 13 de diciembre de 2026

---

### ⭐ NOVASHOP

**Proyecto académico desarrollado con Java, Spring Boot y servicios web REST.**
