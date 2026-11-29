# GD Swim

A Hypixel Skyblock mod for Stuff (I) Wanted In Mods (SWIM).

## The Problem

In Hypixel Skyblock, modifications to the base game (mods) are common tools used to improve the game experience, and provide quality of life, but many of these mods are missing features that would be extremely convenient to have, such as timers for daily tasks. Creating a mod to fill these gaps would be extremely convenient, and would improve general quality of life.

## How It Works

This mod includes feature(s?) that improve your quality of life in Skyblock, help you progress, and make the game more enjoyable overall, with a focus on features not found in other mods.
The first features introduced read the tab list in-game to determine if daily quests (Matriarch and Experimentation Table) have finished their cooldown. When the feature is enabled and the cooldown has finished, the mod displays a reminder on-screen until they complete the task.
Features can be enabled and disabled through a settings menu accessed by typing /gd in chat.

The MVP (Release v1.0.0) Contained the Matriarch reminder, and the Experiments Reminder was added afterwards

<img width="530" height="772" alt="GD SWIM Diagram 2" src="https://github.com/user-attachments/assets/9bbc0cd3-451d-4ce7-80a5-f85fa22c4a09" />

## Tech Stack

- **Language:** Java
- **Libraries and APIs:** Fabric API, Minecraft client, Gson, JSpecify
- **External tools:** IntelliJ IDEA, Gradle, Fabric Loader
- **Data Storage:** Local Json config file (config/gd-swim.json) (saves feature enabled/disabled states)

## Setup

Installation:
1. Install Minecraft Java Edition, version 26.2 with Fabric Loader v0.20.1
2. Download Fabric API version 0.161.0+26.2
3. Download the GD SWIM .jar file from the releases page of this github repo.
4. Place both .jar files (GD SWIM and Fabric API) inside of your minecraft instance's mods folder. If one does not exist, create one.
5. Launch the Minecraft instance with the mod installed.

Running From Source:
Requires Git and JDK 25
1. Clone the repository (terminal command git clone https://BrendenE-NNC/GD-SWIM.git
2. Enter the project directory (cd GD-SWIM)
3. Launch the development client using ./gradlew runClient on macOS or Linux, and ./gradlew.bat runClient on windows. (Note that you will not be able to join the Hypixel Server doing this, as the development client uses a non-authenticated account, so the mod features will never find what they are looking for in the tablist, as this mod was designed for the Hypixel Server. You will still be able to disable/enable the features using the GUI Menu from the /gd command, however.)
If you want to build the mod instead, run ./gradlew build for macOS or Linux, and ./gradlew.bat build on windows. The jar file will be located in build/libs, use the gd-swim jar, not the sources jar.

Example Pictures of Program Running:

<img width="1020" height="764" alt="image" src="https://github.com/user-attachments/assets/648f520e-f7b8-45fb-a3b7-56e354cbad41" />
Screenshot of GUI menu open after player runs /gd, Matriarch Feature enabled.

<img width="1470" height="956" alt="image" src="https://github.com/user-attachments/assets/7e33d5ad-3a68-42bd-ac16-37b3fd736edb" />
Matriarch Data could not be read from tablist, so nothing is displayed.

<img width="1470" height="956" alt="image" src="https://github.com/user-attachments/assets/a7d3755b-09bd-4582-aae4-0aaa9dd06ae9" />
<img width="1470" height="956" alt="image" src="https://github.com/user-attachments/assets/e22e60c2-8524-49b3-b9e5-3ac5aed647b6" />
Matriarch Data found in tablist, so the reminder is displayed


## Usage

1. Join Hypixel Skyblock using the instance with GD SWIM installed
2. Use /gd to open settings menu
3. Enable or disable features as you please.

## Roadmap

Features you haven't built yet but plan to (pull these from your
"Schedule" quadrant in the Eisenhower Matrix).

- [x] Add Experimentation Table Reminder
- [ ] Improve Visual Design of Overlays
- [ ] Allow Configuration of size + position of HUD Elements
- [ ] Give settings menu support for scrolling + multiple feature sections
- [ ] Improve reminder detection when tablist cannot be read
- [ ] More Features (TBD)


## Demo
Video of Mod Demo: https://youtu.be/DQCybA7L62c
## Author

Brenden Evans, https://github.com/BrendenE-NNC
