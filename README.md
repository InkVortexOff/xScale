# xScale

[![Paper](https://img.shields.io/badge/Paper-1.21-2f6fb3?style=flat-square)](https://papermc.io/)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21-3fa34d?style=flat-square)
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Version](https://img.shields.io/badge/version-1.2.0-blue?style=flat-square)

Плагин для изменения размера игрока в обход компилятора через Reflection API.

[Скачать последний релиз](https://github.com/InkVortexOff/xScale/releases/latest) · [Все релизы](https://github.com/InkVortexOff/xScale/releases) · [Сообщить о проблеме](https://github.com/InkVortexOff/xScale/issues)

## Возможности

- **Плагин для изменения размера игрока в обход компилятора через Reflection API.**
- Команда `/scale` — Изменить размер игрока или перезагрузить конфиг
- Гибкая конфигурация (`config.yml`): разделы `size-limits`, `messages`.

## Команды

| Команда | Описание |
| --- | --- |
| `/scale` | Изменить размер игрока или перезагрузить конфиг · `/scale <0.1 - 1000 / reload>` |

## Установка

1. Скачайте `xScale-1.2.0.jar` со страницы релизов.
2. Положите jar в папку `plugins/` сервера Paper.
3. Запустите сервер — конфигурация появится в `plugins/xScale/config.yml`.

## Сборка из исходников

```bash
mvn clean package
```

## Автор

Разработано студией **InkVortexOff**.

## Лицензия

MIT — см. файл [LICENSE](LICENSE).
