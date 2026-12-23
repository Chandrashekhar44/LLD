# Music Player – Low-Level Design

A Java-based Low-Level Design project that models a Music Player system using Object-Oriented Programming principles, SOLID concepts, and established Design Patterns.

The project focuses on class responsibilities, object collaboration, abstraction, and maintainable software architecture.

## Architecture Overview

The system is organized into independent components, each responsible for a specific part of the music playback workflow.

- **MusicPlayerApplication** acts as the application entry point and manages the song library.
- **MusicPlayerFacade** provides a unified interface to interact with the underlying subsystems.
- **PlaylistManager** handles playlist creation and management.
- **StrategyManager** manages different playback strategies.
- **DeviceManager** manages the active audio output device.
- **AudioEngine** handles playback operations and playback state.

These components collaborate through well-defined interfaces, reducing direct dependencies and keeping responsibilities separated.

## Design Patterns

| Design Pattern | Implementation | Purpose |
|---|---|---|
| Singleton | Application, Facade, and Managers | Provides shared instances of core components |
| Facade | MusicPlayerFacade | Simplifies interaction with multiple subsystems |
| Strategy | PlayStrategy | Supports interchangeable playback algorithms |
| Factory | DeviceFactory | Encapsulates audio device adapter creation |
| Adapter | Device Adapters | Integrates different audio APIs through a common interface |

## Playback Strategies

The system supports three playback strategies:

- **Sequential:** Plays songs in playlist order.
- **Random:** Selects songs in random order while maintaining playback history.
- **Custom Queue:** Allows songs to be added to the upcoming playback sequence.

Strategies implement the common `PlayStrategy` interface and can be selected at runtime.

## Device Management

The device subsystem uses the Factory and Adapter patterns.

`DeviceFactory` creates the appropriate adapter based on `DeviceType`.

Supported output devices:

- Bluetooth Speaker
- Wired Speaker
- Headphones

Each adapter implements `IAudioOutputDevice` and delegates audio operations to its corresponding external API.

## Core Class Responsibilities

| Class / Interface | Responsibility |
|---|---|
| MusicPlayerApplication | Application entry point and song library |
| MusicPlayerFacade | Coordinates subsystem interactions |
| AudioEngine | Handles playback operations and state |
| PlaylistManager | Creates and manages playlists |
| StrategyManager | Maintains and provides playback strategies |
| DeviceManager | Manages the active output device |
| Playlist | Maintains a collection of songs |
| Song | Represents song information |
| PlayStrategy | Defines the playback strategy contract |
| DeviceFactory | Creates device adapters |
| IAudioOutputDevice | Defines the common audio output interface |

## UML Class Diagram

The UML diagram represents the system architecture, class attributes, methods, interfaces, and relationships, including composition, aggregation, association, dependency, and interface realization.

![Music Player UML](Music_PlayerUML.png)

## Key OOP & Design Concepts

- Encapsulation and abstraction
- Separation of concerns
- Single Responsibility Principle
- Interface-based programming
- Runtime polymorphism
- Loose coupling and high cohesion
- Composition and aggregation
- Open/Closed Principle

## Tech Stack

- Java
- Object-Oriented Programming
- SOLID Principles
- UML Class Diagrams
- Design Patterns

## Execution

Run `Main.java` to explore the application workflow and observe how the different components collaborate to perform music playback operations.

---

**Project Focus:** Class design, object collaboration, design pattern implementation, and maintainable software architecture.