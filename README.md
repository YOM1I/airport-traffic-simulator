# Airport Traffic Desktop Simulator

A Java AWT desktop application for managing airports and flights and visualizing
the network on an interactive map. The project focuses on object-oriented design,
event-driven GUI programming, validation, and plain-text persistence.

## Highlights

- create airports with a code, name, and map coordinates
- import and export airport data
- define flights between airports with departure time and duration
- render the airport network on a custom AWT canvas
- select airports on the map and filter the displayed data
- validate user input and show clear dialog errors
- close inactive data-entry dialogs automatically with a background timer

## Project structure

```text
src/
├── aerodrom/          domain model
├── gui/core/          main window and inactivity timer
├── gui/dialogs/       airport and flight dialogs
├── gui/panels/        data and map presentation
├── gui/util/          reusable alert dialog
├── io/                file persistence and validation
└── let/               flight model
```

## Run locally

Requires JDK 17 or newer.

```bash
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out gui.core.BasicWindows
```

The interface and domain terminology are in Serbian because the application was
developed from a university specification.

## Engineering focus

The application separates the domain model, file I/O, validation, dialogs, and
custom map rendering into dedicated packages. It uses only the Java standard
library, so it can be built without downloading third-party dependencies.

## Current scope

This repository presents the implemented airport editor and map visualization.
It does not claim the unimplemented real-time animation portion of the original
multi-phase assignment.
