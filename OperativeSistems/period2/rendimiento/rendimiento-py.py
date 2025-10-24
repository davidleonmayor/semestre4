import math
import platform
import threading
import time
import sys
import psutil

def print_system_info():
    print("\nInformación del sistema:")
    print(f"Sistema operativo: {platform.system()}")
    print(f"Arquitectura: {platform.machine()}")
    print(f"Número de CPUs: {psutil.cpu_count(logical=True)}")
    print(f"Versión de Python: {platform.python_version()}")
    mem = psutil.virtual_memory()
    print(f"Memoria total: {round(mem.total / (1024 ** 2))} MB")

def benchmark_cpu():
    iteraciones = 100_000_000
    start = time.time()
    for i in range(iteraciones):
        _ = math.sqrt(i * math.sqrt(i))
    elapsed = (time.time() - start) * 1000  # ms
    return iteraciones / elapsed

def benchmark_memory():
    iteraciones = 100_000_000
    start = time.time()
    data = [iteraciones - i for i in range(iteraciones)]
    elapsed = time.time() - start
    return iteraciones / elapsed / 1_000_000

def worker(i, done_list):
    _ = math.sqrt(i)
    done_list[i] = True

def benchmark_threads():
    iteraciones = 1_000_000
    start = time.time()
    done_list = [False] * iteraciones
    threads = []
    for i in range(iteraciones):
        t = threading.Thread(target=worker, args=(i, done_list))
        t.start()
        threads.append(t)
    for t in threads:
        t.join()
    elapsed = time.time() - start
    if elapsed == 0:
        return 0
    return int(iteraciones / elapsed / 1000)  # threads por ms

def main():
    print("=== Evaluador de Rendimiento ===")
    print_system_info()

    print("\nSeleccione el modo de ejecución:")
    print("1. Sin hilos")
    print("2. Con hilos")
    opcion = input("Opción: ")

    if opcion == '1':
        print("\n--- Ejecución sin hilos ---")
        start = time.time()
        cpu_score = benchmark_cpu()
        mem_score = benchmark_memory()
        elapsed = time.time() - start
        print(f"Puntuación CPU: {cpu_score:.2f}")
        print(f"Puntuación Memoria: {mem_score:.2f}")
        print(f"Tiempo total: {elapsed:.2f} s")

    elif opcion == '2':
        print("\n--- Ejecución con hilos ---")
        start = time.time()
        thread_score = benchmark_threads()
        elapsed = time.time() - start
        print(f"Puntuación de Threads: {thread_score} threads/ms")
        print(f"Tiempo total: {elapsed:.2f} s")

    else:
        print("Opción no válida.")

if __name__ == "__main__":
    main()
