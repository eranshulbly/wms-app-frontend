# WareHub WMS — Android App Setup

## Prerequisites
- Android Studio Ladybug (2024.2.1) or later
- JDK 17+
- Android SDK 35

## First-time setup

### 1. Download the Gradle wrapper JAR
The `gradle-wrapper.jar` binary is not committed to git. Bootstrap it with:
```bash
# Option A — if you have Gradle installed globally
gradle wrapper --gradle-version 8.10.2

# Option B — just open the project in Android Studio
# Android Studio will download the wrapper automatically on first sync.
```

### 2. Configure the backend URL
Create a `local.properties` file in the project root (already in `.gitignore`):
```properties
sdk.dir=/path/to/your/Android/sdk
BASE_URL=http://your-backend-host:5000/api/
```

**Emulator default** (no `local.properties` needed):  
`http://10.0.2.2:5000/api/` — maps to `localhost` on the host machine.

**Physical device**: Use your machine's local IP, e.g. `http://192.168.1.100:5000/api/`

### 3. Open and sync
Open the `wms-app-frontend/` directory in Android Studio. It will:
- Download Gradle 8.10.2
- Resolve all dependencies via Maven
- Index the project

### 4. Run
Select a device/emulator and press **Run** (▶).

---

## Project structure

```
app/src/main/java/com/warehub/wms/
├── core/                  # Shared infrastructure (network, storage, theme, components)
│   ├── network/           # NetworkResult sealed class, AuthInterceptor
│   ├── storage/           # TokenDataStore (JWT persistence via DataStore)
│   └── ui/
│       ├── theme/         # Material 3 colors, typography, theme
│       └── components/    # Reusable composables (WmsButton, WmsTextField, …)
├── feature/
│   └── auth/              # Auth feature (login, signup, pending approval)
│       ├── data/          # DTOs, Retrofit API interface, repository impl
│       ├── domain/        # Domain models, repository interface, use cases
│       └── presentation/  # Screens + ViewModels
├── navigation/            # NavGraph + Screen sealed class
├── di/                    # Hilt modules (Network, Repository)
├── WmsApplication.kt
└── MainActivity.kt
```

## Adding new features
Follow the same `feature/<name>/{data,domain,presentation}` structure.  
Wire up DI in `di/` and add routes to `navigation/NavGraph.kt`.

## Backend auth endpoints used
| Screen | Method | Endpoint |
|--------|--------|----------|
| Login  | POST   | `/api/users/login` |
| Signup | POST   | `/api/users/register` |

> **Note:** Registration always creates a `status=pending` account that requires admin approval before the user can access protected features.
