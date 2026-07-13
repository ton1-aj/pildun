@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET @@MVNW_LAUNCHER=%~dp0.mvn/wrapper/MavenWrapperDownloader.java
@SET MAVEN_WRAPPER_JAR=%~dp0.mvn/wrapper/maven-wrapper.jar

@SET DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar

@IF EXIST "%MAVEN_WRAPPER_JAR%" (
    @SET MVNW_VERBOSE=false
    @IF "%MVNW_VERBOSE%"=="true" echo "Found %MAVEN_WRAPPER_JAR%"
) ELSE (
    @echo Downloading Maven Wrapper...
    @powershell -Command "& {Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile '%MAVEN_WRAPPER_JAR%' -UseBasicParsing}"
)

@SET MAVEN_USER_HOME=%USERPROFILE%\.m2
@SET WRAPPER_PROPERTIES=%~dp0.mvn\wrapper\maven-wrapper.properties

java -jar "%MAVEN_WRAPPER_JAR%" %WRAPPER_PROPERTIES% %*
