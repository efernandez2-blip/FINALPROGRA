@echo off
REM ── Compilar ──────────────────────────────────────────────────────────
if not exist out mkdir out
for /r src %%f in (*.java) do (
    javac -encoding UTF-8 -d out "%%f"
)
echo Compilacion exitosa.

REM ── Ejecutar ──────────────────────────────────────────────────────────
java -Dfile.encoding=UTF-8 -cp out proyecto3.Main
