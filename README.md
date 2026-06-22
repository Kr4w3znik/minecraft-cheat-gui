# Cheat GUI Mod - Minecraft 1.21.1

🎮 **Zaawansowany Click GUI mod dla Minecraft Fabric 1.21.1**

## Funkcje

✅ **Zaawansowany Click GUI**
- Drag & Drop okna
- Scrollowanie komponentów
- Responsywny design
- Profesjonalny wygląd (zielone akcenty, czarne tło)
- Efekt hover na przyciskach

✅ **Aktywacja klawiszem INSERT**
- Łatwe włączanie/wyłączanie GUI
- Klawisz ESC również zamyka GUI
- Bez konfliktu z innymi modami

✅ **Komponenty**
- Toggle Buttony (włączanie/wyłączanie)
- Push Buttony (akcje)
- Rozszerzalna architektura
- Dodaj swoje komponenty

## Szybka Instalacja

### Wymagania
- Java 21+
- Minecraft 1.21.1
- Fabric Loader

### Kroki

1. **Pobierz plik MOD** z Releases
2. **Skopiuj do folderu mods**
   - Windows: `%AppData%\.minecraft\mods\`
   - Linux: `~/.minecraft/mods/`
   - macOS: `~/Library/Application Support/minecraft/mods/`
3. **Uruchom Minecraft** z profilem Fabric
4. **Wciśnij INSERT** aby otworzyć GUI

## Jak Budować

```bash
git clone https://github.com/Kr4w3znik/minecraft-cheat-gui.git
cd minecraft-cheat-gui
./gradlew build
# JAR: build/libs/cheat-gui-1.0.0.jar
```

## Struktura Kodu

```
src/main/java/com/cheatgui/
├── CheatGuiMod.java              # Main entry point
├── gui/
│   ├── ClickGuiScreen.java       # Główny screen
│   ├── panel/
│   │   └── Panel.java            # Panel z komponentami
│   └── components/
│       ├── AbstractComponent.java # Base class
│       ├── ToggleComponent.java   # Toggle buttony
│       └── ButtonComponent.java   # Push buttony
└── mixin/
    └── ClientTickMixin.java       # Mixiny
```

## Licencja

MIT
