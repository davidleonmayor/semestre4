from PIL import ImageGrab
import time
import keyboard

while True:
    if keyboard.is_pressed('q'):
        break
    screenshot = ImageGrab.grab()
    screenshot.save('screenshot.png')
    time.sleep(1)