# Petri Lab: Grow Your First Colony

## 1. Overview
This project is a Java object-oriented simulation of microbes growing inside a Petri dish over discrete time ticks. `Microbe` encapsulates cell state and life-cycle rules such as feeding, basal metabolism, starvation, and cell division into a daughter microbe. `PetriDish` stores microbes in a fixed-size array and advances the simulation step by step while tracking population statistics. Invalid inputs are safely rejected or replaced with default values so the program never crashes.

## 2. How to Compile and Run
Compile the source files and run the simulation or unit tests from the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
## 4. Why is there no setter for species, energy, and generation?
These fields protect core invariants of the simulation. species is a fixed identity of a microbe (private final String species) and should not change arbitrarily during its life. generation must only increase by one when a microbe actually divides (divide()), preventing artificial generation values. energy is controlled through eat(), live(), and divide() so it always stays within 0..100 and matches alive status—a direct setEnergy() could bypass bounds or let a dead microbe get energy without proper rules.

Why does tick() save before, even though a daughter (energy <= 50) could not divide in its first tick anyway?
During step 3 of tick(), calling divide() adds daughter microbes via add(), which increments count and places new microbes at the end of slots. Saving before = count before live() and divide() freezes the boundary of microbes that already existed at the start of the tick so newly added daughters belong to future ticks rather than the current loop pass. Even though a newly created daughter currently has at most half of its parent's energy (<= 50) and cannot divide right away, keeping the before bound makes the tick logic explicit, consistent, and safe if division rules ever change
One bug I met and how I fixed it:
In eat() I wrote energy = 100 - energy by mistake. It was wrong because I swapped the free space and the maximum: the condition was food > 100. I fixed it by checking food > 100 - energy and setting energy = 100.

5. AI Use
Tool: Claude. Used for Git and Java setup, explanations and finding bugs.