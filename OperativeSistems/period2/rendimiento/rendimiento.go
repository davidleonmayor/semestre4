package main

import (
	"fmt"
	"math"
	"runtime"
	"time"
)

func main() {
	fmt.Println("=== Evaluador de Rendimiento ===")
	printSystemInfo()

	var opcion int
	fmt.Println("\nSeleccione el modo de ejecución:")
	fmt.Println("1. Sin hilos")
	fmt.Println("2. Con hilos")
	fmt.Print("Opción: ")
	fmt.Scan(&opcion)

	switch opcion {
	case 1:
		fmt.Println("\n--- Ejecución sin hilos ---")
		start := time.Now()
		cpuScore := benchmarkCPU()
		memScore := benchmarkMemory()
		elapsed := time.Since(start)
		fmt.Printf("Puntuación CPU: %.2f\n", cpuScore)
		fmt.Printf("Puntuación Memoria: %.2f\n", memScore)
		fmt.Printf("Tiempo total: %s\n", elapsed)

	case 2:
		fmt.Println("\n--- Ejecución con hilos (goroutines) ---")
		start := time.Now()
		goroutineScore := benchmarkGoroutines()
		elapsed := time.Since(start)
		fmt.Printf("Puntuación de Goroutines: %d goroutines/ms\n", goroutineScore)
		fmt.Printf("Tiempo total: %s\n", elapsed)

	default:
		fmt.Println("Opción no válida.")
	}
}

func printSystemInfo() {
	fmt.Println("\nInformación del sistema:")
	fmt.Printf("Sistema operativo: %s\n", runtime.GOOS)
	fmt.Printf("Arquitectura: %s\n", runtime.GOARCH)
	fmt.Printf("Número de CPUs: %d\n", runtime.NumCPU())
	fmt.Printf("Versión de Go: %s\n", runtime.Version())
	var mem runtime.MemStats
	runtime.ReadMemStats(&mem)
	fmt.Printf("Memoria total: %v MB\n", mem.Sys/1024/1024)
}

func benchmarkCPU() float64 {
	const iteraciones = 100000000
	start := time.Now()

	for i := 0; i < iteraciones; i++ {
		_ = math.Sqrt(float64(i) * math.Sqrt(float64(i)))
	}
	elapsed := time.Since(start).Milliseconds()
	return float64(iteraciones) / float64(elapsed)
}

func benchmarkMemory() float64 {
	const iteraciones = 100000000
	start := time.Now()

	data := make([]int, iteraciones)
	for i := 0; i < iteraciones; i++ {
		data[i] = iteraciones - i
	}
	elapsed := time.Since(start).Seconds()
	return float64(iteraciones) / elapsed / 1000000
}

func benchmarkGoroutines() int {
	const iteraciones = 1000000
	start := time.Now()
	done := make(chan bool, iteraciones)

	for i := 0; i < iteraciones; i++ {
		go func(i int) {
			_ = math.Sqrt(float64(i))
			done <- true
		}(i)
	}

	for i := 0; i < iteraciones; i++ {
		<-done
	}

	elapsed := time.Since(start).Seconds()
	if elapsed == 0 {
		return 0
	}
	return int(float64(iteraciones) / elapsed / 1000) // goroutines por milisegundo
}
