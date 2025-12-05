#!/usr/bin/env bash
set -euo pipefail

# ======================================
# JCrasher Auto Runner (Windows Bash)
# Works in MobaXterm or Git Bash
# Usage: ./run-jcrasher-win.sh MyClass
# ======================================

if [ $# -lt 1 ]; then
  echo "Usage: $0 <JavaClassNameWithoutDotJava>"
  exit 1
fi

CLASS="$1"

# Jar dependencies
PLANNER="jcrasher-planner-0.2.7.jar"
RUNTIME="jcrasher-runtime-0.2.7.jar"
REINIT="junit-reinit-0.2.8.jar"
JUNIT3="junit-3.8.1.jar"
BCEL="bcel-5.1.jar"
RE="regexp-1.3.jar"

# Windows uses semicolon in classpath
SEP=";"

# --------------------------------------
# 1. Compile the target class
# --------------------------------------
if [ ! -f "${CLASS}.java" ]; then
  echo "Error: File '${CLASS}.java' not found."
  exit 1
fi

echo ">>> Compiling ${CLASS}.java ..."
javac "${CLASS}.java"

# --------------------------------------
# 2. Generate JUnit test cases
# --------------------------------------
echo ">>> Generating tests with JCrasher ..."
java -cp ".${SEP}${PLANNER}${SEP}${BCEL}${SEP}${RE}" edu.gatech.cc.jcrasher.JCrasher "${CLASS}"

# --------------------------------------
# 3. Compile the generated test files
# --------------------------------------
echo ">>> Compiling generated test files ..."
javac -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" "${CLASS}Test"*.java

# --------------------------------------
# 4. Run the tests (clean JUnit runner)
# --------------------------------------
echo ">>> Running generated tests ..."
java -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" junit.textui.TestRunner "${CLASS}Test"

echo ">>> Done!"

