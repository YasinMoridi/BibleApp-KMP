# 📖 BibleApp

## 📜 Description  
**BibleApp** is a modern, cross-platform spiritual companion designed to provide a seamless and immersive experience for Bible study, prayer, and faith growth.  
Built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform**, the app runs natively on **Android, iOS, Desktop (Windows/macOS/Linux), and Web**.  
It follows modern Android development practices, utilizing **Material 3** for a beautiful UI and **Koin** for dependency injection, ensuring a scalable and maintainable codebase.

## ✨ Features
- 🌍 **Cross-Platform:** Single codebase for Android, iOS, Desktop, and Web.
- 📖 **Bible Reader:** Explore the holy scriptures with a clean and intuitive interface.
- 🎯 **Daily Plans:** Discover and follow Bible reading plans tailored to your journey.
- ❓ **Biblical Quizzes:** Test your knowledge with engaging quizzes.
- ✍️ **Verse & Prayer:** Focused space for daily verses and personal prayers.
- 🎭 **Mood-Based Content:** Find scripture and guidance based on how you feel.
- 🚀 **Faith Journey:** Track your spiritual growth and milestones.
- 🎨 **Material 3 UI:** Modern, responsive design with dark mode support.

## 🛠 Built With

| Category                  | Technology                                                                                                  |
|---------------------------|-------------------------------------------------------------------------------------------------------------|
| 🏛 Architecture            | Kotlin Multiplatform (KMP)                                                                                  |
| 🖼️ UI Framework            | [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform) (Material 3)                   |
| 🛠️ Dependency Injection    | [Koin](https://insert-koin.io/)                                                                             |
| 🌐 Networking              | [Ktor](https://ktor.io/)                                                                                    |
| 📜 Serialization           | [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization)                                   |
| 🧭 Navigation              | [Compose Navigation (JetBrains)](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-navigation.html) |
| 🔄 Coroutines              | [Kotlinx Coroutines](https://github.com/Kotlin/kotlinx.coroutines)                                         |

## 🚀 Running the App

### Android
```bash
./gradlew :androidApp:assembleDebug
```

### Desktop (JVM)
- **Standard Run:** `./gradlew :desktopApp:run`
- **Hot Reload:** `./gradlew :desktopApp:hotRun --auto`

### Web
- **Wasm Target:** `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
- **JS Target:** `./gradlew :webApp:jsBrowserDevelopmentRun`

### iOS
Open the `iosApp` directory in Xcode and run the project.

## 📱 Screenshots
*(Add your screenshots to the `assets` folder to display them here)*

<table style="width:100%">
  <tr>
    <th>Splash Screen</th>
    <th>Home Screen</th> 
    <th>Bible Browser</th> 
  </tr>
  <tr>
    <td><img src="screenshot/splash.png" width=240/></td> 
    <td><img src="screenshot/home.png" width=240/></td>
    <td><img src="screenshot/bible.png" width=240/></td>
  </tr>
  <tr>
    <th>Quiz Screen</th>
    <th>Plan Finder</th> 
    <th>Mood Selector</th> 
  </tr>
  <tr>
    <td><img src="screenshot/quiz.png" width=240/></td> 
    <td><img src="screenshot/plans.png" width=240/></td>
    <td><img src="screenshot/mood.png" width=240/></td>
  </tr>
</table>

