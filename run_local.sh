#!/bin/bash
ENV="local"
BROWSER="chrome"
HEADLESS="true"

sbt \
  -Dbrowser="${BROWSER:=chrome}" \
  -Dbrowser.option.headless="$HEADLESS" \
  -Denvironment="${ENV:=local}" \
  "testOnly * -- -n all" testReport
