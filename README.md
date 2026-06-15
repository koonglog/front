# 쿵로그 Android App

## 프로젝트 소개

쿵로그 Android App은 공동주택 입주민이 층간소음 현황을 확인하고, 소음 로그를 조회하며, 중재 요청을 작성·확인할 수 있도록 구현한 Android 애플리케이션입니다.

이 앱은 입주민 관점에서 층간소음 문제를 더 직관적으로 확인하고 대응할 수 있도록 홈, 로그, 중재 기능을 중심으로 구성되었습니다. 홈 화면에서는 현재 소음 상태와 공지사항을 확인할 수 있고, 로그 화면에서는 소음 발생 기록과 최근 패턴을 확인할 수 있습니다. 중재 화면에서는 중재 요청을 작성하고, 수신·발신 중재 메시지를 확인하는 흐름을 제공합니다.

프로젝트는 Android 멀티 모듈 구조로 구성되어 있으며, `app`, `core`, `design`, `feature` 계층을 분리해 앱 진입점, 공통 모델, 디자인 시스템, 기능별 화면의 책임을 나누었습니다. UI는 Jetpack Compose 기반으로 구현했으며, 각 기능은 `home`, `log`, `mediation` 모듈로 분리되어 있습니다.

---

## 🙌 팀원 소개

