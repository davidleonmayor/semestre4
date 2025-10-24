import socket

# Getting our local IP and a specified port
HOST = '127.0.0.1' # '192.168.43.82'
PORT = 8081 # 2222

server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server_socket.bind((HOST, PORT))
server_socket.listen(1)
print(f"Servidor escuchando en {HOST}:{PORT}")

client_socket, client_address = server_socket.accept()
print(f"Conexion establecida con {client_address}")

file_name = client_socket.recv(1024).decode('utf-8')
print(file_name)
print(f"Recibiendo archivo {file_name}")

with open(file_name, 'wb') as file:
    while True:
        file_data = client_socket.recv(1024)
        print("file_data", file_data)   
        if not file_data:
            break
        
        file.write(file_data)

print(f"Archivo {file_name} recibido correctamente")
client_socket.close()
server_socket.close()
