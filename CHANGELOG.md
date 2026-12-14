Change Log
==========

## UNRELEASED
- `GooglePlayPublisher` and `GoogleSheetsReader` now also accept `GoogleCredentials` in place of a JSON key,
  for example credentials from Workload Identity Federation.

## 0.43.0 *(2026-11-26)*
- The `android.compile` version now supports minor API levels, for example `37.1`.

## 0.42.0 *(2026-11-16)*
- Update Kotlin to 2.4.21.
- Update Android Gradle Plugin to 9.5.1.
- Update SKIE to 0.10.16.
- Internal `applyPlatformConstraints` used by every plugin no longer use a deprecated
dependency notation that fails with Gradle 10.

## 0.41.0 *(2026-09-16)*
- The Appium plugin now takes the test cases from the published `appium-test-cases` library.
  Set the `fgp.appium.localTestCases` Gradle property to `true` to use the local
  `:testing:appium-tests` project instead.
- The Appium plugin is now compatible with Isolated Projects.
- `enableInternalPublishing` now explicitly disables javadoc JAR.

## 0.40.0 *(2026-09-14)*
- Update Kotlin to 2.4.20.
- Update Android Gradle Plugin to 9.4.0.
- `includeKhonshu` now also includes the local clone for plugin resolution, so that Khonshu's
  Gradle plugins, like `com.freeletics.khonshu.deeplinks`, are taken from it.
- The dependency rules check now ignores projects from included builds.

## 0.39.0 *(2026-07-21)*
- Update Kotlin to 2.4.10.
- Update Android Gradle Plugin to 9.3.0.

## 0.38.2 *(2026-06-24)*
- Disable Kotlin Compiler experimental features by default. Add optional opt-in
  via gradle properties - `fpg.kotlin.compiler.optInFeaturePreviews.<version>`. Versions supported:
  - `2_0` - enables `-Xconsistent-data-class-copy-visibility`.
  - `2_2` - enables `-Xcontext-parameters`, `-Xcontext-sensitive-resolution`, `-Xannotation-target-all`, `-Xannotation-default-target=param-property`.
  - `2_4` - enables `-Xcollection-literals`, `-Xallow-returns-result-of`, `-Xintrinsic-const-evaluation`.

## 0.38.1 *(2026-06-24)*
- Updated SKIE plugin with Kotlin 2.4.0 support.

## 0.38.0 *(2026-06-22)*
- Support Kotlin 2.4.0.

## 0.37.2 *(2026-06-22)*
- Add `abiValidation` extension null check.

## 0.37.1 *(2026-06-22)*
- Verify `abiValidation` extension is registered before configuring it.
- Opt-in for experimental language features now checks for Kotlin language version.

## 0.37.0 *(2026-05-18)*
- Remove the iOSX64 target completely. It was already disabled by default since 0.36.7 and is now removed to support new AndroidX versions that have dropped iosX64 support.

## 0.36.8 *(2026-04-29)*
- Throw exception if slack webhook fails when sending a message using SlackMessageCli.kt

## 0.36.7 *(2026-04-27)*
- Make iOS x64 target optional and off by default. It can be enabled with `fgp.kotlin.targets.ios` Gradle property.

## 0.36.6 *(2026-03-30)*
- Remove `-Xenhance-type-parameter-types-to-def-not-null` compiler flag. This flag is built into Kotlin 2.3.20.

## 0.36.5 *(2026-02-02)*

- Maintenance release compatible with publish plugin 0.36.0.

## 0.36.4 *(2026-01-27)*

- Disable `annotation-in-metadata` compiler flag. This fixes compilation issue with Kotlin 2.3.0.

## 0.36.3 *(2026-01-12)*

- Fixed output directory for reports in more places.


## 0.36.2 *(2026-01-12)*

- Added `GradleDependenciesCli` to help sorting dependency declarations.
- Disabled `failOnNoDiscoveredTests` for Android targets.
- Disabled `progressiveMode` for Gradle plugins because they target older Kotlin language versions.
- Fixed output directory for reports.


## 0.36.1 *(2025-11-26)*

- Add AGP 9 compatibility.
- `useRoom()` will now apply the room processor to each target instead of the common configuration.
- `addCommonTargets(limitToComposeTargets: Boolean = true)` will now include `watchosDeviceArm64()`.
- General improvements around task configuration and isolated projects.


## 0.36.0 *(2025-11-18)*

