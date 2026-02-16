# Experiment 1.4 - Music Streaming Service LLD

This project implements a low-level design for a music streaming service in Java using:
- OOP + SOLID principles
- Singleton (`MusicPlayer`)
- Factory Method (`PlaylistFactory`)
- Observer (`PlayerObserver`)
- Strategy (`RecommendationStrategy`)
- Basic performance-focused utilities (`LRUCache`, async recommendation call)

## Project structure

- `src/model`: core domain entities
- `src/service`: singleton player, recommendation and performance services
- `src/factory`: playlist factories
- `src/observer`: playback observers
- `src/strategy`: recommendation strategies
- `docs/music-streaming-uml.puml`: UML class diagram source

## Run

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out Main
```
