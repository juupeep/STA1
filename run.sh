#!/bin/bash
DIR="$(dirname "$0")"

JFX_LIB="/home1/ugrads/n7kqy/Downloads/openjfx-21.0.9_linux-x64_bin-sdk/javafx-sdk-21.0.9/lib"

java \
  --module-path "$JFX_LIB" \
  --add-modules javafx.controls,javafx.fxml \
  -cp "$DIR/StudentTranscriptAnalyser.jar" \
  team07.sta.ui.Main
