<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Poppins&size=32&duration=3000&pause=1000&color=6C5CE7&center=true&vCenter=true&width=600&lines=%F0%9F%94%94+ClassesBell;Never+Miss+a+Class+Again;Smart+Reminders+%E2%80%A2+Silent+Mode+%E2%80%A2+Kotlin" alt="Typing SVG" />

<br/>

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,11,20&height=200&section=header&text=ClassesBell&fontSize=60&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Your%20Smart%20Class%20Schedule%20Companion&descAlignY=58&descSize=18" width="100%" alt="header banner"/>

<br/>

<p>
  <img src="https://img.shields.io/badge/Kotlin-100%25-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Min%20SDK-26-orange?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" />
</p>

<p>
  <img src="https://img.shields.io/github/stars/your-username/ClassesBell?style=for-the-badge&color=yellow&logo=github" />
  <img src="https://img.shields.io/github/forks/your-username/ClassesBell?style=for-the-badge&color=blue&logo=github" />
  <img src="https://img.shields.io/github/issues/your-username/ClassesBell?style=for-the-badge&color=red&logo=github" />
  <img src="https://img.shields.io/github/last-commit/your-username/ClassesBell?style=for-the-badge&color=success&logo=git" />
</p>

<br/>

<img src="https://user-images.githubusercontent.com/74038190/212284100-561aa473-3905-4a80-b561-0d28506553ee.gif" width="100%">

</div>

<br/>

## 📖 About The Project

> **ClassesBell** is a lightweight, native **Android app built in Kotlin** that keeps students on track. It centralizes every upcoming class into one clean dashboard, fires **smart reminders** before each session, and automatically flips your phone into **Silent / DND mode** the moment class starts — so you never walk in late, and never get caught by a loud notification mid-lecture.

<div align="center">
<img src="https://user-images.githubusercontent.com/74038190/212257454-16e3712e-945a-4ca2-b238-408ad0bf87e6.gif" width="100">
</div>

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

### 📊 Smart Dashboard
- View **all upcoming classes** at a glance
- Auto-sorted by **closest start time**
- Minimal, distraction-free UI

</td>
<td width="50%" valign="top">

### ⏰ Intelligent Reminders
- Notified **before** class begins
- Never miss or join late again
- Configurable reminder timing

</td>
</tr>
<tr>
<td width="50%" valign="top">

### 🔕 Auto Sound Control
- Switches to **Mute / Silent / DND**
- Triggers automatically at class time
- Restores sound after class ends

</td>
<td width="50%" valign="top">

### 📱 Native & Lightweight
- 100% **Kotlin**, built with Jetpack Compose
- Fast, smooth, battery-friendly
- Room database for local persistence

</td>
</tr>
</table>

---

## 🎬 Preview

<div align="center">

| Dashboard | Add Class | Reminders |
|:---:|:---:|:---:|
| <img src="https://via.placeholder.com/220x420/6C5CE7/ffffff?text=Dashboard" width="220"/> | <img src="https://via.placeholder.com/220x420/00B894/ffffff?text=Add+Class" width="220"/> | <img src="https://via.placeholder.com/220x420/E17055/ffffff?text=Reminder" width="220"/> |

*Replace the placeholder images above with real screenshots from a `/screenshots` folder in your repo.*

</div>

---

## 🛠️ Tech Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=kotlin,androidstudio,gradle,sqlite,git,github" />

</div>

| Layer | Technology |
|---|---|
| **Language** | Kotlin |
| **UI Toolkit** | Jetpack Compose / Views + Material 3 |
| **Persistence** | Room (SQLite) |
| **Scheduling** | AlarmManager + Foreground Service |
| **System Control** | AudioManager & Notification Policy (DND) API |
| **Build System** | Gradle (Kotlin DSL) |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (Koala or newer)
- JDK 11+
- Android SDK 35 (compile) / 26 minimum

### Installation

```bash
# Clone the repository
git clone https://github.com/your-username/ClassesBell.git

# Navigate into the project
cd ClassesBell/ClassesBell

# Open in Android Studio and let Gradle sync
# or build directly from the terminal:
./gradlew assembleDebug
```

### Run

1. Open the project in **Android Studio**
2. Let Gradle finish syncing dependencies
3. Connect a device / start an emulator (API 26+)
4. Hit **Run ▶️**

---

## 🔑 Permissions Used

| Permission | Purpose |
|---|---|
| `POST_NOTIFICATIONS` | Send class reminder notifications |
| `SCHEDULE_EXACT_ALARM` | Trigger reminders at precise times |
| `ACCESS_NOTIFICATION_POLICY` | Toggle Do Not Disturb mode |
| `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Keep reminders reliable in the background |
| `FOREGROUND_SERVICE` | Run the reminder service reliably |

---

## 🎯 Use Cases

<div align="center">

`Online Classes` &nbsp;•&nbsp; `University Lectures` &nbsp;•&nbsp; `Coaching Sessions` &nbsp;•&nbsp; `Personal Study Routines`

</div>

---

## 🔮 Roadmap

- [ ] 📅 Google Calendar sync
- [ ] ⏱️ Custom reminder timings
- [ ] ✅ Attendance tracking
- [ ] ☁️ Cloud backup & sync
- [ ] 🌙 Dark mode
- [ ] 🌐 Multi-language support

---

## 🤝 Contributing

Contributions make the open-source community amazing. Any contributions you make are **greatly appreciated**.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

<div align="center">
<img src="https://contrib.rocks/image?repo=your-username/ClassesBell" />
</div>

---

## 📄 License

Distributed under the **MIT License**. See `LICENSE` for more information.

---

## 💬 Contact & Support

<div align="center">

<a href="https://github.com/your-username"><img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white"/></a>
<a href="mailto:your-email@example.com"><img src="https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white"/></a>

<br/><br/>

**⭐ If ClassesBell helped you stay on time, consider giving it a star!**

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,11,20&height=120&section=footer" width="100%"/>

</div>
