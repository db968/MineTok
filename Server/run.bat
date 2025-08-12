@echo off
title Spigot 1.21 Server
:loop
"C:\Program Files\Java\jdk-21\bin\java.exe" -Xms8G -Xmx8G -jar spigot.jar nogui
echo Restarting server...
goto loop
