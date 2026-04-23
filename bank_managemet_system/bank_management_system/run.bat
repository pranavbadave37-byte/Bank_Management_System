@echo off
cd /d C:\college\java

javac -cp ".;mysql-connector-j-9.6.0.jar" -d . bank_managemet_system\*.java
java -cp ".;mysql-connector-j-9.6.0.jar" bank_managemet_system.SignupOne

pause