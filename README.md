# Petri Net Rail Interlocking

A railway interlocking in plain Java, modelled as a Petri net. It controls an 11-section rail corridor so that no two trains can occupy the same section of track, and freight trains give way to passenger trains where their lines cross.

The net is the control logic: each train movement is a transition, and a train moves only if its transition can fire.

![Petri net of the rail corridor](petri-net.svg)

## The corridor

The corridor has two separate lines that cross at one junction. Trains cannot switch between them.

| Line | Direction | Routes (by section) |
| --- | --- | --- |
| Passenger | South | 1 → 5 → 8, 1 → 5 → 9 |
| Passenger | North | 9 → 6 → 2, 10 → 6 → 2 |
| Freight | South | 3 → 4, 3 → 7 → 11 |
| Freight | North | 4 → 3, 11 → 7 → 3 |

## How it works

The net has 29 places and 24 transitions.

- **One train per section.** Each section has a "free" place holding one token. Entering a section takes the token and leaving returns it, so a second train cannot enter.
- **Direction.** Two-way sections have separate places for southbound and northbound trains, such as `P3_S` and `P3_N`.
- **Passenger priority.** The crossing is a shared place, `F1_F6`, with two tokens. A passenger train in section 1 or 6 holds one. Freight needs both to move between sections 3 and 4, so it waits until those sections are clear.
- **Competing trains.** `moveTrains` handles exits first. If several trains in the same call want the same section, none of them moves into it.

## Getting started

You need JDK 11 or later. JUnit 4 and Hamcrest are included in the repository.

Compile:

```bash
javac -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" *.java
```

Run the 34 tests:

```bash
java -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" org.junit.runner.JUnitCore \
  InterlockingImpl_Test Node_Test Place_Test Transition_Test
```

On Windows, use `;` instead of `:` in the classpath, and put the second command on one line.

## Example

A freight train waits for a passenger train to clear the crossing:

```java
public class Demo {
    public static void main(String[] args) {
        Interlocking corridor = new InterlockingImpl();

        corridor.addTrain("Passenger", 1, 8);
        corridor.addTrain("Freight", 3, 4);

        String[] both = { "Freight", "Passenger" };

        System.out.println(corridor.moveTrains(both));      // 1: freight waits at the crossing
        System.out.println(corridor.getTrain("Passenger")); // 5
        System.out.println(corridor.getTrain("Freight"));   // 3

        System.out.println(corridor.moveTrains(both));      // 2: crossing is clear
        System.out.println(corridor.getTrain("Freight"));   // 4
    }
}
```

## API

| Method | Purpose |
| --- | --- |
| `addTrain(name, entry, destination)` | Adds a train at an entry section |
| `moveTrains(names)` | Moves each listed train one section if it is safe, and returns how many moved |
| `getSection(section)` | Returns the train in a section, or `null` if it is empty |
| `getTrain(name)` | Returns a train's section, or `-1` if it has left the corridor |

## Known limitations

- **Head-on freight trains can deadlock.** Trains travelling 3 → 11 and 11 → 3 at the same time block each other, as do trains travelling 3 → 4 and 4 → 3. They never collide, but neither can finish.
- **Competing trains can stall.** If trains in sections 9 and 10 are always moved in the same call, both keep waiting for section 6. Moving them in separate calls clears it.

## Project files

| File | Contents |
| --- | --- |
| `Interlocking.java` | Interface supplied with the assignment |
| `InterlockingImpl.java` | The interlocking, train records and Petri net classes |
| `*_Test.java` | JUnit 4 tests |
| `petri-net.svg`, `Petri net.pdf` | Petri net diagram |
| `petri-net-yapne save file.json` | Editable diagram for YAPNE (Yet Another Petri Net Editor) |

## Background

Built by Peter Trinh in 2026 as a university project for Event Driven Computing. The interface and corridor specification were supplied; the Petri net design, implementation and tests are my own. I used AI for concept explanations, code review and debugging guidance, as recorded in `AI Usage.rtf`.