- All monorepo plugins are now KMP plugins.
- Added `useBurst()` for parameterized KMP tests.
- Enabled strict validation and AndroidX Gradle lint checks for Gradle plugins.


## 0.35.0 *(2025-11-18)*

- Use fork of Paparazzi and make it compatible with Android KMP targets.
- Stop enabling `Parcelize` by default.
- Remove `enableViewBinding` option.


## 0.34.1 *(2025-11-15)*

- Allow feature modules to depend on feature debug modules.
- Fix OSS publishing not having license information.


## 0.34.1 *(2025-11-14)*

- Fix dependency on abi dumb check task.


## 0.34.0 *(2025-11-14)*

- Replace publishing plugins with extension methods.
    - `com.freeletics.gradle.publish.oss` -> `enableOssPublishing()`
    - `com.freeletics.gradle.publish.internal` -> `enableInternalPublishing()`
- New `debug` project type for debug functionality. This allows replacing Android's `debug` build type
  which is only supported by Android and not by Android KMP.q
- Enable Android Lint by default for all project types.
- Enable kotlinx.serialization by default for nav modules.
- Enable abiValidation by default for all projects calling `enableOssPublishing`.
- Fix Android default dependencies not being applied to KMP projects.


## 0.33.0 *(2025-11-05)*

- Updated all multiplatform plugins to use the new `com.android.kotlin.multiplatform.library` plugin for Android
  targets.
- Monorepo multiplatform plugins now don't add any targets by default, use the following Gradle properties to
  add certain targets:
    - `fgp.kotlin.targets.android`
    - `fgp.kotlin.targets.jvm`
    - `fgp.kotlin.targets.ios`
- The `con.freeletics.gradle.gradle` plugin now has Android Lint enabled by default.
- Avoid "Unable to strip the following libraries, packaging them as they are" warnings for AndroidX graphics
  and datastore.
- Removed `android.min.<app>` support for min sdk versions.
- Removed `com.freeletics.gradle.jvm`, `com.freeletics.gradle.core.jvm` and `com.freeletics.gradle.domain.jvm` plugins.
- Removed `.android` suffix from plugin ids for core, domain, feature, nav and legacy plugins.


## 0.32.0 *(2025-09-08)*

- Add keep rule for native methods.
- Remove obsolete `-dontusemixedcaseclassnames` from default proguard rules.
- Improve how the app type is computed for dependency rule checks.
- Add `KtFmtCli` to `scripts-formatting` to allow using ktfmt as alternative to ktlint.
- Enable certain ktlint options by default:
    - `ktlint_ignore_back_ticked_identifier = true`
    - `ktlint_function_naming_ignore_when_annotated_with = Composable`
    - `ktlint_standard_no-unused-imports = enabled`
    - `ktlint_standard_annotation = disabled`
- Enable lint baseline for KMP desktop apps.
- Fix Android default dependencies being incorrectly applied to KMP projects.
- Add `com.freeletics.gradle.appium` plugin.


## 0.31.0 *(2025-08-11)*

- Add `useComposeResources()` to multiplatform DSL.
- Explicitly set Kotlin language version and api version for Gradle plugins.
- Fix default package name logic for app modules with a platform suffix.


## 0.30.2 *(2025-08-04)*

- Fix default package name logic for the non monorepo plugins.


## 0.30.1 *(2025-08-01)*

- Add missing `com.freeletics.gradle.core.multiplatform` and `com.freeletics.gradle.core.multiplatform` plugin ids.


## 0.30.0 *(2025-08-01)*

- Update the default package name logic to be less verbose, handles dashes and camel case better and supports different prefixes for different products.
    - The default prefix is defined with `fgp.defaultPackageName`.
    - Different prefixes can be defined with `fgp.defaultPackageName.{product}`.
    - Use `fgp.useLegacyPackageNaming=false` to keep the old behavior.
- Ignore `AndroidGradlePluginVersion` lint check to avoid random failures.
- Update to AWS Kotlin SDK with resolved okhttp 5.0.0 conflict.
- Updated ktlint to 1.7.1.


## 0.29.0 *(2025-07-21)*

- Add multiplatform variants of all monorepo plugins (core, domain, feature, nav, app).
- `addCommonTargets` now has a `limitToComposeTargets` parameter to only add targets supported by Compose
- Add option to include `iosX64` in iOS targets (off by default)
- Improve automatically created platform to consider iOS KMP artifacts
- Removed `useDagger`, `useDaggerWithKhonshu` and `useDaggerWithComponent` methods
- Removed `fgp.metro.migrationEnabled` and `fgp.metro.interop` properties
- Fix NPE for `rolloutPercentage` in `versionsInTrack`
- Disable `GradleDependency` lint check to avoid random failures


