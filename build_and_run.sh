#!/bin/bash
find src -name "*.java" > sources.txt
mkdir -p bin
javac -d bin @sources.txt
java -cp bin com.expenseapp.AppLauncher
