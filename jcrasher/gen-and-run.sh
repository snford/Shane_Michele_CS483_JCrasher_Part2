#!/usr/bin/env bash
set -euo pipefail
CLASS="${1:-FunkyUtils}"

PLANNER="jcrasher-planner-0.2.7.jar"
RUNTIME="jcrasher-runtime-0.2.7.jar"
REINIT="junit-reinit-0.2.8.jar"
JUNIT3="junit-3.8.1.jar"
BCEL="bcel-5.1.jar"
RE="regexp-1.3.jar"

# Detect classpath separator (Linux ":" vs Windows ";")
SEP=":"
case "$(uname -s | tr '[:upper:]' '[:lower:]')" in
  mingw*|msys*|cygwin*) SEP=";";;
esac

# 1) compile target
javac "${CLASS}.java"

# 2) generate tests
java -cp ".${SEP}${PLANNER}${SEP}${BCEL}${SEP}${RE}" \
  edu.gatech.cc.jcrasher.JCrasher "${CLASS}"

# 3) compile tests
javac -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" "${CLASS}Test"*.java

# 4) run tests (clean)
java -cp ".${SEP}${JUNIT3}${SEP}${RUNTIME}${SEP}${REINIT}" \
  junit.textui.TestRunner "${CLASS}Test"