## 0.28.0 *(2025-07-07)*

- Add `useSqlDelight` to `freeletics` extension
- Expose `downloadApkTo` from `GooglePlayPublisher` to download the universal apk of a given version.
- Add `rolloutPercentage` to result returned by `versionsInTrack`


## 0.27.3 *(2025-06-26)*

- fix kotlin.io.path.ExperimentalPathApi for multiplatform projects


## 0.27.2 *(2025-06-26)*

- opt in to the following stdlib APIs by default
    - kotlin.ExperimentalStdlibApi
    - kotlin.time.ExperimentalTime
    - kotlin.uuid.ExperimentalUuidApi
    - kotlin.io.path.ExperimentalPathApi
- disable `NewerVersionsAvailable` lint check


## 0.27.1 *(2025-06-25)*

- remove `-Xnested-type-aliases` because it triggers prerelease flags


## 0.27.0 *(2025-06-25)*

- Kotlin 2.2.0
- Android Gradle Plugin 8.11.0
- `com.freeletics.gradle:scripts-circleci` was removed
- fix some issues for `com.freeletics.gradle:scripts-github`


## 0.26.1 *(2025-06-22)*

- Publish through Central Portal instead of Sonatype OSSRH


## 0.26.0 *(2025-06-13)*

- New `com.freeletics.gradle:scripts-github` artifact that contains helpers
  for writing kts scripts that run in a Github Actions environment.
- Support Parazzing configurations in `java-platform` to force layoutlib to newer versions more easily
- Fix `-Xannotations-in-metadata` not being added in Kotlin 2.2


## 0.25.0 *(2025-05-28)*

- Add forward compatibility with Kotlin 2.2.0 compiler options
- Enable context parameters by default in Kotlin 2.2.0
- Added `verifyLicenses` task that runs as part of `check` to confirm the license acknowledgements are up to date
- Stop disabling klib publishing
- Enable `enable dagger.useBindingGraphFix` option
- Updated ktlint to 1.6.0


## 0.24.0 *(2025-05-12)*

- Update AGP to 8.10.0
- Add `useMetro()` that adds Metro
- Add `useKhonshu()` that adds Metro + Khonshu
- Add `fgp.metro.migrationEnabled` property that makes the existing `useDagger...()` methods use Metro instead
- Add `fgp.metro.interop` that in the migration mode enables Metro's interop with Dagger/Anvil annotations


## 0.23.1 *(2025-04-14)*

- Don't ship pre-release Kotlin compiler code.


## 0.23.0 *(2025-04-14)*

- Add `com.freeletics.gradle.codegen` plugin that allows generating
  code through a provided `CodeGenerator`
- Fix issue with adding repositories in projects using Kotlin/JS


## 0.22.0 *(2025-04-08)*

- Updated for Kotlin 2.1.20
- Add `-Xannotation-default-target=param-property` compiler option


## 0.21.0 *(2025-03-26)*

- Updated for Gradle 8.13
- Dependency updates


## 0.20.0 *(2024-12-11)*

