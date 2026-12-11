#!/bin/sh
# Lightweight launcher. Install Maven or use the Maven Wrapper bootstrap instructions in README.
if command -v mvn >/dev/null 2>&1; then exec mvn "$@"; fi
echo "Maven is not installed. This project includes wrapper configuration; bootstrap Maven Wrapper once using: mvn -N wrapper:wrapper" >&2
exit 1
