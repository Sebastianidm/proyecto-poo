🚗 Proyecto POO - DSY1102
¡Bienvenidos al repositorio oficial del proyecto! Este es nuestro espacio de trabajo centralizado para la asignatura de Desarrollo Orientado a Objetos.

👩‍💻 Integrantes del Equipo
Sebastián Díaz (Líder de Proyecto / Controlador)

Bairon

Sofía

Dary

🛠️ Stack de Tecnologías
Lenguaje: Java 8+

IDE: Apache NetBeans

Interfaz Gráfica: Java Swing (GUI)

Base de Datos: MySQL

Conexión: JDBC

🚀 ¡Comenzando! (Instrucciones para Colaborar)
Para que podamos trabajar de forma ordenada y profesional, seguiremos un flujo de trabajo basado en ramas y Pull Requests (PRs).

Regla de Oro: 🛑 NUNCA se debe subir código directamente a la rama main. 🛑

1. Configuración Inicial (Solo una vez)
Instala Git: Si aún no lo tienes, descárgalo desde git-scm.com.

Clona el Repositorio: Abre tu terminal o Git Bash en la carpeta donde guardas tus proyectos y clona este repositorio:

Bash

git clone https://github.com/Sebastianidm/proyecto-poo.git
Abre el Proyecto en NetBeans:

Abre tu NetBeans.

Ve a File > Open Project...

Navega y selecciona la carpeta proyecto-poo que acabas de clonar.

¡Listo! NetBeans reconocerá el proyecto y su estructura.

2. Flujo de Trabajo Diario (Cada vez que programes)
Sigue estos 6 pasos CADA VEZ que vayas a añadir una nueva función o arreglar algo:

PASO 1: Sincroniza tu main
Asegúrate de tener siempre la última versión del proyecto antes de empezar.

Bash

# Ve a la rama principal
git checkout main

# Descarga los últimos cambios que otros hayan subido
git pull origin main
PASO 2: Crea tu Propia Rama
Nombra tu rama de forma descriptiva (ej. sofia-crear-ventana-login)

Bash

# Crea tu rama nueva y salta a ella
git checkout -b [nombre-de-tu-rama]
PASO 3: ¡Programa!
Este es tu momento. Abre NetBeans, haz tu magia, crea tus clases, diseña tus ventanas, etc.

PASO 4: Guarda tus Cambios (Commit)
Una vez que termines una parte de tu tarea, guárdala en Git.

Bash

# Añade todos tus archivos nuevos o modificados
git add .

# Guarda los cambios con un mensaje claro
git commit -m "Un mensaje que describa lo que hiciste"
PASO 5: Sube tu Rama a GitHub
Sube tu rama personal (con tus commits) a la nube.

Bash

# Sube tu rama a GitHub
git push -u origin [nombre-de-tu-rama]
PASO 6: Crea un Pull Request (PR)
Este es el paso final. Estás pidiendo que tus cambios se incluyan en el proyecto principal.

Ve a la página del repositorio en GitHub: https://github.com/Sebastianidm/proyecto-poo

Verás un aviso amarillo con tu rama. Haz clic en el botón verde "Compare & pull request".

Escribe un título y una descripción de tus cambios.

En la sección "Reviewers" (Revisores) a la derecha, asigna a Sebastián.

Haz clic en "Create pull request".

¡No empieces una nueva tarea hasta que tu PR sea aprobado y fusionado! Si necesitas hacer cambios, Sebastián te dejará comentarios en el PR.
