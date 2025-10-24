import threading
import time

# Funcion que ejecutara el hilo
def tarea(id_hilo: int, tiempo_dormir: int) -> None :
    print(f"Hilo {id_hilo} Comenenzando")
    time.sleep(tiempo_dormir)
    print(f"Hilo {id_hilo} terminado")

# Instanciar los hilos
hilo1 = threading.Thread(target=tarea, args=(1, 3))
hilo2 = threading.Thread(target=tarea, args=(2, 3))

hilo1.start()
hilo2.start()

# Espera a que los hilo termine y luego ejecuta el siguiente
hilo1.join()
hilo2.join()

print("Programa terminado")