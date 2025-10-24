import geocoder

def obter_ubicacion():
    ubicacion = geocoder.ip('me')
    print(f"Ubicación actual")
    print(f"Latitud: {ubicacion.latlng[0]}")
    print(f"Longitud: {ubicacion.latlng[1]}")
    print(f"País: {ubicacion.country}")

obter_ubicacion()