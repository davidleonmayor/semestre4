package main

import (
	"fmt"
	"math"
	"runtime"
	"time"
)

func main() {
	fmt.Println("Evaluador de rendimiento")
	printSystemInfo()
	fmt.Println("---Ejecutando pruebas de rendimiento----")
	// simulando una carga de trabajo
	cpuScore := benchmarkCPU()
	fmt.Printf("Puntuacion de CPU: %.2f\n", cpuScore)
	//rendimineto de memoria
	memScore := benchmarkMemory()
	fmt.Printf("Puntuacion de memoria: %.2f\n", memScore)
	// Benchmark Goroutines
	gorutineScore := benchmarkGorutines()
	fmt.Printf("Puntuacion de gorutines: %d gorutines creadas /ms\n", gorutineScore)
}

func printSystemInfo() {
	fmt.Println("\nInformacion del sistema")
	fmt.Printf("Sistema operativo: %s\n", runtime.GOOS)
	fmt.Printf("Arquitectura: %s\n", runtime.GOARCH)
	fmt.Printf("Numero de CPUs: %d\n", runtime.NumCPU())
	fmt.Printf("Version GO: %s\n", runtime.Version())
	var mem runtime.MemStats
	runtime.ReadMemStats(&mem)
	fmt.Printf("Memoria total: %v MB\n", mem.Sys/1024/1024)
}
func benchmarkCPU() float64 {
	//Simulando una caerga de tranajo
	const interations = 100000000
	start := time.Now()

	for i := 0; i < interations; i++ {
		_ = math.Sqrt(float64(i) * math.Sqrt(float64(i)))
	}
	elapsed := time.Since(start).Milliseconds()
	fmt.Printf("Tiempo de ejecucion: %d ms\n", elapsed)
	return float64(interations) / float64(elapsed)
}
func benchmarkMemory() float64 {
	const interations = 100000000
	start := time.Now()

	data := make([]int, interations)
	for i := 0; i < interations; i++ {
		data[i] = interations - i
	}
	elapsed := time.Since(start).Seconds()
	return float64(interations) / elapsed / 1000000
}
func benchmarkGorutines() int {
	const interations = 1000000
	start := time.Now()
	done := make(chan bool)
	for i := 0; i < interations; i++ {
		go func() {
			_ = math.Sqrt(float64(i))
			done <- true
		}()
	}
	//Esperando a que todas las gourutines terminen
	for i := 0; i < interations; i++ {
		<-done
	}
	elapsed := time.Since(start).Seconds()
	if elapsed == 0 {
		return 0
	}
	return int(float64(interations) / float64(elapsed))
}
