# Android Chatbot Example

A modern Android chatbot application built with:
- **Jetpack Compose** for UI
- **Kotlin** for business logic
- **OpenAI API** for GPT responses
- **Retrofit** for networking
- **MVVM architecture** for clean separation

## Features
- Chat interface with send/receive
- Streaming AI responses
- Chat history persistence
- Clean architecture with ViewModel/Repository

## Getting Started
1. Get an OpenAI API key from [platform.openai.com](https://platform.openai.com)
2. Add the key to your `local.properties` file: `OPENAI_API_KEY=your_key_here`
3. Open the project in Android Studio
4. Build and run on an emulator or device

## Project Structure
```
app/src/main/java/com/example/androidchatbot/
├── di/ (Dependency injection with Hilt)
├── model/ (Data models)
├── network/ (Retrofit API clients)
├── ui/ (Jetpack Compose UI)
├── viewmodel/ (ViewModels)
└── repository/ (Data repositories)
```

## Dependencies
Key dependencies are listed in `build.gradle.kts`:
- Retrofit2 + Gson converter
- OkHttp3
- Lifecycle ViewModel KTX
- Jetpack Compose BOM
```

## License
MIT License - feel free to use this as a starting point for your own projects.