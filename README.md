# PM3 Project - Chess Ultimate
A revolutionary version of the classic chess game brought to you by CHECKMATES, the development team at the
Zurich University of Applied Science

## CHECKMATES -  Developers of Chess Ultimates 
Agboola, Jeremiah - Project Manager
Spielmann, Yvo - Vice Project Manger
Achargui, Safuan
Järmann, Nicolas
Nitschmann, Manuel
Schönenberger, Kai

## Idea
A chess application is developed, which allows the user to play the classic 1 vs 1 against friends or an AI. The integrated chess puzzles entertain the user and additionally teach a few useful tactics. 
Chess Ultimate also allows the user to customize the game rules in “Dynamic Mode”, such as the pieces’ movement options and starting positions, which brings along a unique fun factor.

## Getting Started
* After cloning, install and link the dependencies: `gradle build`
* To start the game: `gradle run`
* To run the test cases: `gradle test`

## Main dependencies
* JDK, ver. 11+
* Gradle, ver. 6.7
* [Gson][1], ver. 2+ (A Java serialization/deserialization library to convert Java Objects into JSON and back)
* [Mockito][2], ver. 3+
* JUnit, ver. 5
* JavaFX, ver. 11+

## Branching Model
The developer creates an issue for each contribution (feature, bugfix, documentation etc.) and assigns it to the responsible developer(s), and the corresponding project board.
On the local machine, a branch is created for an open task using a preferred tool, like GitBash, in the cloned project's root folder, based on the latest status of the develop branch. It is then being overseen by one contributor at a time to avoid in-branch conflicts.
The naming scheme every branch follows is "<type>-<feature>-<corresponding-issue-nr>", e.g. "feature-startingScreen-#32", "documentation-readme-#98".

The "Master" branch contains the latest stable version. Merges into "Master" are only allowed from the "Develop" branch after quality control and team approval.
The "Develop branch collects merges from the "Feature", "Bugfix", etc. branches after them being peer-reviewed for code quality.

All issues are initially added to the "In Progress" column on the corresponding project board. The project board have automation logic which moves the issue cards according to the code activity assigned to it.
Closing an issue, e.g. after a successful merge will move its card to the "Done" column.
Pull requests are also being added as issue cards to the Project board "Chess Ultimate - Development" for review before. The merge procedure will move the card to "Done" as well as delete the assigned remote branch.

[1]: https://github.com/google/gson
[2]: http://mockito.org