- Updated to Kotlin 2.1.0
- Enable new Kotlin language features
  - [Guard conditions in when with a subject](https://kotlinlang.org/docs/whatsnew21.html#guard-conditions-in-when-with-a-subject) (`-Xwhen-guards`),
  - [Non-local break and continue](https://kotlinlang.org/docs/whatsnew21.html#non-local-break-and-continue) (`-Xnon-local-break-continue`)
  - [Multi-dollar string interpolation](https://kotlinlang.org/docs/whatsnew21.html#multi-dollar-string-interpolation) (`-Xmulti-dollar-interpolation`)
- New Gradle properties to configure Kotlin compiler daemon:
  - enable [`extraWarnings` option](https://kotlinlang.org/docs/whatsnew21.html#extra-compiler-checks) in the
    compiler by default, can be disabled by setting `fgp.kotlin.extraWarnings=false`
  - replaced the `fgp.kotlin.allowWarnings` property with `fgp.kotlin.warningsAsErrors` (defaults to true)
  - allow easily suppressing deprecation warnings by setting `fgp.kotlin.suppressDeprecationWarnings=true`
    (defaults to false)


## 0.19.2 *(2024-12-02)*

- Disable progressive mode for kapt stub generation when not using K2.
- Fix `Content-Type` not being set correctly when uploading html files to s3.
- Don't report `com.freeletics.gradle:minify-common` and `com.freeletics.gradle:minify-crashlytics` as unused dependencies
  since they're added by default.


## 0.19.1 *(2024-11-27)*

- When uploading html files to s3, set the `Content-Type` to `text/html`.


## 0.19.0 *(2024-11-26)*

- New `com.freeletics.gradle:scripts-s3` artifact that contains helpers
  for interacting with S3.
- Fix `GoogleSheetsReader` expecting a base64 encoded json key.


## 0.18.0 *(2024-11-15)*

- New `com.freeletics.gradle:scripts-google` artifact that contains helpers
  for interacting with the Google Play and Google Sheets APIs.


## 0.17.1 *(2024-11-13)*

- Fix repository name for internal artifacts.


## 0.17.0 *(2024-11-13)*

- Added `useSkie`, `useKopy`, and `usePoko` to enable the respective plugins.
- Added new `versionBasedOnDate` method and several overloads of `computeVersionName`
  and `computeVersionCode` to make using them easier.
- New `com.freeletics.gradle:scripts-circleci` artifact that contains helpers
  for writing kts scripts that run in a CircleCI environment or interact
  with CircleCI.
- New `com.freeletics.gradle:scripts-slack` artifact that makes it easy
  to write kts scripts that send Slack messages.
- Updated ktlint to 1.4.1.
- `usePaparazzi()` will now apply the official Paparazzi release instead of the Freeletics
  Paparazzi fork.
- The `com.freeletics.gradle.root` plugin is now shipped in the same artifact as the others.
- Removed `fgp.kotlin.anvilKsp` and `fgp.kotlin.anvilKspWithComponent`. Anvil is now always run
  through the [Anvil KSP fork](https://github.com/zacsweers/anvil).
- Removed enforcing a Gradle Daemon JVM by setting `java-gradle` in the version catalog. Use
  Daemon JVM toolchains instead (run `updateDaemonJvm` task).


## 0.16.0 *(2024-10-07)*

- Update Kotlin to 2.0.20.
- Enable `-Xconsistent-data-class-copy-visibility` by default.
- Add WASM/WASI to the list of common multiplatform targets.
- Bring back `fgp.kotlin.daggerKsp` option since Dagger KAPT can be faster than Dagger KSP.


## 0.15.0 *(2024-08-09)*

- Update ktlint to 1.3.1.
- Updated `fgp.kotlin.anvilKsp` and `fgp.kotlin.anvilKspWithComponent` to use the
  [Anvil fork](https://github.com/zacsweers/anvil).
- Removed `fgp.kotlin.daggerKsp`, whether Dagger is used through KSP is now controlled by
  `fgp.kotlin.anvilKspWithComponent`.
- Avoid warning about setting `buildFeatures.compose`.


## 0.14.0 *(2024-06-13)*

- Fixed issue with Kotlin compiler options not being applied to multiplatform targets.
- Removed `useMoshi`.


## 0.13.0 *(2024-06-06)*

- Update Kotlin to 2.0.0.
- `dependencyResolutionManagement.repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS` is now always
  enabled. The opt out Gradle property `fgp.kotlin.multiplatformProject` is not used anymore.
- `useDagger` and `useSerialization` can now be used in multiplatform projects.


## 0.12.2 *(2024-05-15)*

- Support for Crashlytics Gradle Plugin 3.0.0.


## 0.12.1 *(2024-04-24)*

- Add support for using Compose in Kotlin 2.0.0 through the new Compose compiler
  plugin that is shipped as part of Kotlin.
- Only enable Kotlin's progressive mode if the language version matches or
  exceeds the current Kotlin version.
- Separate activating Anvil KSP for app modules from library modules. This
  allows using Anvil KSP and K2 in most of the code base until Anvil KSP
  is supporting contributed subcomponents.
- `addIosTargets` now is not creating a framework anymore. `addIosTargetsWithXcFramework`
  can be used for that instead.
- Don't publish build scans by default.


## 0.12.0 *(2024-04-04)*

- Add mechanism to override version catalog versions through Gradle properties. The property should have
  `fgp.version.override.<name-of-version-in-catalog>` as name.
- Add support for setting a `room.schemaLocation`.
- Add support for enabling kotlinx.serialization through `useSerialization()`.
- Set `-Xjdk-release` option for Kotlin/JVM projects.
- Update the setup for Anvil KSP to support Anvil 2.5.0.
- Removed options for Khonshu's experimental navigation.
- Fixed missing `wasmJs` test targets warning.


## 0.11.0 *(2024-02-21)*

- `addCommonTargets` now adds the `wasmJs` target.
- `addIosTargets` doesn't add `iosX64` anymore.
- Expose the created framework for `addIosTargets`.


## 0.10.1 *(2024-02-02)*

- Actually don't apply gr8 anymore.


## 0.10.0 *(2024-02-02)*

- `com.freeletics.gradle.gradle` does not apply gr8 and best-practices anymore.
- Updated dependencies.


## 0.9.0 *(2023-12-01)*

- Updated to Gradle 8.5.
- Updated to Kotlin 1.9.20.
- Updated to AGP 8.5.
- Support for AGP 8.3.0 alpha.
- `com.freeletics.gradle.app` now enables `generateLocaleConfig` by default.
- The build number logic has been changed from major version 24 on (2024 releases), see
  [#205](https://github.com/freeletics/freeletics-gradle-plugins/pull/205) for more details.
- Removed parts of the legacy project config in monorepo plugins
- Updated to Kotlin 1.9.20 and enabled the default hierarchy template for multiplatform projects.
- `addIosTargets` with enabled XcFrameworks and `com.freeletics.gradle.publish.internal` applied
  will automatically set up everything to publish the framework (as zip) to Maven repositories
- Suppress compiler warning about expect/actual classes being experimental


## 0.8.1 *(2023-10-20)*

- Only use the root project as `java-platform` on projects using the monorepo
  plugins
- Don't make `khonshu-codegen-runtime` dependency required for `useDagger()`.


## 0.8.0 *(2023-10-18)*

- Default dependencies are now defined through the `default-all`, `default-all-compile`,
  `default-android` and `default-android-compile` bundles which are automatically added
  to all modules if the bundle exists.
- Default test dependencies are now defined through the `default-test`,
  `default-test-compile` and `default-test-runtime` bundles.
- Default lint check dependencies are now defined through the `default-lint` bundle.
- The root plugin is now automatically applying the `java-platform` plugin and adds all
  version catalog entries to the platform. The monorepo plugins are also automatically
  using the rootProject as platform.
- The `check` task now depends on `checkDependencyRules` and `verifyPaparazzi`.
- Disable the `assemble*` and lint reporting tasks for libraries in the monorepo plugins
  to avoid accidentally running too many tasks when running something like `./gradlew assemble`,
  `./gradlew check`, `./gradlew build` or `./gradlew lint`.


## 0.7.2 *(2023-09-29)*

- For KMP libraries with an Android target only publish the `release` variant by default.
- Fix error caused by `ProcessGoogleResourcesTask`.
- Fix OSS publish plugin not including licenses.


## 0.7.0 *(2023-09-28)*

- Consolidated the Gradle plugins into one module and merged common with base plugins. As a result
  the `common` was removed from plugin ids. For example `com.freeletics.gradle.common.jvm` is now
  `com.freeletics.gradle.jvm`.
- Plugin ids that previously used a `-` now use a `.`, e.g. `com.freeletics.gradle.core-android` is now
  `com.freeletics.gradle.core.android`.
- `enableCompose()` in the `android` block was replaced with a top level `useCompose()` function that
  applies the Jetbrains Compose plugin for non Android projects.
- It's now possible to easily get Compose compiler reports by setting `fgp.compose.enableCompilerMetrics=true`
  and/or `fgp.compose.enableCompilerReports=true`.
- The `useRoom()` option will now automatically enable Room's Kotlin codegen.
- Paparazzi verify deltas are now automatically copied to the root projects `build/reports` directory.
- Support for Licensee 1.8.0.
- Support for Khonshu 0.17.0.
- Fix configuration cache compatibility of `checkDependencyRules`


## 0.6.1 *(2023-09-11)*

- Downgrade Ktlint because of [KT-60813](https://youtrack.jetbrains.com/issue/KT-60813).


## 0.6.0 *(2023-09-08)*

- Updated logic of how version code and name are calculated to only consider tags. Branch names
  and the commit count are not considered anymore.
- Updated experimental options to use Dagger, Anvil and Khonshu through KSP.
- Ktlint 1.0.0
- Updated dependencies.


## 0.5.0 *(2023-08-09)*

- Moved Android/JVM/Multiplatform specific DSL methods into sub-extensions.
- It's now possible to change the Android build tools version by setting `android.buildTools`
  in the version catalog.
- Add workaround to incremental build issue in Android's merge Java resources task.
- Removed `enableAndroidTests` from the DSL.
- Added flags to use Moshi, Anvil and Khoshu through KSP.
- Addded `consumerProguardFile` to Android DSL.
- Adapt `includeKhonshu` for the latest release.


## 0.4.0 *(2023-07-19)*

- now requires Kotlin 1.9.0
- `useRoom` will now use KSP
- the `fgp.kotlin.ksp` property was removed
- new `fgp.kotlin.daggerKsp` property to use KSP with Dagger
- `discoverProjects` and `discoverProjectsIn` now have a boolean parameter to declare
  whether kts build files are used or nor
- project auto-disovery works better with the configuration cache by scanning less
  directories and limiting the project depth (project auto discovery generally does
  not work well with Gradle 8.1 and 8.2 because of a performance issue)
- when enabling Dagger the new `dagger.warnIfInjectionFactoryNotGeneratedUpstream` flag
  is enabled automatically
- Multiplatform: new `addAndroidTarget` method to add Android as a target
- Multiplatform: `addCommonTargets` now has a parameter to skip adding `androidNative*` targets


## 0.3.8 *(2023-07-10)*

- adjust APIs and expected version catalog names for MAD -> Khonshu renaming


## 0.3.7 *(2023-06-28)*

- fix auto project discovery failing with error
- fix some properties being required by the settings plugin unintenionally


## 0.3.6 *(2023-06-27)*

- adjust auto discovery to work better with Gradle 8.1 config cache
    - make it possible to disable the default auto discovery
    - add `discoverProjects` to settings extension which works like the default discovery
    - add `discoverProjectsIn` to settings extension which allows only search specified folders for proects
- change expected `fl-whetstone-...` version catalog names to `mad-whetstone-...`
- make it possible to enable mad experimental navigation through settings extension (`useMadExperimentalNavigation()` and `experimentalNavigation` parameter on `inlu)


## 0.3.4 *(2023-05-09)*

- fix issue with the `standard_final-newline` ktlint rule


## 0.3.3 *(2023-05-08)*

- Support ktlint 0.49.0
- `addCommonTargets` will now add all [tier 1, 2 and 3 Kotlin/Native targets](https://kotlinlang.org/docs/native-target-support.html)


## 0.3.2 *(2023-04-19)*


- Don't pass jvm specific compiler args to multiplatform compile tasks
- Fix `includeMad` in settings plugin
- Ignore unused dependency warning for `() -> java.io.File?` caused by KGP 1.8.20


## 0.3.1 *(2023-04-17)*

- Fixes exception when running `generatePluginVersion`


## 0.3.0 *(2023-04-17)*

- Changes for Kotlin 1.8.20 and AGP 8.0
- Enable `STABLE_CONFIGURATION_CACHE` feature preview by default, can be disabled with `fgp.stableConfigurationCache=false`
- Improve default repository filters
  - Stop trying to load snapshots from maven central
  - Only load snapshots from snapshot repositories
  - Added ability to pass an AndroidX snapshot repository id to the `snapshot` function
  - Fix compose compiler snapshots not working because of exclusiveContent
- `com.freeletics.gradle.common.publish.oss`: automatically enable `explicitApi` mode
- Fix configuration caching for `generatePluginVersion` task
- Improved gr8 config to reduce warnings
- Kotlin compiler options are now configured for `KotlinCompilationTask` instead of `KotlinCompile`
  which will include compilation of non jvm targets
- Added `com.freeletics.gradle:scripts` which contains classes to run ktlint from a kts script


## 0.2.3 *(2023-03-24)*

- Make uploading native symbols to Crashlytics optional by adding a boolean parameter to `enableCrashReporting(...)`. This
  defaults to `false`.
- When using the oss publish plugin automatically apply Dokka and disable Dokka for `-SNAPSHOT` builds.


## 0.2.2 *(2023-03-22)*

- don't create a `clean` task in the root plugin


## 0.2.1 *(2023-03-22)*

#### Common

- create shared `native` source sets when using `addCommonTargets` in the MPP plugin
- add `com.freeletics.gradle.common.android.app` plugin for app modules with the same functionality as the existing library module plugin

#### Monorepo

- only enable Crashlytics for release builds with real versioning to improve build caching of developer/ci release builds
- stop allowing nav modules to depend on legacy modules


## 0.2.0 *(2023-03-13)*

- initial release
