#!/bin/bash
set -e
cd "$(dirname "$0")"
mvn -q compile
stty -echo -icanon min 1 time 0
trap 'stty sane' EXIT
mvn -q exec:java
