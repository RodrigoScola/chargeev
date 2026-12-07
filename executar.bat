@echo off
javac -encoding UTF-8 -cp lib\* -d bin src\*.java
java -cp "bin;lib\*" Main
