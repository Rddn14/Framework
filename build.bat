@echo off
set JAR_NAME=framework-0.0.1.jar

echo === Nettoyage ===
if exist build rmdir /s /q build
mkdir build\classes

echo === Compilation ===
javac -cp lib\jakarta.servlet-api-6.1.0.jar -d build\classes src\main\core\FrontServlet.java

echo === Création du JAR ===
jar cvf %JAR_NAME% -C build\classes .
move %JAR_NAME% lib

echo === Terminé ===
echo Fichier %JAR_NAME% généré avec succès.

pause


