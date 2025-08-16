#!/usr/bin/bash

Color_Off='\033[0m'
BRed="\033[1;31m"     # Red
BGreen="\033[1;32m"   # Green
BYellow="\033[1;33m"  # Yellow 
BBlue="\033[1;34m"    # Blue

MSG_FILE=$!
FILE_CONTENT="$(cat $MSG_FILE)"
# Initialize constants here
export REGEX='(LIPEAPI-[0-9])'
export ERROR_MSG=" Commit message format must comtains Jira Id \"${REGEX}\""
if [[ $FILE_CONTENT =~ $REGEX ]]; then
  print "${BGreen} Good commit!${Color_off}"
else
echo -e "Bad commit $FILE_CONTENT , $ERROR_MSG\nAdd  --no-verify to bypass but NOT RECOMMENDED)"
 exit 1
 fi 
exit 0 
