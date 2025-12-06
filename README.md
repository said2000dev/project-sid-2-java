# Mini Library

Simple Java library project with a small `Library` and `Book` model.

Build and run (PowerShell):

```powershell
cd "c:\Users\said2\OneDrive\Documents\FAC\SID\project-sid-2-java"
# If you have Maven installed, run the normal build
mvn clean package

# If you do not have Maven installed, run the included build helper. It will
# download a local copy of Maven into a `.maven/` folder and run the build.
.
./build.ps1

# After a successful Maven build you can run the jar produced:
java -cp target/mini-library-1.0.0.jar com.example.library.Main
```

Run tests:

```powershell
mvn test
```
