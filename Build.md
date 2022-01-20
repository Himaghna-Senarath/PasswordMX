see [https://taylorial.com/cs1021/Jar.htm](https://taylorial.com/cs1021/Jar.htm)


##### build (IntelliJ)

- download javafx (17.0.1 or latest) from [https://gluonhq.com...](https://gluonhq.com/products/javafx/)

- File > Project Structure > Artifacts > + >  JAR > From modules with dependencies > `@passwordmanagerx.Launcher` > ok

- Output Layout Tab > + > C:\path\to\javafxSDK\bin folder > ok 

- Build > Build Artifacts > Build

- check for .jar file in /out dir

- run: `java -jar path/to/jar/PasswordManagerX.jar `