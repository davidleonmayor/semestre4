'''
- Sin hilos, el proceso se ejecuta de forma secuencial, lo que significa que cada número se evalúa uno tras otro.
- Con hilos, el proceso se divide en múltiples subprocesos, permitiendo que varios números se evalúen simultáneamente.
'''

'''
Tiempo de ejecución sin hilos.
    - [0.5628795623779297, 0.5952775478363037, 0.6486313343048096, 0.7202978134155273, 0.6924240589141846, 0.6399545669555664, 0.6757688522338867, 0.6283228397369385, 0.577101469039917, 0.6389927864074707]
    - Promedio: 0.6539788246154785 segundos

Tiempo de ejecución con 1 hilo.
    - [0.5566582679748535, 0.5962285995483398, 0.549450159072876, 0.5552184581756592, 0.5626406669616699, 0.5507519245147705, 0.5831313133239746, 0.5691182613372803, 0.553718090057373, 0.5823514461517334]
    - promedio: 0.5659267187118531 segundos

Tiempo de ejecución con 2 hilos.
    - [1.584348440170288, 1.4660656452178955, 1.4831697940826416, 1.4795734882354736, 1.4392571449279785, 1.553821325302124, 1.46443510055542, 1.4443585872650146, 1.470282793045044, 1.4592621326446533], promedio: 1.4844574451446533 segundos
'''

import time
import threading

time_start = time.time()

def es_primo(n: int):
    if n <= 1:
        return False
    for i in range(2, int(n**0.5) + 1):
        if n % i == 0:
            return False
    return True

def lista_primos(inicial: int, final: int):
    for i in range(inicial, final):
        if es_primo(i):
            print(f"Primo: {i}")


timpos_de_ejecucion = []

# Sin hilos
# itera 10 veces y imprime el tiempo que toma lista_primos
# suma = 0
# for i in range(10):
#     print(f"Iteración {i + 1}:")
#     time_start = time.time()
#     lista_primos(1, 100000)
#     end_time = time.time()
#     tiempo = end_time - time_start
#     suma += tiempo
#     timpos_de_ejecucion.append(tiempo)
#     print(f"Tiempo de ejecución: {tiempo} segundos")

# # # tiempos
# print(f"\nTiempos de ejecución: {timpos_de_ejecucion}, promedio: {suma / len(timpos_de_ejecucion)} segundos")

# Con un hilo
# for i in range(10):
#     print(f"Iteración {i + 1}: ")
#     time_start = time.time()
    
#     # Crear y ejecutar el hilo
#     hilo1 = threading.Thread(target=lista_primos, args=(1, 100_000,))
#     hilo1.start()
#     hilo1.join()  # Esperar a que el hilo termine
    
#     end_time = time.time()
#     tiempo_ejecucion = end_time - time_start
#     timpos_de_ejecucion.append(tiempo_ejecucion)
#     print(f"Tiempo de ejecución: {tiempo_ejecucion} segundos")

# # Mostrar los tiempos
# print(f"\nTiempos de ejecución: {timpos_de_ejecucion}, promedio: {sum(timpos_de_ejecucion) / len(timpos_de_ejecucion)} segundos")

# con dos hilos
for i in range(10):
    print(f"Iteración {i + 1}: ")
    time_start = time.time()

    hilo1 = threading.Thread(target=lista_primos, args=(1, 9,))
    hilo2 = threading.Thread(target=lista_primos, args=(50_001, 100_000,))
    hilo1.start()
    hilo2.start()
    hilo1.join()
    hilo2.join()

    end_time = time.time()
    tiempo_ejecucion = end_time - time_start
    timpos_de_ejecucion.append(tiempo_ejecucion)
    print(f"Tiempo de ejecución: {tiempo_ejecucion} segundos")

# # Mostrar los tiempos
print(f"\nTiempos de ejecución: {timpos_de_ejecucion}, promedio: {sum(timpos_de_ejecucion) / len(timpos_de_ejecucion)} segundos")

# time_start = time.time()
# hilo1 = threading.Thread(target=lista_primos, args=(1000,))
# hilo2 = threading.Thread(target=lista_primos, args=(1000,))
# hilo1.start()
# hilo2.start()
# hilo1.join()
# hilo2.join()
# end_time = time.time()
# tiempo_ejecucion = end_time - time_start
# timpos_de_ejecucion.append(tiempo_ejecucion)
# print(f"Tiempo de ejecución: {tiempo_ejecucion} segundos")