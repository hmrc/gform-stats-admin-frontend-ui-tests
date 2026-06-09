#!/bin/bash
ENV="qa"
BROWSER="chrome"
HEADLESS="true"

sbt \
  -Dbrowser="${BROWSER:=chrome}" \
  -Dbrowser.option.headless="$HEADLESS" \
  -Denvironment="${ENV:=qa}" \
  "testOnly * -- -n all" testReport
