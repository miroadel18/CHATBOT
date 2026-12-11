# Chatbot: three personalities, one AI

*A desktop chat app in Java and JavaFX, where you talk to an AI that can be friendly, sarcastic or professional, powered by Google Gemini and remembering you with MySQL.*

![The three personalities: Friendly, Sarcastic and Professional](docs/personalities.jpg)

You sign in with your name, give the bot a name of your own, and choose who it should be.
Each personality has its own voice, its own colours and its own background. Switch between
them at any moment just by asking. The app remembers you: next time it says *"Welcome back"*
and tells you when you last visited. Every conversation is saved to a database.

A Java object-oriented programming course project.

---

## Features

- **Sign-in screen** ("Ready? Let's Chat."): enter your name to begin.
- **Name your bot**: the bot asks what you'd like to call it (2 to 10 characters).
- **Three personalities**, each a different set of instructions to the AI:

  | Personality | How it talks | Look |
  |---|---|---|
  | **Friendly** | warm, enthusiastic, encouraging | party bear |
  | **Sarcastic** | dry wit and clever comebacks, but still kind | eye-roll emoji |
  | **Professional** | formal, polite, proper grammar | "Support with purpose" |

- **Switch any time**: type `switch sarcastic` (or `change to professional`...).
- **Real AI answers** from Google **Gemini 2.5 Flash**, kept short (under three sentences).
- **Remembers you**: new users are created, returning users are welcomed back with their last visit's date.
- **Every message is saved** in MySQL, with the bot's name and personality.

---

## Quick start

### What you need

| | Version used | Where to get it |
|---|---|---|
| **JDK** | 25 (21 or newer should work) | [adoptium.net](https://adoptium.net) or Oracle |
| **JavaFX SDK** | 25.0.1 | [gluonhq.com/products/javafx](https://gluonhq.com/products/javafx/) |
| **MySQL Server** | 8 or newer | [dev.mysql.com/downloads](https://dev.mysql.com/downloads/mysql/) |
| **MySQL Connector/J** | 9.5.0 | [dev.mysql.com/downloads/connector/j](https://dev.mysql.com/downloads/connector/j/) |
| **Eclipse IDE** | for Java developers | [eclipse.org](https://www.eclipse.org/downloads/) |
| **A Gemini API key** | free | [aistudio.google.com/apikey](https://aistudio.google.com/apikey) |

### 1. Create the database

Run this once in MySQL (Workbench, or `mysql -u root -p`):

```sql
CREATE DATABASE chatbot_db;
USE chatbot_db;

CREATE TABLE users (
    user_id     INT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50) NOT NULL UNIQUE,
    first_visit TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_visit  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE messages (
    message_id      INT AUTO_INCREMENT PRIMARY KEY,
    user_id         INT NOT NULL,
    bot_name        VARCHAR(50),
    bot_personality VARCHAR(20),
    sender          VARCHAR(50),
    message_text    TEXT,
    sent_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

### 2. Open the project in Eclipse

1. **File → Import → General → Existing Projects into Workspace**, and choose this folder.
2. Right-click the project → **Build Path → Configure Build Path → Libraries**. Point the
   JavaFX jars (`javafx-sdk-25.0.1/lib/*.jar`) and `mysql-connector-j-9.5.0.jar` to where
   you saved them on your computer (the paths in `.classpath` are from the author's Mac).

### 3. Give it your secrets, outside the code

The API key and database password are **never written in the code**. The app reads them
from environment variables:

| Variable | What | Needed? |
|---|---|---|
| `GEMINI_API_KEY` | your Gemini API key | **yes** |
| `CHATBOT_DB_PASSWORD` | your MySQL password | if your MySQL user has one |
| `CHATBOT_DB_USER` | MySQL user name | optional (default `root`) |
| `CHATBOT_DB_URL` | JDBC address | optional (default `jdbc:mysql://localhost:3306/chatbot_db`) |

In Eclipse: **Run → Run Configurations… → loginPage → Environment → Add…**, one per variable.

### 4. Run

Run **`chat.loginPage`** (it has the `main` method). Enter your name, name your bot, and pick a personality.

---

## Object-oriented design (course topics)

| Concept | Where | What it does |
|---|---|---|
| **Interface** | `Responder` | the contract every bot follows: `String generateResponse(String input)` |
| **Abstract class** | `Chatbot` | the base of every bot: a name, `toString()`, and an abstract `generateResponse` |
| **Inheritance** | `geminiBot extends Chatbot` | one AI bot class, built on the base bot |
| **Polymorphism** | `chatWindow` | the window holds a `Chatbot` reference and swaps between the three bots at run time |
| **Encapsulation** | everywhere | private fields with getters (`getBotName()`); the database hides its connection |
| **Static nested class** | `database.UserInfo` | groups a user's id, last visit and "returning?" flag |
| **Exception handling** | `geminiBot`, `database` | network and SQL errors are caught and shown kindly instead of crashing |
| **JDBC + prepared statements** | `database` | `PreparedStatement` with `?` placeholders, safe from SQL injection |
| **HTTP client** | `geminiBot` | `java.net.http.HttpClient` calls the Gemini REST API |
| **JSON by hand** | `geminiBot` | builds the request and reads the reply with plain string handling, no libraries |
| **GUI** | `loginPage`, `chatWindow` | JavaFX: scenes, layouts, styled message bubbles, background images |
| **Modules** | `module-info.java` | the project is a Java module that `requires javafx.controls, java.sql, java.net.http` |

The first version of the project was a text-only console chat with three hand-written,
rule-based bots. It's kept, commented out, in `ChatEn.java`, `FrBot.java`, `SarcBot.java`
and `ProfBot.java`, to show how the project grew into the AI version.

---

## Project layout

```
src/
  module-info.java     the Java module and what it needs
  chat/
    loginPage.java     the sign-in screen (main class)
    chatWindow.java    the chat screen: messages, naming the bot, switching personality
    Responder.java     interface: generateResponse()
    Chatbot.java       abstract base class of every bot
    geminiBot.java     the AI bot: talks to Google Gemini with a personality
    database.java      MySQL: users, visits and saved messages
    ChatEn.java, FrBot.java, SarcBot.java, ProfBot.java   the first, console version (commented out)
resources/
  backgrounds/         friendly.png, sarcastic.png, professional.png
```
