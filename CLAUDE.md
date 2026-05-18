# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

# ASCII Breakout

A terminal-based Breakout game written in Java with TDD.

## Build and Test Commands

```bash
mvn test                                                   # run all tests
mvn test -Dtest=BallTest                                   # run a single test class
mvn test -Dtest=BallTest#ballMovesOneTickByItsVelocity     # run a single test method
mvn compile                                                # compile production code only
mvn exec:java                                              # run the game
```

## Git Rule — Non-Negotiable

**Never commit without explicit user confirmation first.**

Always show what would be committed and ask before running `git commit`.

## TDD Rule — Non-Negotiable

**No production code may be written without a failing test first.**

Workflow:
1. Write a failing test (Red)
2. Write the minimum code to make it pass (Green)
3. Refactor under green

Never commit production code without a corresponding test.
Never commit a test that is already green before its feature is implemented.

Unimplemented methods throw `UnsupportedOperationException` as a placeholder — this is intentional so that tests are genuinely red before implementation begins.

## Architecture

```
domain/     — pure Java objects, no I/O, no framework dependencies
engine/     — GameEngine orchestrates domain objects per tick; CollisionDetector is stateless
rendering/  — Renderer interface + AsciiRenderer renders a GameBoard to a String
input/      — InputSource interface + TerminalInputSource reads keyboard input
Main.java   — wires all parts together and runs the game loop at 50 ms/tick
```

### Key design decisions

- `Position` and `Velocity` are immutable value objects. `Position.translate(Velocity)` returns a new `Position` without mutating the original, enabling the collision detector to ask "where will the ball be?" without side effects.
- `CollisionDetector` is stateless and accepts all inputs as parameters — no setup required, straightforward to unit test.
- `AsciiRenderer.renderToString()` returns a `String` (in addition to `render()` which writes to `PrintStream`), so rendering can be asserted in tests without capturing `System.out`.
- `TerminalInputSource` is the only class without unit tests — it is an I/O boundary. All other classes are pure Java.

## Domain Coordinate System

- Origin (0,0) is top-left; x increases right, y increases downward
- Board dimensions are constants on `GameBoard` (`DEFAULT_WIDTH = 42`, `DEFAULT_HEIGHT = 24`)
- Bricks occupy rows 2–6 from the top; paddle is near the bottom row

## Rendering Conventions

- Border: `+` corners, `-` top/bottom, `|` sides
- Ball: `O`
- Paddle: `=` repeated for its width
- Brick: first char of its `BrickColor` name (`Y`, `G`, `B`, `R`, `G` for GOLD)
- HUD line above the top border: `Score: 240  Lives: 3  Level: 1`

## Implementation Order

Implement classes in dependency order so each TDD cycle can use only already-green code:

1. `Position`, `Velocity` — pure math, no dependencies
2. `BrickColor` enum
3. `Ball`, `Paddle`, `Brick`
4. `GameBoard`, `GameState`
5. `CollisionDetector` + `CollisionResult`
6. `GameEngine`
7. `AsciiRenderer`
8. `TerminalInputSource`, `Main`
