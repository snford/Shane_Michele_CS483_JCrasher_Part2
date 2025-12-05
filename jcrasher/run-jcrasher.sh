#!/usr/bin/env bash
set -euo pipefail

# ================================================
# JCrasher end-to-end runner (Linux, macOS, MobaXterm)
# Usage: ./run-jcrasher.sh <JavaClassNameWithoutDotJava>
# Env:   RAGRUN=1  -> also run RaGTestRunner (optional)
# ================================================

if [ $# -lt 1 ]; then
  echo "Usage: $0 <JavaClassNameWithoutDotJava>"
  exit 1
fi
CLASS="$1"

# ---- Expected jars in current directory ----
PLANNER="jcrasher-planner-0.2.7.jar"
RUNTIME="jcrasher-runtime-0.2.7.jar"
REINIT="junit-reinit-0.2.8.jar"
JUNIT3="junit-3.8.1.jar"
BCEL="bcel-5.1.jar"
# Some distributions name this jakarta-regexp-1.3.jar
RE="regexp-1.3.jar"
if [ ! -f "$RE" ]; then
  if [ -f "jakarta-regexp-1.3.jar" ]; then
    RE="jakarta-regexp-1.3.jar"
  fi
fi

# ---- Basic sanity checks ----
need() { for f in "$@"; do [ -f "$f" ] || { echo "Missing: $f"; exit 1; }; done; }
need "${CLASS}.java" "$PLANNER" "$RUNTIME" "$REINIT" "$JUNIT3" "$BCEL"
[ -f "$RE" ] || { echo "Missing regexp jar (regexp-1.3.jar or jakarta-regexp-1.3.jar)"; exit 1; }

# ---- Detect classpath separator ----
SEP=":"
case "$(uname -s | tr '[:upper:]' '[:lower:]')" in
  mingw*|msys*|cygwin*) SEP=";";;
esac

echo ">>> Compiling ${CLASS}.java ..."
javac "${CLASS}.java"

echo ">>> Generating tests with JCrasher ..."
java -cp ".${SEP}${PLANNER}${SEP}${BCEL}${SEP}${RE}" \
  edu.gatech.cc.jcrasher.JCrasher "${CLASS}"

# NOTE:
# The generated tests call edu.gatech.cc.jcrasher.runtime.reinit.ClassRegistry.resetClasses()
# so we must compile with junit-reinit on the classpath. junit-reinit ships source with ISO-8859-1
# characters, so we pass -encoding ISO-8859-1 to avoid the "unmappable character" error.
echo ">>> Compiling generated test files (JUnit3 + JCrasher runtime + reinit @ ISO-8859-1) ..."
javac -encoding ISO-8859-1 \
  -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" "${CLASS}Test"*.java

echo ">>> Running generated tests (clean JUnit text UI) ..."
java -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" \
  junit.textui.TestRunner "${CLASS}Test"

# Optional: also run RaGTestRunner if RAGRUN=1
if [ "${RAGRUN:-0}" = "1" ]; then
  echo ">>> (Optional) Running with RaGTestRunner ..."
  java -cp ".${SEP}${JUNIT3}${SEP}${REINIT}${SEP}${RUNTIME}${SEP}${BCEL}${SEP}${RE}" \
    edu.gatech.cc.jcrasher.junit.textui.RaGTestRunner "${CLASS}Test" || true
  echo ">>> (Note) On JDK 9+, RaGTestRunner may print 'Couldn't find java.lang.Object.class' messages; they're harmless."
fi

echo ">>> Done!"

