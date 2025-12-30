#!/bin/bash

# ===========================================
# Abhash Full Stack Application Startup Script
# ===========================================

echo "🚀 Starting Abhash Full Stack Application..."
echo "============================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Get the script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Function to check if a port is in use
check_port() {
    if lsof -Pi :$1 -sTCP:LISTEN -t >/dev/null 2>&1; then
        echo -e "${RED}Port $1 is already in use${NC}"
        return 1
    fi
    return 0
}

# Function to wait for a service to be ready
wait_for_service() {
    local port=$1
    local name=$2
    local max_attempts=30
    local attempt=1
    
    echo -e "${YELLOW}Waiting for $name to be ready on port $port...${NC}"
    
    while [ $attempt -le $max_attempts ]; do
        if curl -s "http://localhost:$port/actuator/health" >/dev/null 2>&1; then
            echo -e "${GREEN}✓ $name is ready!${NC}"
            return 0
        fi
        sleep 2
        attempt=$((attempt + 1))
    done
    
    echo -e "${RED}✗ $name failed to start${NC}"
    return 1
}

# Check if MySQL is running
echo -e "\n${BLUE}[1/6] Checking MySQL...${NC}"
if command -v mysql &> /dev/null; then
    if mysqladmin ping -h localhost --silent 2>/dev/null; then
        echo -e "${GREEN}✓ MySQL is running${NC}"
    else
        echo -e "${YELLOW}⚠ MySQL might not be running. Please start it manually.${NC}"
        echo "  macOS: brew services start mysql"
        echo "  Linux: sudo systemctl start mysql"
    fi
else
    echo -e "${YELLOW}⚠ MySQL client not found in PATH${NC}"
fi

# Check required ports
echo -e "\n${BLUE}[2/6] Checking ports...${NC}"
PORTS=("2001" "8001" "8002" "8003" "8004" "3000")
NAMES=("Gateway" "UserMS" "ContentMS" "NetworkMS" "RecruitmentMS" "Frontend")

for i in "${!PORTS[@]}"; do
    if check_port ${PORTS[$i]}; then
        echo -e "${GREEN}✓ Port ${PORTS[$i]} (${NAMES[$i]}) is available${NC}"
    fi
done

# Create log directory
mkdir -p "$SCRIPT_DIR/logs"

# Start Backend Services
echo -e "\n${BLUE}[3/6] Starting Backend Microservices...${NC}"

# Start UserMS
echo -e "${YELLOW}Starting UserMS on port 8001...${NC}"
cd "$SCRIPT_DIR/backend/UserMS"
./mvnw spring-boot:run > "$SCRIPT_DIR/logs/userms.log" 2>&1 &
USER_PID=$!
echo "UserMS PID: $USER_PID"

# Start ContentMS
echo -e "${YELLOW}Starting ContentMS on port 8002...${NC}"
cd "$SCRIPT_DIR/backend/ContentMS"
./mvnw spring-boot:run > "$SCRIPT_DIR/logs/contentms.log" 2>&1 &
CONTENT_PID=$!
echo "ContentMS PID: $CONTENT_PID"

# Start NetworkMS
echo -e "${YELLOW}Starting NetworkMS on port 8003...${NC}"
cd "$SCRIPT_DIR/backend/NetworkMS"
./mvnw spring-boot:run > "$SCRIPT_DIR/logs/networkms.log" 2>&1 &
NETWORK_PID=$!
echo "NetworkMS PID: $NETWORK_PID"

# Start RecruitmentMS
echo -e "${YELLOW}Starting RecruitmentMS on port 8004...${NC}"
cd "$SCRIPT_DIR/backend/RecruitmentMS"
./mvnw spring-boot:run > "$SCRIPT_DIR/logs/recruitmentms.log" 2>&1 &
RECRUITMENT_PID=$!
echo "RecruitmentMS PID: $RECRUITMENT_PID"

# Wait a bit for services to initialize
echo -e "\n${BLUE}[4/6] Waiting for microservices to initialize...${NC}"
sleep 15

# Start Gateway
echo -e "\n${BLUE}[5/6] Starting API Gateway...${NC}"
cd "$SCRIPT_DIR/backend/GatewayMS"
./mvnw spring-boot:run > "$SCRIPT_DIR/logs/gateway.log" 2>&1 &
GATEWAY_PID=$!
echo "Gateway PID: $GATEWAY_PID"

# Wait for gateway
sleep 10

# Start Frontend
echo -e "\n${BLUE}[6/6] Starting Frontend...${NC}"
cd "$SCRIPT_DIR/frontend"
npm install --silent
npm start > "$SCRIPT_DIR/logs/frontend.log" 2>&1 &
FRONTEND_PID=$!
echo "Frontend PID: $FRONTEND_PID"

# Save PIDs to file for stop script
echo "$USER_PID $CONTENT_PID $NETWORK_PID $RECRUITMENT_PID $GATEWAY_PID $FRONTEND_PID" > "$SCRIPT_DIR/.pids"

echo -e "\n${GREEN}=============================================${NC}"
echo -e "${GREEN}🎉 All services started!${NC}"
echo -e "${GREEN}=============================================${NC}"
echo ""
echo "📍 Service URLs:"
echo "   • Frontend:      http://localhost:3000"
echo "   • API Gateway:   http://localhost:2001"
echo "   • UserMS:        http://localhost:8001"
echo "   • ContentMS:     http://localhost:8002"
echo "   • NetworkMS:     http://localhost:8003"
echo "   • RecruitmentMS: http://localhost:8004"
echo ""
echo "📁 Logs are available in: $SCRIPT_DIR/logs/"
echo ""
echo "🛑 To stop all services, run: ./stop-all.sh"
echo ""

# Keep script running and show logs option
read -p "Press Enter to open the application in browser, or Ctrl+C to exit..."
open "http://localhost:3000" 2>/dev/null || xdg-open "http://localhost:3000" 2>/dev/null
