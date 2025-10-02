
@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@echo off
setlocal
set WRAPPER_DIR=%~dp0.mvn\wrapper
set JAR=%WRAPPER_DIR%\maven-wrapper.jar
set PROPS=%WRAPPER_DIR%\maven-wrapper.properties

if not exist "%JAR%" (
  echo Downloading Maven Wrapper jar...
  for /f "tokens=2 delims==" %%A in ('findstr /R "^wrapperUrl=" "%PROPS%"') do set URL=%%A
  powershell -Command "Invoke-WebRequest -UseBasicParsing '%URL%' -OutFile '%JAR%'" 2>nul
  if not exist "%JAR%" (
    echo Error: failed to download maven-wrapper.jar
    exit /B 1
  )
)

if defined JAVA_HOME (
  set "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
) else (
  set "JAVA_CMD=java"
)

"%JAVA_CMD%" -classpath "%JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
endlocal
