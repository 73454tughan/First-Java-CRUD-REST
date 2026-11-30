@REM Maven Wrapper script for Windows
@echo off
setlocal

set MAVEN_HOME=C:\Users\Tuan\.m2\wrapper\dists\apache-maven-3.9.9\977a63e90f436cd6ade95b4c0e10c20c
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

"%MAVEN_HOME%\bin\mvn.cmd" %*
