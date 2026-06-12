#!/bin/bash
# ── Compilar ──────────────────────────────────────────────────────────
mkdir -p out
find src -name "*.java" | xargs javac -encoding UTF-8 -d out/
echo "Compilación exitosa."

# ── Ejecutar ──────────────────────────────────────────────────────────
java -Dfile.encoding=UTF-8 -cp out proyecto3.Main
