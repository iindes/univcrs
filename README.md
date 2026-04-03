# Product Requirements Document — Y. Nam University Course Registration System

**Version:** 1.0  
**Last Updated:** 2026-03-31

---

## Table of Contents

1. [Overview](#1-overview)
2. [Background](#2-background)
3. [Goals](#3-goals)
4. [Users](#4-users)
5. [Features](#5-features)
6. [Non-Functional Requirements](#6-non-functional-requirements)
7. [Technical Stack](#7-technical-stack)
8. [Data & Persistence](#8-data--persistence)
9. [Distribution](#9-distribution)
10. [Out of Scope](#10-out-of-scope)

---

## 1. Overview

The Y. Nam University Course Registration System (CRS) is a desktop GUI application that allows students to browse and register for courses, and allows administrators to manage the course catalogue and student accounts. It is built with Java Swing and distributed as a self-contained native installer (`.dmg` on macOS, `.exe` on Windows).

---

## 2. Background

The CRS was originally a console-based Java application. This project upgrades it to a full graphical interface with the following motivations:

- The console UI created friction for non-technical users.
- A visual interface makes the system usable in a real academic setting.
- The application needed to be distributable without requiring Java to be pre-installed.

---

## 3. Goals

| # | Goal |
|---|------|
| G1 | Replace the console interface with a polished, accessible GUI |
| G2 | Preserve all original business logic without modification |
| G3 | Apply a consistent Frutiger Aero visual design language |
| G4 | Package the app as a native installer for macOS and Windows |
| G5 | Keep the original console program fully functional and untouched |

---

## 4. Users

| Role | Description | Access |
|------|-------------|--------|
| **Student** | University student who registers for courses | Student portal (login required) |
| **Admin** | University staff who manages courses and students | Admin portal (fixed credentials) |
| **Guest** | Unregistered visitor | Can create a new student account |

---

## 5. Features

### 5.1 Authentication

- **Student Login** — ID + password. Locked out after 4 failed attempts.
- **Admin Login** — Fixed credentials (`Admin` / `Admin001`).
- **Create Account** — Any visitor can register a new student account (ID, password, first/last name). Duplicate IDs are rejected.
- **Log Out** — Available on all authenticated screens; triggers an auto-save.

### 5.2 Student Portal

| Tab | Description |
|-----|-------------|
| All Courses | View the full course catalogue with status (Open / FULL). Register from this view. |
| Available Courses | Filtered view showing only courses with remaining seats. Register from this view. |
| My Courses | View courses the student is currently registered in. Withdraw from any course. |

### 5.3 Admin Portal

| Tab | Description |
|-----|-------------|
| All Courses | Full read-only course list with enrollment status. |
| Manage Courses | Add, edit, or delete courses. Editable fields: name, max students, instructor, section, location. |
| Reports | Sort courses by enrollment; filter to full courses only; export full-course list to `FullCourseNameList.txt`. |
| Students | View all student accounts including **ID and password**. Select a student to view their enrolled courses. Add or **remove** student accounts. Removing a student auto-unenrols them from all courses. |

### 5.4 UI / UX — Frutiger Aero Design

- **Slideshow background** — 3 user-supplied photos cycle every 30 seconds with a 1-second crossfade transition.
- **Glass panels** — All form cards use semi-transparent rounded panels with a top gloss highlight.
- **Glossy buttons** — Gradient-filled rounded buttons in contextual colours (blue, green, gold, red, grey).
- **Aero tables** — Alternating translucent row colours, white column headers on a dark blue gradient, rounded scroll pane borders.
- **Background music** — Loops a user-supplied WAV file. Controllable via a persistent mute button.
- **Mute button** — Glossy red circle (♪ / ✕) pinned to the top-left corner of the window on every screen.

---

## 6. Non-Functional Requirements

| ID | Requirement |
|----|-------------|
| NF1 | The GUI must launch within 3 seconds on a modern machine. |
| NF2 | The packaged app must run without a separate Java installation. |
| NF3 | Data must be saved automatically on logout and on exit-with-save. |
| NF4 | The original console application must remain fully operational; no shared source file may be broken. |
| NF5 | The app must be resizable; all UI elements must scale correctly. |
| NF6 | Slideshow and music must degrade gracefully (fallback gradient / silence) if resource files are missing. |

---

## 7. Technical Stack

| Layer | Technology |
|-------|------------|
| Language | Java 21 |
| UI Framework | Java Swing (`javax.swing`) |
| Custom Painting | `java.awt.Graphics2D`, `GradientPaint`, `AlphaComposite` |
| Animation | `javax.swing.Timer` (30 s display + 40 ms fade) |
| Audio | `javax.sound.sampled` (`Clip`, `AudioSystem`) |
| Image Loading | `javax.imageio.ImageIO` |
| Persistence | Java Object Serialization (`.ser`) |
| Build / Package | JDK 21 (`javac`, `jar`), `jpackage` |
| macOS Installer | jpackage `--type dmg` |
| Windows Installer | jpackage `--type exe` + WiX Toolset 3.x |

---

## 8. Data & Persistence

| File | Location | Purpose |
|------|----------|---------|
| `MyUniversityCourses.csv` | JAR root (classpath) | Initial course data, loaded on first run only |
| `courses.ser` | `~/.ynamuniv/courses.ser` | Serialized course list, written on save |
| `students.ser` | `~/.ynamuniv/students.ser` | Serialized student list, written on save |
| `FullCourseNameList.txt` | Working directory | Admin-generated report of full courses |
| `bg1.jpg`, `bg2.jpg`, `bg3.jpg` | `resources/` (classpath) | Slideshow background images |
| `music.wav` | `resources/` | Background music (WAV format) |

> **Note:** The console version saves `.ser` files to the project working directory. The packaged GUI version saves to `~/.ynamuniv/` to ensure write access inside installed app bundles.

---

## 9. Distribution

| Platform | Output | Script | Prerequisites |
|----------|--------|--------|---------------|
| macOS | `dist/YNamUnivCRS.dmg` | `package.sh` | JDK 21+ with jpackage (e.g. Temurin via `brew install --cask temurin`) |
| Windows | `dist/YNamUnivCRS-1.0.exe` | `package-win.bat` | JDK 17+ on PATH, WiX Toolset 3.x |

**Build steps (macOS):**
```bash
brew install --cask temurin   # one-time
./package.sh
```

**Build steps (Windows):**
```bat
package-win.bat
```

---

## 10. Out of Scope

- Network / server-side functionality (no database, no REST API)
- Multi-admin support or admin account management
- Email notifications or calendar integration
- Mobile or web interface
- Role-based permission levels beyond Student / Admin
- Password hashing or encryption (out of scope for this academic project)

---
---

# 제품 요구사항 문서 — Y. Nam 대학교 수강 신청 시스템

**버전:** 1.0  
**최종 수정일:** 2026-03-31

---

## 목차

1. [개요](#1-개요)
2. [배경](#2-배경)
3. [목표](#3-목표)
4. [사용자](#4-사용자)
5. [기능](#5-기능)
6. [비기능 요구사항](#6-비기능-요구사항)
7. [기술 스택](#7-기술-스택)
8. [데이터 및 저장](#8-데이터-및-저장)
9. [배포](#9-배포)
10. [범위 외](#10-범위-외)

---

## 1. 개요

Y. Nam 대학교 수강 신청 시스템(CRS)은 학생이 강의를 조회·신청하고, 관리자가 강의 목록과 학생 계정을 관리할 수 있는 데스크톱 GUI 애플리케이션입니다. Java Swing으로 제작되었으며, macOS용 `.dmg` 및 Windows용 `.exe` 형태의 독립 실행형 네이티브 설치 파일로 배포됩니다.

---

## 2. 배경

CRS는 원래 콘솔 기반의 Java 애플리케이션이었습니다. 이번 프로젝트에서는 다음의 이유로 그래픽 인터페이스로 전환하였습니다:

- 콘솔 UI는 비기술적 사용자에게 진입 장벽이 높습니다.
- 시각적 인터페이스는 실제 학사 환경에서의 사용성을 높입니다.
- Java 사전 설치 없이도 배포 가능한 형태가 필요했습니다.

---

## 3. 목표

| # | 목표 |
|---|------|
| G1 | 콘솔 인터페이스를 세련되고 접근성 높은 GUI로 교체 |
| G2 | 기존 비즈니스 로직을 수정 없이 그대로 유지 |
| G3 | Frutiger Aero 디자인 언어를 일관되게 적용 |
| G4 | macOS 및 Windows용 네이티브 설치 파일로 패키징 |
| G5 | 원본 콘솔 프로그램의 기능을 완전하고 독립적으로 유지 |

---

## 4. 사용자

| 역할 | 설명 | 접근 범위 |
|------|------|-----------|
| **학생** | 수강 신청을 하는 재학생 | 학생 포털 (로그인 필요) |
| **관리자** | 강의 및 학생을 관리하는 교직원 | 관리자 포털 (고정 자격증명) |
| **게스트** | 미등록 방문자 | 학생 계정 신규 생성 가능 |

---

## 5. 기능

### 5.1 인증

- **학생 로그인** — ID + 비밀번호. 4회 실패 시 잠금.
- **관리자 로그인** — 고정 자격증명 (`Admin` / `Admin001`).
- **계정 생성** — 누구나 학생 계정 신규 등록 가능 (ID, 비밀번호, 이름). 중복 ID 거부.
- **로그아웃** — 모든 인증 화면에서 가능하며 자동 저장 실행.

### 5.2 학생 포털

| 탭 | 설명 |
|----|------|
| 전체 강의 | 전체 강의 목록 조회 (상태: 신청 가능 / 마감). 이 화면에서 신청 가능. |
| 신청 가능 강의 | 잔여 자리가 있는 강의만 필터링. 이 화면에서 신청 가능. |
| 내 강의 | 현재 신청된 강의 조회. 수강 취소 가능. |

### 5.3 관리자 포털

| 탭 | 설명 |
|----|------|
| 전체 강의 | 신청 현황 포함 전체 강의 읽기 전용 목록. |
| 강의 관리 | 강의 추가·편집·삭제. 편집 가능 항목: 이름, 최대 수강 인원, 교수, 분반, 강의실. |
| 보고서 | 수강 인원순 정렬, 마감 강의 필터링, 전체 마감 강의 목록을 `FullCourseNameList.txt`로 내보내기. |
| 학생 | 전체 학생 계정 조회 (**ID 및 비밀번호 포함**). 학생 선택 시 해당 학생의 수강 강의 표시. 학생 계정 추가 또는 **삭제** (삭제 시 모든 강의에서 자동 취소). |

### 5.4 UI/UX — Frutiger Aero 디자인

- **슬라이드쇼 배경** — 사용자가 제공한 3장의 사진이 30초마다 1초 크로스페이드로 전환됩니다.
- **글래스 패널** — 모든 폼 카드는 반투명 라운드 패널에 상단 광택 효과를 적용합니다.
- **광택 버튼** — 맥락에 맞는 색상(파랑, 초록, 금색, 빨강, 회색)의 그라디언트 라운드 버튼.
- **Aero 테이블** — 반투명 교차 행 색상, 진한 파랑 그라디언트 헤더, 라운드 스크롤 테두리.
- **배경 음악** — 사용자가 제공한 WAV 파일을 루프 재생. 음소거 버튼으로 제어.
- **음소거 버튼** — 광택 빨간 원(♪ / ✕)이 모든 화면의 좌측 상단에 항상 고정 표시.

---

## 6. 비기능 요구사항

| ID | 요구사항 |
|----|----------|
| NF1 | 최신 사양 기기에서 3초 이내 GUI 실행. |
| NF2 | 패키징된 앱은 별도 Java 설치 없이 실행 가능해야 함. |
| NF3 | 로그아웃 및 저장 후 종료 시 데이터 자동 저장. |
| NF4 | 원본 콘솔 애플리케이션이 완전히 작동해야 하며, 공유 소스 파일이 손상되어서는 안 됨. |
| NF5 | 앱은 리사이즈 가능해야 하며, 모든 UI 요소가 올바르게 반응해야 함. |
| NF6 | 리소스 파일 누락 시 슬라이드쇼(그라디언트 대체) 및 음악(무음)이 정상 작동해야 함. |

---

## 7. 기술 스택

| 계층 | 기술 |
|------|------|
| 언어 | Java 21 |
| UI 프레임워크 | Java Swing (`javax.swing`) |
| 커스텀 렌더링 | `java.awt.Graphics2D`, `GradientPaint`, `AlphaComposite` |
| 애니메이션 | `javax.swing.Timer` (30초 표시 + 40ms 페이드) |
| 오디오 | `javax.sound.sampled` (`Clip`, `AudioSystem`) |
| 이미지 로딩 | `javax.imageio.ImageIO` |
| 데이터 저장 | Java 객체 직렬화 (`.ser`) |
| 빌드/패키지 | JDK 21 (`javac`, `jar`), `jpackage` |
| macOS 설치파일 | jpackage `--type dmg` |
| Windows 설치파일 | jpackage `--type exe` + WiX Toolset 3.x |

---

## 8. 데이터 및 저장

| 파일 | 위치 | 용도 |
|------|------|------|
| `MyUniversityCourses.csv` | JAR 루트 (클래스패스) | 최초 실행 시에만 로드되는 초기 강의 데이터 |
| `courses.ser` | `~/.ynamuniv/courses.ser` | 직렬화된 강의 목록, 저장 시 기록 |
| `students.ser` | `~/.ynamuniv/students.ser` | 직렬화된 학생 목록, 저장 시 기록 |
| `FullCourseNameList.txt` | 작업 디렉토리 | 관리자가 생성하는 마감 강의 보고서 |
| `bg1.jpg`, `bg2.jpg`, `bg3.jpg` | `resources/` (클래스패스) | 슬라이드쇼 배경 이미지 |
| `music.wav` | `resources/` | 배경 음악 (WAV 형식) |

> **참고:** 콘솔 버전은 `.ser` 파일을 프로젝트 작업 디렉토리에 저장합니다. 패키징된 GUI 버전은 설치된 앱 번들 내 쓰기 권한을 보장하기 위해 `~/.ynamuniv/`에 저장합니다.

---

## 9. 배포

| 플랫폼 | 결과물 | 스크립트 | 사전 요구사항 |
|--------|--------|----------|--------------|
| macOS | `dist/YNamUnivCRS.dmg` | `package.sh` | jpackage 포함 JDK 21+ (예: `brew install --cask temurin`) |
| Windows | `dist/YNamUnivCRS-1.0.exe` | `package-win.bat` | PATH에 JDK 17+, WiX Toolset 3.x |

**빌드 절차 (macOS):**
```bash
brew install --cask temurin   # 최초 1회
./package.sh
```

**빌드 절차 (Windows):**
```bat
package-win.bat
```

---

## 10. 범위 외

- 네트워크 / 서버 기능 (데이터베이스, REST API 없음)
- 다중 관리자 지원 또는 관리자 계정 관리
- 이메일 알림 또는 캘린더 연동
- 모바일 또는 웹 인터페이스
- 학생/관리자 이외의 세분화된 권한 체계
- 비밀번호 해싱 또는 암호화 (본 학습 프로젝트의 범위 외)
