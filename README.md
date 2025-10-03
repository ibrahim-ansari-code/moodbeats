# MoodBeats

AI-powered mood analysis that recommends music genres based on your feelings.

## what it does

describe your mood in natural language and get back:
- emotion analysis (happiness, sadness, stress, etc)
- energy/arousal/valence scores (1-10)
- music genre recommendations
- insights about your mood

## setup

1. get an openai api key
2. copy `.env.example` to `.env` and add your key
3. run `./run.sh`

## api endpoints

- `GET /api/mood/health` - check if its working
- `GET /api/mood/demo` - see example moods
- `POST /api/mood/analyze` - analyze a mood

## testing

run `./test-api.sh` to test all endpoints

## tech

- spring boot 3.2
- spring ai with openai
- java 21
- no database needed
