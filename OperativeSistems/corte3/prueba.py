import requests

def check_http_security(ip, port):
    url = f"http://{ip}:{port}" if port != 80 else f"http://{ip}"
    
    try:
        response = requests.get(url, allow_redirects=False, timeout=5)
        if response.status_code in [200, 301, 302]:
            print(f"Puerto {port} - Open - res : {response.status_code}")
            
            if response.status_code == 200:
                print(f"The server is active and returned a 200 OK status for {url}")
            elif response.status_code in [301, 302]:
                print(f"El servidor redirige a otra URL para {url}")
        
            secure_headers = [
            "Strict-Transport-Security",
            "Content-Security-Policy",
            "X-Content-Type-Options",
            "X-Frame-Options",
            "X-XSS-Protection",
            "Referrer-Policy",
            "Resource-Policy",
            "Permissions-Policy",
            "Cross-Origin-Embedder-Policy",
        ]
        
        
        missing_headers = [h for h in secure_headers if h not in response.headers]
        
    except requests.RequestException as e:
        print(f"Error Checking HTTP Security for {url} in port: {port} - {e}")


if __name__ == "__main__":
    ip = input("Enter the IP address: ")
    port = int(input("Enter the port number (default 80): ") or 80)
    check_http_security(ip, port)


