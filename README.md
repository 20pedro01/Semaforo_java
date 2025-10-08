# Semaforo_java

## Descripción
Proyecto de simulación de semáforos con carritos en Java.  
Incluye interfaz gráfica con imágenes para semáforos y carros, y control de movimientos sincronizados.  
Todas las rutas de imágenes son **relativas**, por lo que el proyecto funciona al clonar sin necesidad de ajustar rutas.

---

## Requisitos
- Java JDK 23 o superior
- Windows (CMD) o IDE compatible con Java (Eclipse, VS Code)
- Git (para clonar el proyecto)

---

## Clonar el proyecto

```bash
git clone https://github.com/20pedro01/Semaforo_java.git
cd Semaforo_java/Semaforo_java

Compilar desde CMD

Crear la carpeta bin si no existe:
mkdir bin

Compilar todos los archivos:
javac -d bin src/controller/*.java src/view/*.java

Ejecutar la aplicación
java -cp bin view.PruebaSemaforo
Esto ejecutará la ventana principal con los semáforos y los carros en movimiento.

Notas
La carpeta bin no se sube a GitHub; solo se suben los .java y las imágenes.

Todas las imágenes están en la carpeta img y las rutas en el código son relativas, por lo que no se necesita modificar nada al clonar.