|홍지현|
|:---:|
|<img src="https://github.com/Hongji03.png"  width="250" height="210">|
|[@Hongji03](https://github.com/Hongji03)|

---

## 문제 정의

층간소음 문제는 발생 여부를 단순히 인지하는 것만으로는 해결하기 어렵습니다. 입주민은 소음이 언제, 얼마나 자주, 어떤 형태로 발생했는지 확인할 수 있어야 하며, 필요한 경우 중재 요청을 통해 문제 상황을 전달할 수 있어야 합니다.

쿵로그 Android App은 입주민이 자신의 생활 공간에서 발생하는 소음 문제를 앱을 통해 확인하고, 중재 요청 흐름까지 이어갈 수 있도록 다음과 같은 문제를 해결하는 것을 목표로 합니다.

* 입주민이 현재 소음 상태를 직관적으로 확인하기 어려운 문제
* 최근 소음 발생 횟수와 패턴을 한눈에 파악하기 어려운 문제
* 소음 관련 공지사항을 앱 안에서 확인하기 어려운 문제
* 중재 요청을 작성하고 확인하는 흐름이 별도로 필요한 문제
* 기능이 늘어날수록 화면 코드와 공통 UI 코드가 복잡해지는 문제

---

## 주요 기능

### 1. 메인 네비게이션

* 홈, 로그, 중재 화면을 하단 네비게이션으로 이동
* 선택된 탭에 따라 아이콘과 텍스트 색상 변경
* 각 기능 화면을 독립적인 feature 모듈로 분리

관련 파일:

* `app/src/main/java/com/example/koonglog/MainApp.kt`
* `app/src/main/java/com/example/koonglog/MainScreen.kt`
* `app/src/main/java/com/example/koonglog/component/NavigationBar.kt`

### 2. 홈 화면

* 현재 소음 현황 섹션 제공
* “소음 측정하기” 버튼을 통해 측정 화면으로 이동
* 중재 진행 상태 카드 표시
* 아파트 공지사항 일부 노출
* 공지사항 더보기 화면 이동
* 공지사항 상세 화면 이동

관련 파일:

* `feature/home/src/main/java/com/example/home/HomeApp.kt`
* `feature/home/src/main/java/com/example/home/screen/HomeScreen.kt`
* `feature/home/src/main/java/com/example/home/screen/NoticeListScreen.kt`
* `feature/home/src/main/java/com/example/home/screen/NoticeDetailScreen.kt`

### 3. 소음 측정 화면

* 홈 화면에서 소음 측정 화면으로 이동
* 측정 중 상태를 보여주는 화면 구성
* 일정 시간 이후 측정 결과 화면으로 이동
* 결과 화면에서 소음 수준, 소음 단계, 설명 문구 표시

관련 파일:

* `feature/home/src/main/java/com/example/home/HomeApp.kt`
* `feature/home/src/main/java/com/example/home/screen/NoiseMeasurementScreen.kt`
* `feature/home/src/main/java/com/example/home/screen/NoiseMeasurementResultScreen.kt`

### 4. 소음 로그 화면

* 오늘의 소음 발생 횟수 표시
* 최근 평균 강도 표시
* 최근 소음 패턴 표시
* 최근 이벤트 로그 일부 표시
* 더보기 버튼을 통해 전체 로그 목록 화면 이동

관련 파일:

* `feature/log/src/main/java/com/example/log/LogApp.kt`
* `feature/log/src/main/java/com/example/log/screen/LogScreen.kt`
* `feature/log/src/main/java/com/example/log/screen/LogListScreen.kt`
* `feature/log/src/main/java/com/example/log/component/NoiseEventLogCardItem.kt`

### 5. 중재 화면

* 중재 메인 화면에서 미처리/완료 중재 건수 표시
* 새 중재 요청 작성 화면 이동
* 수신 중재 목록 화면 이동
* 발신 중재 목록 화면 이동
* 중재 상세 화면 이동

관련 파일:

* `feature/mediation/src/main/java/com/example/mediation/MediationApp.kt`
* `feature/mediation/src/main/java/com/example/mediation/screen/MediationScreen.kt`
* `feature/mediation/src/main/java/com/example/mediation/screen/ReceiveMediationScreen.kt`
* `feature/mediation/src/main/java/com/example/mediation/screen/SendMediationScreen.kt`
* `feature/mediation/src/main/java/com/example/mediation/screen/MediationDetailScreen.kt`

### 6. 새 중재 요청 작성

* 소음 유형 입력
* 소음 발생 시간대 입력
* 소음 발생 빈도 입력
* 입력값을 다음 화면으로 전달
* 전달된 값을 기반으로 중재 메시지 확인 화면 구성
* 전송 완료 시 Toast 메시지 표시 후 중재 메인 화면으로 복귀

관련 파일:

* `feature/mediation/src/main/java/com/example/mediation/screen/NewMediationScreen.kt`
* `feature/mediation/src/main/java/com/example/mediation/screen/CheckMediationScreen.kt`

### 7. 공통 디자인 시스템

* 앱 전역 색상 테마 제공
* 앱 전역 폰트 테마 제공
* `ThemeProvider`를 통해 Compose UI 전체에 디자인 토큰 적용
* 공통 TopBar 컴포넌트 제공

관련 파일:

* `design/src/main/java/com/example/design/theme/ThemeProvider.kt`
* `design/src/main/java/com/example/design/theme/color`
* `design/src/main/java/com/example/design/theme/font`
* `design/src/main/java/com/example/design/tob/bar/TopBar.kt`

### 8. 공통 모델 관리

* 공지사항, 소음 이벤트 로그 등 여러 feature에서 사용할 수 있는 공통 데이터 모델을 `core` 모듈에 분리

관련 파일:

* `core/src/main/java/com/example/core/model/NoticeItem.kt`
* `core/src/main/java/com/example/core/model/NoiseEventLogItem.kt`

---

## 기술 스택

### Language

* Kotlin

### Android

* Android SDK
* Jetpack Compose
* Material3
* AndroidX Core KTX
* AndroidX Lifecycle
* AndroidX Activity Compose
* Navigation Compose

### Architecture

* Android Multi Module
* Gradle Kotlin DSL
* Version Catalog

### UI

* Coil
* Glide
* Accompanist System UI Controller

---

## 아키텍처 및 구조

```mermaid
flowchart TD
    App[app 모듈] --> Main[MainActivity]
    Main --> Root[MainApp]
    Root --> BottomNav[하단 네비게이션]

    Root --> Home[feature home]
    Root --> Log[feature log]
    Root --> Mediation[feature mediation]

    Home --> Design[design 모듈]
    Log --> Design
    Mediation --> Design

    Home --> Core[core 모듈]
    Log --> Core
    Mediation --> Core
```

* `app 모듈`: 앱의 진입점과 전체 네비게이션을 담당합니다.
* `MainActivity`: Compose 화면을 실행하고 앱의 최상위 화면을 호출합니다.
* `MainApp`: 홈, 로그, 중재 기능의 상위 라우팅을 관리합니다.
* `하단 네비게이션`: 홈, 로그, 중재 탭 이동을 담당합니다.
* `feature home`: 홈, 공지사항, 소음 측정 화면을 담당합니다.
* `feature log`: 소음 통계 카드와 이벤트 로그 화면을 담당합니다.
* `feature mediation`: 중재 요청 작성, 확인, 수신/발신 목록, 상세 화면을 담당합니다.
* `design 모듈`: 색상, 폰트, 공통 UI 컴포넌트를 제공합니다.
* `core 모듈`: 여러 기능에서 공유하는 모델을 담당합니다.

프로젝트는 기능별 화면을 분리한 Android 멀티 모듈 구조입니다. `settings.gradle.kts`에서 `app`, `core`, `design`, `feature:home`, `feature:log`, `feature:mediation` 등 주요 모듈이 분리되어 있습니다.

화면 흐름은 `MainApp`에서 상위 탭 단위로 관리하고, 각 feature 모듈 내부에서 다시 자체 `NavHost`를 구성하는 방식입니다. 예를 들어 `HomeApp`은 홈, 공지 목록, 공지 상세, 소음 측정, 소음 측정 결과 화면을 내부 라우트로 관리하고, `MediationApp`은 중재 메인, 새 중재 요청, 메시지 확인, 수신 목록, 발신 목록, 상세 화면을 관리합니다.

---

## 핵심 구현 포인트

### 1. Android 멀티 모듈 구조 설계

프로젝트는 단일 앱 모듈에 모든 코드를 작성하지 않고, 기능과 책임에 따라 모듈을 분리했습니다.

* `app`: 앱 진입점과 전체 네비게이션
* `core`: 공통 모델
* `design`: 디자인 시스템
* `feature:home`: 홈, 공지사항, 소음 측정
* `feature:log`: 소음 로그
* `feature:mediation`: 중재

이 구조를 통해 기능별 화면 코드를 독립적으로 관리할 수 있고, 공통 UI나 모델은 별도 모듈에서 재사용할 수 있습니다.

### 2. Compose 기반 화면 구성

전체 UI는 Jetpack Compose 기반으로 구현되어 있습니다. 각 화면은 `@Composable` 함수로 구성되어 있으며, 화면 상태와 클릭 이벤트를 파라미터로 전달하는 방식으로 작성되어 있습니다.

예를 들어 홈 화면은 공지사항 목록, 공지 더보기 클릭, 공지 상세 클릭, 소음 측정 클릭 이벤트를 외부에서 전달받아 처리합니다. 이를 통해 UI와 네비게이션 로직을 분리할 수 있습니다.

### 3. 상위 네비게이션과 feature 내부 네비게이션 분리

`MainApp`에서는 홈, 로그, 중재와 같은 상위 탭 이동을 관리합니다. 각 feature 모듈 내부에서는 자체 `NavHost`를 사용하여 세부 화면 이동을 처리합니다.

이 방식은 전체 앱의 탭 구조와 기능별 세부 화면 흐름을 분리할 수 있다는 장점이 있습니다.

예시:

* `MainApp`: 홈, 로그, 중재 이동
* `HomeApp`: 홈, 공지 목록, 공지 상세, 소음 측정, 결과 화면 이동
* `LogApp`: 로그 메인, 로그 목록 화면 이동
* `MediationApp`: 중재 메인, 새 중재 요청, 메시지 확인, 수신/발신 목록, 상세 화면 이동

### 4. 하단 네비게이션 컴포넌트 구현

하단 네비게이션은 홈, 로그, 중재 이동을 담당하는 공통 컴포넌트입니다. 각 탭의 제목과 아이콘을 관리하고, 현재 선택된 탭에 따라 아이콘과 텍스트 색상을 변경합니다.

이를 통해 탭 UI를 일관되게 유지하고, 앱의 주요 기능으로 빠르게 이동할 수 있는 구조를 구현했습니다.

### 5. 디자인 시스템 모듈 분리

`design` 모듈은 앱 전역에서 사용하는 색상, 폰트, 공통 UI를 관리합니다. `ThemeProvider`는 `CompositionLocalProvider`와 `MaterialTheme`을 사용해 앱 전체에서 동일한 색상과 폰트 체계를 사용할 수 있도록 구성합니다.

이를 통해 각 화면에서 색상 값을 직접 하드코딩하는 것을 줄이고, `LocalColorTheme`을 통해 일관된 스타일을 적용할 수 있습니다.

### 6. 중재 요청 입력값 전달 구조

중재 요청 작성 화면에서는 사용자가 입력한 소음 유형, 발생 시간대, 발생 빈도를 다음 화면으로 전달합니다. `Uri.encode`를 사용해 문자열 인자를 안전하게 라우트에 포함하고, `navArgument`를 통해 확인 화면에서 값을 다시 꺼내 사용합니다.

이를 통해 여러 입력값을 기반으로 중재 메시지 확인 화면을 구성하고, 전송 완료 후 중재 메인 화면으로 복귀하는 흐름을 구현했습니다.

### 7. 소음 측정 후 결과 화면 전환

홈 화면에서 소음 측정 화면으로 이동하면, `LaunchedEffect`와 `delay`를 사용해 일정 시간 후 결과 화면으로 자동 이동합니다. 측정 화면은 사용자에게 측정 중인 상태를 보여주고, 결과 화면에서는 소음 수치와 단계, 설명 문구를 표시합니다.

---

## 트러블슈팅 및 기술적 고민

### 1. 기능별 화면이 늘어나는 문제

홈, 로그, 중재 등 화면이 늘어나면서 단일 모듈 안에 모든 코드를 작성하면 구조가 복잡해질 수 있습니다. 이를 해결하기 위해 기능별 feature 모듈을 분리하고, 각 기능 내부에서 자체 네비게이션을 관리하도록 구성했습니다.

### 2. 상위 탭 이동과 세부 화면 이동 분리

하단 탭은 앱 전체에서 유지되어야 하지만, 각 탭 내부에는 공지 상세, 로그 목록, 중재 상세처럼 별도의 세부 화면이 존재합니다. 이를 위해 `MainApp`에서 상위 탭 라우팅을 관리하고, 각 feature의 `HomeApp`, `LogApp`, `MediationApp`에서 내부 라우팅을 별도로 관리했습니다.

### 3. 공통 스타일 중복 문제

여러 화면에서 동일한 색상, 폰트, TopBar를 반복해서 사용해야 했기 때문에 `design` 모듈을 분리했습니다. `ThemeProvider`, `LocalColorTheme`, 공통 TopBar를 통해 디자인 일관성을 유지할 수 있도록 구성했습니다.

### 4. 중재 입력값을 화면 간 전달하는 방식

중재 요청 과정에서는 소음 유형, 시간대, 빈도처럼 여러 문자열 값을 다음 화면으로 전달해야 합니다. 단순 문자열을 라우트에 그대로 넣으면 공백이나 특수문자 때문에 문제가 생길 수 있으므로 `Uri.encode`를 사용해 안전하게 전달하도록 구현했습니다.

### 5. 소음 측정 화면의 자동 결과 전환

소음 측정 화면은 사용자가 버튼을 누르지 않아도 일정 시간 이후 결과 화면으로 넘어가는 흐름이 필요했습니다. 이를 위해 `LaunchedEffect`와 `delay`를 사용해 화면 진입 시점에 자동으로 결과 화면으로 이동하도록 구성했습니다.

---

## 폴더 구조

```text
front_app
├── app
│   └── src
│       └── main
│           └── java/com/example/koonglog
│               ├── MainActivity.kt
│               ├── MainApp.kt
│               ├── MainScreen.kt
│               └── component
├── core
│   └── src
│       └── main
│           └── java/com/example/core
│               └── model
├── design
│   └── src
│       └── main
│           └── java/com/example/design
│               ├── theme
│               └── tob
├── feature
│   ├── home
│   ├── log
│   ├── mediation
│   ├── login
│   └── mypage
├── gradle
│   └── libs.versions.toml
├── build.gradle.kts
└── settings.gradle.kts
```

### 주요 폴더 설명

* `app`: 앱 실행 진입점, 전체 네비게이션, 하단 네비게이션 관리
* `core`: 공통 모델 및 여러 feature에서 공유하는 코드 관리
* `design`: 색상, 폰트, 공통 UI 컴포넌트 관리
* `feature/home`: 홈, 공지사항, 소음 측정 화면 관리
* `feature/log`: 소음 로그 및 로그 목록 화면 관리
* `feature/mediation`: 중재 요청, 중재 목록, 중재 상세 화면 관리
* `gradle/libs.versions.toml`: 라이브러리 버전 카탈로그 관리

---

## 배운 점

* Android 멀티 모듈 구조를 적용해 기능별 화면과 공통 모듈을 분리하는 방법을 학습했습니다.
* Jetpack Compose를 사용해 선언형 UI 방식으로 화면을 구성하고, 클릭 이벤트와 화면 이동을 파라미터로 분리하는 방식을 경험했습니다.
* Navigation Compose를 활용해 상위 탭 라우팅과 feature 내부 라우팅을 분리하는 구조를 구현했습니다.
* `ThemeProvider`와 `CompositionLocalProvider`를 활용해 앱 전역 디자인 시스템을 구성하는 방법을 익혔습니다.
* 하단 네비게이션을 공통 컴포넌트로 구성하여 탭 이동과 선택 상태 스타일을 일관되게 처리하는 방법을 적용했습니다.
* `Uri.encode`와 `navArgument`를 활용해 화면 간 문자열 데이터를 안전하게 전달하는 방법을 경험했습니다.
* `LaunchedEffect`와 `delay`를 활용해 화면 진입 후 일정 시간이 지나면 자동으로 다음 화면으로 이동하는 흐름을 구현했습니다.
