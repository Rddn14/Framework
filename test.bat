
rmdir /s /q build
mkdir build\classes

javac -cp lib\* -d build\classes src\main\core\FrontControllerServlet.java

jar cvf "my-framework-0.0.1.jar" -C build\classes .

move "my-framework-0.0.1.jar" lib
