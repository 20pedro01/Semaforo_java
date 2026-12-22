# Simulación de semáforos en Java

Los automóviles avanzan o se detienen según el estado del semáforo. Al observar un cambio de luz se puede comprobar cómo se sincronizan los vehículos con la señal.

[Ver la demostración en TikTok](https://www.tiktok.com/@cyber_penguin777/video/7573808694014659858)

![Dos automóviles en un cruce con semáforos](capturas/cruce.png)

## Ejecución local

Con el JDK 23 o posterior, abre una terminal en la raíz del repositorio. Ejecuta el programa desde la carpeta indicada para que encuentre las imágenes.

```bash
cd Semaforo_java
javac -d bin src/controller/*.java src/view/*.java
java -cp bin view.PruebaSemaforo
```
