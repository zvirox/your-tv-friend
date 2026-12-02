# Your TV - Android TV Launcher ("Your UI")
# Build, Deployment, and Security Verification Automation

SHELL := /usr/bin/env bash

.PHONY: all help build install verify-closed clean

all: help

help:
	@echo "Your TV - Android TV Launcher (Your UI)"
	@echo ""
	@echo "Usage commands:"
	@echo "  make build                     Build release APK for Your TV Home"
	@echo "  make install TV_HOST=<ip>       Build & install Your TV Home on target TV"
	@echo "  make verify-closed TV_HOST=<ip> Audit device network security (port 5555 closed)"
	@echo "  make clean                     Clean Gradle build artifacts"

build:
	cd launcher && ./gradlew assembleRelease --console=plain

install:
	@if [ -z "$(TV_HOST)" ]; then echo "Error: TV_HOST is required. Example: make install TV_HOST=192.168.1.50"; exit 1; fi
	cd launcher && TV_HOST=$(TV_HOST) ./build-and-install.sh

verify-closed:
	@if [ -z "$(TV_HOST)" ]; then echo "Error: TV_HOST is required. Example: make verify-closed TV_HOST=192.168.1.50"; exit 1; fi
	python3 tools/adb-closed.py $(TV_HOST)

clean:
	cd launcher && ./gradlew clean --console=plain
