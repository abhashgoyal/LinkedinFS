#!/bin/bash

# ===========================================
# Abhash Full Stack Application Stop Script
# ===========================================

echo "🛑 Stopping Abhash Full Stack Application..."
echo "============================================="

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Read saved PIDs
if [ -f "$SCRIPT_DIR/.pids" ]; then
    PIDS=$(cat "$SCRIPT_DIR/.pids")
    for PID in $PIDS; do
        if ps -p $PID > /dev/null 2>&1; then
            echo -e "${YELLOW}Stopping process $PID...${NC}"
            kill $PID 2>/dev/null
        fi
    done
    rm "$SCRIPT_DIR/.pids"
fi

# Kill by port as backup
echo -e "\n${YELLOW}Cleaning up ports...${NC}"

PORTS=("2001" "8001" "8002" "8003" "8004" "3000")
NAMES=("Gateway" "UserMS" "ContentMS" "NetworkMS" "RecruitmentMS" "Frontend")

for i in "${!PORTS[@]}"; do
    PID=$(lsof -ti:${PORTS[$i]} 2>/dev/null)
    if [ -n "$PID" ]; then
        echo -e "${YELLOW}Stopping ${NAMES[$i]} on port ${PORTS[$i]} (PID: $PID)${NC}"
        kill $PID 2>/dev/null
        sleep 1
        # Force kill if still running
        if ps -p $PID > /dev/null 2>&1; then
            kill -9 $PID 2>/dev/null
        fi
        echo -e "${GREEN}✓ ${NAMES[$i]} stopped${NC}"
    else
        echo -e "${GREEN}✓ Port ${PORTS[$i]} (${NAMES[$i]}) is already free${NC}"
    fi
done

echo -e "\n${GREEN}=============================================${NC}"
echo -e "${GREEN}✓ All services stopped!${NC}"
echo -e "${GREEN}=============================================${NC}"
