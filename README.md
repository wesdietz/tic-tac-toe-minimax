# Minimax Algorithm: Unbeatable Tic-Tac-Toe AI

**Wesley Dietz | Winter 2026**

An unbeatable console-based Tic-Tac-Toe game made to demonstrate the strength of the Minimax algorithm as an optimal play strategy.

## Key Features
* Randomized first-turn assignment
* Zero-sum, recursive game tree evaluation 
* Guaranteed optimal opponent (AI) play, powered by the turn-based Minimax algorithm

## How it Works
The program is centered around a depth-first, recursive backtracking Minimax algorithm, with the terminal state (base case) of each tree scored at -1, 0, or 1, depending on which player wins (AI = +1, player = -1, 0 = draw). We have AI maximizing its score, assuming that the player will play optimally on each turn.

## Getting Started / How to Run
This program requires Java 7+ to run.

Run from Command Prompt:

1. Copy the repository URL and run `git clone <url>` (or download TicTacToe.java from the tic-tac-toe-minimax repository directly). 
2. Run `cd tic-tac-toe-minimax` or `cd "Your/Directory/Folder"` if running locally. 
3. Compile (`javac TicTacToe.java`), and run `java TicTacToe`. 

Tip: On Windows, type cmd in your File Explorer address bar to open a terminal directly in that folder.

Run from your IDE (Recommended):

1. Open the file from the "File" dropdown at the top left, or wherever this option is in your IDE. 
2. Press compile, then run.

## Usage / Gameplay Example

```
You are Os. You go second.
   |   |
---+---+---
   |   |
---+---+---
   |   |
 
AIs play:

 X |   |
---+---+---
   |   |
---+---+---
   |   |

Choose your play index: 1 2

Your play:

 X | O |
---+---+---
   |   |
---+---+---
   |   |
```

## Future Improvements
* **Input Validation:** Add input checks to handle bad player inputs.
* **Alpha-Beta Pruning:** Return early when an optimal score (-1 or 1) is found for either a min or max turn.
* **Board-State Caching:** Reduce redundant iterations by returning early when a board state outcome is recognized.
* **Depth-Aware Scoring:** Factor recursion depth into scoring so the AI prioritizes winning in the fewest moves and prolonging unavoidable losses.
