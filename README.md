# choucair-web-screenplay

[![CI](https://github.com/sebasmd-projects/choucair-web-screenplay/actions/workflows/ci.yml/badge.svg)](https://github.com/sebasmd-projects/choucair-web-screenplay/actions/workflows/ci.yml)

Automatización de pruebas **web end-to-end** sobre la tienda de demostración [SauceDemo](https://www.saucedemo.com), construida con **Serenity BDD**, el patrón **Screenplay** y **Cucumber** (Gherkin en español).

## Flujos automatizados

| Feature | Tag | Cobertura |
|---|---|---|
| `authentication.feature` | `@authentication` | Login exitoso, usuario bloqueado, credenciales inválidas (esquema con ejemplos) y logout. |
| `purchase.feature` | `@purchase` | Compra completa: login, dos productos, validación del carrito, datos de envío, subtotal del resumen = suma de precios y mensaje *Thank you for your order!*. Incluye validaciones de datos incompletos. |
| `cart.feature` | `@cart` | Agregar y eliminar productos, contador del carrito, carrito vacío y ordenamiento por precio (bajo a alto y alto a bajo). |

El tag `@smoke` marca los escenarios mínimos de cada flujo.

## Stack tecnológico

| Componente | Versión |
|---|---|
| Java (Amazon Corretto) | 21 |
| Gradle (wrapper, DSL Groovy) | 9.3.1 |
| Serenity BDD (core, cucumber, screenplay, screenplay-webdriver, ensure) | 5.4.2 |
| Plugin `net.serenity-bdd.serenity-gradle-plugin` | 5.4.2 |
| Cucumber (JUnit Platform Engine) | 8.0.4 |
| JUnit Platform Suite (JUnit BOM) | 5.12.2 |
| AssertJ / Hamcrest / SLF4J Simple | 3.27.3 / 3.0 / 2.0.17 |
| Navegador | Google Chrome (el driver lo gestiona Selenium Manager) |

## Estructura del proyecto

```
choucair-web-screenplay/
├── build.gradle / settings.gradle / gradle.properties
├── gradlew / gradlew.bat / gradle/wrapper/
├── serenity.properties
├── .github/workflows/ci.yml          Pipeline de GitHub Actions
├── .run/*.run.xml                    Configuraciones de IntelliJ (tareas Gradle)
├── docs/evidencias/                  Resumen de una ejecución de referencia
└── src/test/
    ├── java/co/com/choucair/saucedemo/
    │   ├── runners/                  CucumberTestSuite
    │   ├── stepdefinitions/          Login, Purchase, Cart + ParameterDefinitions (Cast/OnStage)
    │   ├── tasks/                    Login, Logout, AddProductsToCart, RemoveProductFromCart, OpenCart,
    │   │                             Checkout, FinishPurchase, SortProducts, OpenTheApplication
    │   ├── questions/                ErrorMessage, CartBadge, ProductsInCart, OrderSubtotal,
    │   │                             ConfirmationMessage, ProductPrices, PageTitle
    │   ├── userinterfaces/           LoginPage, InventoryPage, HeaderMenu, CartPage,
    │   │                             CheckoutInformationPage, CheckoutOverviewPage, CheckoutCompletePage
    │   ├── models/                   Credentials, CustomerInformation, SortOrder
    │   └── utils/                    Constants, TestData, Prices
    └── resources/
        ├── features/                 authentication.feature, purchase.feature, cart.feature
        ├── serenity.conf             Chrome, headless configurable, URL base y entornos
        ├── junit-platform.properties
        └── cucumber.properties
```

### Patrón Screenplay

- **Actors**: `OnStage` + `OnlineCast`; el actor se resuelve desde el Gherkin con el parámetro `{actor}`.
- **Tasks**: acciones de negocio pequeñas y reutilizables (`Task.where(...)`).
- **Questions**: devuelven valores de la interfaz; las aserciones viven en los *step definitions* (`seeThat`, `Ensure`, AssertJ).
- **User interfaces**: `Target` con localizadores estables (`id`, `data-test`).
- **Modelos**: `Credentials`, `CustomerInformation` y `SortOrder` transportan los datos de prueba (`Esquema del escenario` + `Ejemplos` y `DataTable`).

## Prerrequisitos

- **Amazon Corretto 21** (JDK) y `JAVA_HOME` apuntando a él.
- **Git**.
- **IntelliJ IDEA** (Community o Ultimate) con los plugins de Gradle y Cucumber for Java (opcional para resaltar Gherkin).
- **Google Chrome** instalado (Selenium Manager descarga el chromedriver correspondiente).
- Acceso a internet hacia `https://www.saucedemo.com`.

No es necesario instalar Gradle: se usa el wrapper (`gradlew`).

## Abrir el proyecto en IntelliJ IDEA

1. `git clone https://github.com/sebasmd-projects/choucair-web-screenplay.git`
2. En IntelliJ: **File > Open** y seleccionar la carpeta del proyecto (o el archivo `build.gradle`) y confirmar **Open as Project**.
3. En **Settings > Build, Execution, Deployment > Build Tools > Gradle** verificar que *Gradle JVM* sea Corretto 21.
4. Esperar la sincronización de Gradle. Las configuraciones de ejecución de `.run/` aparecen en el selector superior (todas las pruebas, headless, por tag y generación del reporte).

## Ejecución

### Linux y macOS

```bash
./gradlew clean test aggregate                          # navegador visible (headless desactivado por defecto)
./gradlew clean test aggregate -Dheadless.mode=true     # sin interfaz gráfica (CI)
```

### Windows (PowerShell o CMD)

```powershell
.\gradlew.bat clean test aggregate
.\gradlew.bat clean test aggregate -Dheadless.mode=true
```

### Ejecución por tags

El filtro usa expresiones de tags de Cucumber mediante `-Dcucumber.filter.tags`:

```bash
./gradlew clean test aggregate -Dcucumber.filter.tags="@smoke"
./gradlew clean test aggregate -Dcucumber.filter.tags="@authentication"
./gradlew clean test aggregate -Dcucumber.filter.tags="@purchase"
./gradlew clean test aggregate -Dcucumber.filter.tags="@cart"
./gradlew clean test aggregate -Dcucumber.filter.tags="@smoke and @cart"
./gradlew clean test aggregate -Dcucumber.filter.tags="not @smoke"
```

En Windows PowerShell conviene escribir el argumento entre comillas simples: `'-Dcucumber.filter.tags=@smoke'`.

### Propiedades útiles

| Propiedad | Descripción |
|---|---|
| `-Dheadless.mode=true` | Ejecuta Chrome sin interfaz gráfica. Por defecto está en `false` (ver `serenity.conf`). |
| `-Dcucumber.filter.tags="..."` | Filtra escenarios por tag. |
| `-Denvironment=qa` | Selecciona el bloque `environments` de `serenity.conf`. |
| `-Dwebdriver.driver=firefox` | Cambia de navegador (requiere que esté instalado). |

## Reportes

`./gradlew clean test aggregate` genera el reporte de Serenity en:

```
target/site/serenity/index.html
```

Ábralo con cualquier navegador. Incluye resultados por feature, escenario y paso, capturas de pantalla y el resumen de cobertura funcional. El archivo `target/site/serenity/summary.txt` contiene el conteo de escenarios; una ejecución de referencia se conserva en `docs/evidencias/resumen-ejecucion.txt`.

La tarea `aggregate` se ejecuta siempre después de `test`, incluso si algún escenario falla.

## Integración continua

[![CI](https://github.com/sebasmd-projects/choucair-web-screenplay/actions/workflows/ci.yml/badge.svg)](https://github.com/sebasmd-projects/choucair-web-screenplay/actions/workflows/ci.yml)

El workflow `.github/workflows/ci.yml` (GitHub Actions) se dispara con:

- `push` y `pull_request` hacia `main`,
- ejecución manual (`workflow_dispatch`),
- ejecución diaria programada (cron).

Pasos: `actions/checkout@v4`, `actions/setup-java@v4` (Corretto 21), `gradle/actions/setup-gradle@v4`, `./gradlew clean test aggregate -Dheadless.mode=true`, resumen en `$GITHUB_STEP_SUMMARY` y publicación del reporte Serenity como artefacto `serenity-report` (`actions/upload-artifact@v4`, siempre).

## Versionamiento

Versionamiento semántico `MAYOR.MENOR.FIX`. Cada versión tiene un commit con el formato:

```
MAYOR.MENOR.FIX Título: breve descripción

* cambio
* cambio
```

y un tag anotado `vMAYOR.MENOR.FIX`. El detalle de cada versión está en [CHANGELOG.md](CHANGELOG.md).

| Versión | Contenido |
|---|---|
| 0.1.0 | Estructura base: Gradle 9.3.1, Corretto 21 y Serenity BDD |
| 0.2.0 | Autenticación: flujo de login y logout con Screenplay |
| 0.3.0 | Compra completa: flujo E2E de checkout |
| 0.4.0 | Carrito: agregar, eliminar y ordenar productos |
| 0.5.0 | Integración continua: workflow de GitHub Actions |
| 1.0.0 | Entrega: README, configuraciones IntelliJ y evidencias |

## Solución de problemas

- **Chrome no inicia o hay un chromedriver incompatible en el `PATH`**: Selenium Manager usa el driver del `PATH` si existe; elimínelo del `PATH` o actualícelo a la versión de su Chrome.
- **Ejecución como root o en contenedores**: la configuración ya incluye `--no-sandbox` y `--disable-dev-shm-usage`.
- **Nombres con tildes en reportes de Gradle en Linux**: use un locale UTF-8 (`export LC_ALL=C.UTF-8`); `gradle.properties` fija `file.encoding=UTF-8` para el daemon.
