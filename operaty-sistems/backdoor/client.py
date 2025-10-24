import socket

# Getting our local IP and a specified port
HOST = '127.0.0.1' # '192.168.43.82'
PORT = 8081 # 2222

# profe
def send_file(file_path, client_socket):
    with open(file_path, 'rb') as file:
        file_date = file.read()
        client_socket.sendall(file_date)

client_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client_socket.connect((HOST, PORT))
file_path = input("Ingrese ruta del archivo a enviar: ")

try:
    client_socket.sendall(file_path.encode('utf8'))
    send_file(file_path, client_socket)
    print(f"Srchivo {file_path} se envio correctamente al servidor")
except FileNotFoundError as e:
    print(f"Error al enviar el archivo: {e}")

client_socket.close()

    
    