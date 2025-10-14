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
