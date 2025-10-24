import socket
import sys

# Para Windows
try:
    import msvcrt
    def is_q_pressed():
        if msvcrt.kbhit():
            key = msvcrt.getch()
            return key.lower() == b'q'
        return False
except ImportError:
    # Para Unix
    import select
    import termios
    import tty

    def is_q_pressed():
        dr, dw, de = select.select([sys.stdin], [], [], 0)
        if dr:
            key = sys.stdin.read(1)
            return key.lower() == 'q'
        return False

def scan_ports(target_ip, start_port, end_port):
    print("Estoy escaneando la dirección IP: ", target_ip)
    open_ports = []

    print("Presiona 'q' para salir.")
    for port in range(start_port, end_port + 1):
        if is_q_pressed():
            print("You pressed 'q'. Exiting...")
            break

        sock = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
        sock.settimeout(0.1)
        try: 
            result = sock.connect_ex((target_ip, port))
            if result == 0:
                open_ports.append(port)
                print(f"Puerto {port} - abierto")
            else: 
                print(f"Puerto {port} - cerrado")
        except socket.error as err:
            print(f"Error al conectar al puerto {port} : {err}")
        finally:
            sock.close()

if __name__ == "__main__":
    # Para Unix: poner stdin en modo sin buffer
    if 'msvcrt' not in sys.modules:
        import termios, tty
        fd = sys.stdin.fileno()
        old_settings = termios.tcgetattr(fd)
        tty.setcbreak(fd)
    try:
        target_ip = input("Ingrese la dirección IP: ")
        start_port = int(input("Ingrese el puerto de inicio: "))
        end_port = int(input("Ingrese el puerto final: "))
        print("")
        scan_ports(target_ip, start_port, end_port)
    finally:
        # Restaurar configuración de terminal en Unix
        if 'msvcrt' not in sys.modules:
            termios.tcsetattr(fd, termios.TCSADRAIN, old_settings)