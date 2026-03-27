#!/bin/bash

# Color codes for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

print_message() {
    echo -e "${2}${1}${NC}"
}

check_docker() {
    if ! command -v docker &> /dev/null; then
        print_message "Docker is not installed." "$RED"
        exit 1
    fi
    if ! command -v docker-compose &> /dev/null; then
        print_message "Docker Compose is not installed." "$RED"
        exit 1
    fi
}

build_image() {
    print_message "Building Docker image (multistage)..." "$YELLOW"
    docker-compose build
    if [ $? -ne 0 ]; then
        print_message "Build failed." "$RED"
        exit 1
    fi
    print_message "Build completed." "$GREEN"
}

start() {
    print_message "Starting application..." "$GREEN"
    build_image
    docker-compose up -d
    if [ $? -eq 0 ]; then
        print_message "Application started successfully!" "$GREEN"
        print_message "API: http://localhost:8080" "$GREEN"
        print_message "pgAdmin: http://localhost:5050 (admin@warehouse.com / admin123)" "$GREEN"
    else
        print_message "Failed to start application." "$RED"
    fi
}

stop() {
    print_message "Stopping application..." "$YELLOW"
    docker-compose down
    print_message "Application stopped." "$GREEN"
}

restart() {
    print_message "Restarting application..." "$YELLOW"
    stop
    start
}

logs() {
    docker-compose logs -f
}

clean() {
    print_message "Cleaning up..." "$RED"
    docker-compose down -v
    docker rmi warehouse-management_app:latest 2>/dev/null || true
    print_message "Cleanup completed." "$GREEN"
}

usage() {
    echo "Usage: $0 {start|stop|restart|logs|clean}"
    echo ""
    echo "Commands:"
    echo "  start   - Build image and start all containers"
    echo "  stop    - Stop all containers"
    echo "  restart - Stop, then start again"
    echo "  logs    - Show live logs"
    echo "  clean   - Remove containers, volumes, and images"
    exit 1
}

case "$1" in
    start)
        check_docker
        start
        ;;
    stop)
        check_docker
        stop
        ;;
    restart)
        check_docker
        restart
        ;;
    logs)
        check_docker
        logs
        ;;
    clean)
        check_docker
        clean
        ;;
    *)
        usage
        ;;
esac