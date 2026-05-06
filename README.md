# CineApp 🎬

Aplicativo Android para visualização de filmes em cartaz nos cinemas brasileiros.

## Conceitos implementados para a atividade

| Conceito | Onde está implementado |
|---|---|
| **Bottom Navigation** | `MainActivity.kt` + `res/menu/bottom_nav_menu.xml` + `activity_main.xml` |
| **Data class** | `model/Filme.kt` e `model/SnackItem.kt` |
| **Entity (Room)** | `data/FilmeEntity.kt` — anotada com `@Entity` |
| **RecyclerView** | `FilmesFragment.kt` + `adapter/FilmeAdapter.kt` + `fragment_filmes.xml` |
| **Fragments (3x)** | `FilmesFragment`, `PerfilFragment`, `PipocaFragment` |
| **Ciclo de vida** | Logs com `TAG` em TODOS os fragments e na MainActivity (`Log.d`) |

---

## Como importar no Android Studio Panda 2025.3.4

### Opção A — Importar a pasta (recomendada)

1. Abra o Android Studio
2. `File > Open`
3. Navegue até a pasta `CineApp/` e clique em **OK**
4. Aguarde o sync do Gradle terminar
5. Execute em um emulador ou dispositivo físico com **API 24+**

### Opção B — Criar projeto manualmente

Se preferir criar um projeto novo e colar os arquivos:

1. **New Project > Empty Views Activity**
   - Name: `CineApp`
   - Package: `com.example.cineapp`
   - Language: Kotlin
   - Min SDK: API 24

2. Substitua o `app/build.gradle` pelo arquivo fornecido

3. Copie todos os arquivos `.kt` para `app/src/main/java/com/example/cineapp/`
   mantendo a estrutura de pastas:
   ```
   cineapp/
   ├── MainActivity.kt
   ├── adapter/
   │   └── FilmeAdapter.kt
   ├── data/
   │   ├── AppDatabase.kt
   │   ├── FilmeDao.kt
   │   ├── FilmeEntity.kt
   │   └── FilmeRepository.kt
   ├── fragment/
   │   ├── FilmesFragment.kt
   │   ├── DetalheFilmeFragment.kt
   │   ├── PerfilFragment.kt
   │   └── PipocaFragment.kt
   └── model/
       ├── Filme.kt
       └── SnackItem.kt
   ```

4. Substitua os arquivos em `res/`:
   - `layout/` → todos os XML de layout
   - `menu/` → `bottom_nav_menu.xml`
   - `drawable/` → ícones vetoriais
   - `color/` → `bottom_nav_color.xml`
   - `values/` → `colors.xml`, `strings.xml`, `themes.xml`

5. Substitua o `AndroidManifest.xml`

6. Sync Gradle e execute

---

## Visualizando os logs do ciclo de vida

No Android Studio, abra o **Logcat** e filtre por:
- `FilmesFragment` — para ver o ciclo do Fragment de filmes
- `PerfilFragment` — para ver o ciclo do Fragment de perfil
- `PipocaFragment` — para ver o ciclo do Fragment de pipoca
- `MainActivity` — para ver o ciclo da Activity principal

Cada método (onCreate, onStart, onResume, etc.) aparece logado com emoji para facilitar a identificação.

---

## Estrutura do projeto

```
CineApp/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/cineapp/
│       │   ├── MainActivity.kt
│       │   ├── adapter/FilmeAdapter.kt
│       │   ├── data/
│       │   │   ├── AppDatabase.kt
│       │   │   ├── FilmeDao.kt
│       │   │   ├── FilmeEntity.kt
│       │   │   └── FilmeRepository.kt
│       │   ├── fragment/
│       │   │   ├── DetalheFilmeFragment.kt
│       │   │   ├── FilmesFragment.kt
│       │   │   ├── PerfilFragment.kt
│       │   │   └── PipocaFragment.kt
│       │   └── model/
│       │       ├── Filme.kt
│       │       └── SnackItem.kt
│       └── res/
│           ├── color/bottom_nav_color.xml
│           ├── drawable/ (ícones)
│           ├── layout/ (todos os XMLs de tela)
│           ├── menu/bottom_nav_menu.xml
│           └── values/ (cores, strings, tema)
├── build.gradle
├── gradle/libs.versions.toml
├── gradle.properties
└── settings.gradle
```
