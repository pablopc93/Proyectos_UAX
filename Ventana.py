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
