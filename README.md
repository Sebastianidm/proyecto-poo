# Proyecto POO: Gestor de Minimarket (DSY1102)

¡Bienvenidos al repositorio oficial del proyecto! Este es nuestro espacio de trabajo centralizado para la asignatura de **Desarrollo Orientado a Objetos**.

---

## 👥 Integrantes del Equipo

### Subtítulo: Desarrolladores de la Aplicación
* **Sebastián Díaz** 
* **Bairon Valencia**
* **Sofía Gonzalez**
* **Darynka Sau-Garcés**

---

## Instrucciones para usar el programa:

Antes de empezar:

##  Aplicaciones que Debes Tener

| Herramienta | Propósito Esencial | Notas de Instalación |
| :--- | :--- | :--- |
| **Kit de Desarrollo de Java (JDK)** | Esencial para que NetBeans pueda compilar y ejecutar código Java. | Se recomienda la versión 17 o superior. |
| **Git** | Necesario para descargar (clonar) el repositorio de GitHub y gestionar el control de versiones. | Disponible en git-scm.com. |
| **Apache NetBeans IDE** | Es el entorno de desarrollo integrado (IDE) donde abrirás y ejecutarás el proyecto. | Asegúrate de tener la versión 12.0 o superior. |

---

## Empécemos!

### Paso 1: Clonar el Repositorio de GitHub

Este paso descarga todo el código fuente del proyecto a tu computadora.

1.  **Encuentra la URL del repositorio:**
    * Ve a la página del repositorio en GitHub, haz clic en el botón **"<> Code"** y copia la **URL HTTPS**. 
2.  **Abre tu Terminal/PowerShell:**
    * Abre la línea de comandos de tu sistema.
3.  **Clona el proyecto:**
    * Navega hasta la carpeta donde deseas guardar el proyecto y usa el comando de clonación
      ```bash
      git clone [https://github.com/Sebastianidm/proyecto-poo.git](https://github.com/Sebastianidm/proyecto-poo.git).

---

### Paso 2: Abrir el Proyecto en NetBeans

Una vez clonado, abre el proyecto en tu IDE para empezar a trabajar.

1.  **Inicia NetBeans:** Abre el IDE de **Apache NetBeans**.
2.  **Abre la Carpeta:**
    * Ve a la barra de menú superior: **File** (Archivo) $\rightarrow$ **Open Project** (Abrir Proyecto).
3.  **Selecciona el Proyecto:**
    * Navega hasta la carpeta que acabas de descargar con `git clone` (la carpeta principal del proyecto, ej. `proyecto-poo`).
    * Selecciona esta carpeta y haz clic en el botón **Open Project**.

> 💡 **Tip de Proyecto Java Simple:**
> Si el proyecto es "Java simple", NetBeans buscará el archivo de configuración del proyecto (`project.xml` dentro de la subcarpeta `nbproject`) o te pedirá crearlo si no existe.

---

### Paso 3: Configurar el Proyecto (Establecer Clase Principal)

Si el proyecto es muy básico o el IDE no lo detecta automáticamente, necesitas indicarle a NetBeans que el punto de inicio de tu programa es la clase principal que contiene el método `main`.

1.  **Acceder a Propiedades del Proyecto:**
    * Haz clic **derecho** sobre el nombre del proyecto en la ventana **"Projects"** (Proyectos).
    * Selecciona **Properties** (Propiedades) en el menú contextual.

2.  **Seleccionar Categoría Ejecutar:**
    * En la lista de categorías (a la izquierda), selecciona **Run** (Ejecutar). 

3.  **Establecer la Clase Principal:**
    * En el campo **"Main Class"** (Clase Principal), haz clic en el botón **Browse...** (Buscar...).
    * **Busca y selecciona** la clase llamada **`main`** que se encuentra dentro del paquete **`controlador`**.
    * El campo se llenará automáticamente con el nombre completo de la clase, que es: `controlador.main`.

4.  **Guardar Configuración:**
    * Haz clic en **OK** para cerrar y guardar los cambios.

> ⚠️ **Importante:** Si este campo no está correctamente configurado, NetBeans no sabrá qué archivo ejecutar y el proyecto fallará al iniciarse.

---

### Paso 4: Construir y Ejecutar el Programa

Una vez que el proyecto está configurado y tienes la clase principal definida, puedes compilar y ejecutar la aplicación.

`Este paso es crucial para verificar que el código no tiene errores y está listo para ejecutarse.`

1.  **Construir (Build):**
    * Haz clic **derecho** en el nombre del proyecto en la ventana "Projects".
    * Selecciona **Clean and Build** (Limpiar y Construir).
    * Espera que Netbeans compile todos los archivos `.java` en archivos de clase (`.class`), asegurando que no haya errores de sintaxis o dependencia.
      La ventana de Output (Salida) debe mostrar: BUILD SUCCESSFUL

2.  **Ejecutar (Run):**
    * Haz clic **derecho** en el proyecto y selecciona **Run** (Ejecutar), **o** presiona el botón de **Play** (▶) en la barra de herramientas (atajo común: **F6**). 
    * La aplicación se iniciará y deberías ver la interfaz gráfica del Minimarket. Cualquier mensaje de texto o error aparecerá en la ventana **"Output"** (Salida) de NetBeans.

> 🎉 **¡Felicidades!** Con estos cuatro pasos, el proyecto debería estar corriendo y listo para el desarrollo.
