# Mi primer Hola Mundo con PySide6 — Guía paso a paso en Markdown

## 1. Voy a contruir un hola mundo usando PySide6

## 2. Objetivos:
  - Crear y activar el entorno venv
  - Instalar PySide6
  - Crear 2 clases main.py y ventana.py
  - Crear el codigo
  - Aprender QApplication, QWidgets, etc..

## 3. Requisitos
  - Estoy utilizando python 3.11
  - Como sistema operativo Windows11
  - Visual Studio como herramienta

## 4. Creación y activación del entorno virtual
  - Para crearlo usamos el comando "python -m venv venv"
  - Para activarlo venv/Scripts/activate
  - Hay que asegurarse de que tienes instalado PySide6 y la versión correcta de python

## 5. Instalación y dependencias
  - Para instalar PySide6 usamos "pip install PySide6"
  - [PySide6](https://pypi.org/project/PySide6)

## 6. Estructura 
  - <img width="403" height="288" alt="ArbolEstructura" src="https://github.com/user-attachments/assets/f3ef0cff-ab0b-491b-b454-6fded560fb1e" />
  - En la clase main se usa para instanciar y crear, tanto la QApplication como la clase Ventana
  - En la clase Ventana se asigna la información y se crea la ventana

## 7. Codigo Fuente
  - Clase Main
```python
from PySide6.QtWidgets import QApplication, QLabel, QWidget
from Ventana import Ventana

if __name__ == "__main__":
        #cada app sera una instancia de QAPP
    app = QApplication([])
        
        #creamos objeto ventana
    ventana1 = Ventana()
        #mostramos ventana por defecto con componentes oculetos
    ventana1.show()
        #iniciamos el bucle de eventos
    app.exec()
```
  - Clase Ventana
```python
from PySide6.QtWidgets import QApplication, QLabel, QWidget

class Ventana(QWidget):    
    def __init__(self):
        #llamamos al constructor de la superclase
        super().__init__()
        #asignamos el titulo de la ventana
        self.setWindowTitle("Ventana")
        
        self.setGeometry(100,100,300,200)
        #creamos etiqueta con ventana como elemento principal
        self.etiqueta1 = QLabel("Hola Mundo! ", self)
```

## 8. Ejecución y prueba
  - para ejecutar el programa desde la cmd: "python UF2_HolaMundo.py"
  - <img width="644" height="431" alt="image" src="https://github.com/user-attachments/assets/c3cecc19-efbe-432f-aa82-b140d4b84781" />
  - Dentro de la clase ventana, puedo cambiar el self.etiqueta1 = QLabel("Hola Mundo! ", self) y poner otra cosa
## 9. Problemas frecuentes y como solucionarlos
  - El interprete debe ser venv para poder crear el entorno virtual
  - ModuleNotFoundError: PySide6. --> Comprueba tu version de PySide6 con "pip list" actualiza o instala entonces PySide6, instala con "pip install PySide6"
  - Conflictos de ruta al ejecutar python desde otra carpeta. --> Comprueba que tienes una arquitectura correcta y que los importes estan bien hechos

## 10. Cierre y siguientes pasos (extensiones)
  - 
