# Custom Linux Development and Distribution

## Overview

This project involves the development and deployment of two customized Linux distributions using the Kirkstone branch and kernel 5.15.x for the Raspberry Pi 4. The distributions are designed to incorporate various essential packages and components to enhance functionality and performance.

## Features

- **SSH**: Provides secure remote access.
- **scrcpy**: Enables Android device mirroring.
- **VSOMEIP**: Middleware for inter-process communication.
- **RPIPlay**: Facilitates screen mirroring.
- **Audio Support**: For playback and recording.
- **SQLite**: Lightweight database management.
- **REST API**: Supports HTTP-based API interactions.
- **CAN Protocol**: Utilizes `can-utils` for Controller Area Network communication.
- **Meta-qt5**: For developing graphical applications.
- **Custom Observability Layer**: For system monitoring.

## Distributions

### Distribution 1
- **Components**: Includes Meta-qt5 and uses `systemd` as the init system.
- **Features**: Full graphical support with a modern init system.

### Distribution 2
- **Components**: Excludes Meta-qt5 and uses `sysvinit` as the init system.
- **Features**: Lightweight and minimal, suitable for constrained environments.

## Recipes

- **SSH Recipe**: Configures and installs the SSH package for remote access.
- **scrcpy Recipe**: Sets up scrcpy for Android device mirroring.
- **VSOMEIP Recipe**: Installs and configures VSOMEIP for middleware communication.
- **RPIPlay Recipe**: Configures RPIPlay for screen mirroring.
- **Audio Recipe**: Adds support for audio playback and recording.
- **SQLite Recipe**: Integrates SQLite for lightweight database management.
- **REST API Recipe**: Configures REST API support for HTTP-based interactions.
- **CAN Protocol Recipe**: Utilizes `can-utils` to enable Controller Area Network (CAN) communication, providing essential tools such as `candump`, `canplayer`, and `cangen` for CAN bus management.

## Custom Layers

- **Observability Layer**: Developed for enhanced system monitoring and performance insights. Contributed to an open-source project on Open-Embedded.

## Testing and Optimization

Created a native C++ application for testing and managed image recipes to ensure efficient deployment. Conducted thorough testing and optimization to maintain robust system performance.


## Getting Started

1. Clone this repository:
   ```bash
   git clone https://github.com/Mohamedahmed2k/Custom-Linux-Development-and-Distribution-using-yocto-project.git
   ```

2. Follow the instructions in the docs folder for setup and configuration.

3. For detailed information on each component and recipe, refer to the recipes directory.
