#!/bin/bash

# Définition des variables


APP_NAME="santeapp"
SRC_DIR="src"
WEB_DIR="webapp"
LIB_DIR="lib"
BUILD_DIR="build"
TOMCAT_WEBAPPS="/opt/tomcat/webapps"


# Nettoyage et création du répertoire temporaire
rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/{WEB-INF/classes,lib} 


# Compilation des fichiers Java avec les JAR .
find $SRC_DIR -name "*.java" > sources.txt
javac -cp "$LIB_DIR/servlet-api.jar:$LIB_DIR/mysql.jar:$LIB_DIR/gson.jar" -d $BUILD_DIR/WEB-INF/classes @sources.txt
rm sources.txt


# Copier les fichiers web (web.xml, JSP, HTML, JS, etc.)
cp -r $WEB_DIR/* $BUILD_DIR/
cp -r $LIB_DIR/* $BUILD_DIR/lib

# Générer le fichier .war dans le dossier build
cd $BUILD_DIR || exit
jar -cvf $APP_NAME.war *
cd ..


# Déploiement dans Tomcat
cp -f $BUILD_DIR/$APP_NAME.war $TOMCAT_WEBAPPS/


echo ""

echo "Déploiement terminé. Redémarrez Tomcat si nécessaire."

echo ""
