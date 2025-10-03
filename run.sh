#!/bin/bash

echo "Starting MoodBeats API"

# load env vars
if [ -f .env ]; then
    echo "Loading .env file"
    export $(grep -v '^#' .env | xargs)
else
    echo "WARNING: no .env file found"
fi

# check if api key is set
if [ -z "$OPENAI_API_KEY" ]; then
    echo "ERROR: OPENAI_API_KEY not found"
    echo "Create .env file with OPENAI_API_KEY=your-key"
    exit 1
fi

echo "Starting server..."
echo "API key loaded"
echo ""

# start maven
mvn spring-boot:run

echo ""
echo "Server should be running on localhost:8080"
echo "Try: curl http://localhost:8080/api/mood/health"
