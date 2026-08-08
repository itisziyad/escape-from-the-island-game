# Escape From The Island

Java text-based adventure game built around an object-oriented MVC-style architecture.

The player explores a grid map, collects items, manages an inventory, equips weapons, fights enemies, and tries to defeat the boss to find the treasure.

## Features

- Grid-based exploration.
- Console interface with keyboard commands.
- Player inventory with item inspection, item dropping, weapon equipment, and money tracking.
- Monsters, interactive turn-based combat, critical hits, money rewards, and a final boss.
- Built-in `HELP` and `STATUS` commands for a clearer console experience.
- Model/view/controller separation designed to keep the game logic independent from the console UI.

## Project Context

This project was developed by a team of four students:

- DERGHAZI Ziyad
- FAKHREI Nizar
- KATNI Mohammed Mamoune
- SEGHYAR Moatassem

## Contents

- `src/`: Java source code.
- `Makefile`: command-line build and run targets.

## Build

```sh
make
```

## Run

```sh
make run
```

## Gameplay Example

```text
[P][#][ ][ ][ ][ ][ ][ ]
[I][#][ ][ ][ ][ ][ ][ ]
[ ][ ][M][ ][ ][ ][ ][ ]
[I][ ][ ][M][ ][ ][ ][ ]
[ ][ ][ ][ ][ ][ ][ ][ ]
[ ][ ][ ][ ][ ][ ][ ][ ]
[ ][ ][ ][ ][ ][ ][ ][ ]
[B][ ][ ][ ][ ][ ][ ][ ]

Inventory (0/10) | Coins: 0 : Empty
Player: Annie | HP: 30 | Attack: 2 | Critical: 10.0%
Weapon: none

Legend: P=player, #=wall, I=item, M=monster, B=final boss/treasure

> HELP
Move with W/Z, S, A/Q, or D.
Use PICK or LEAVE when standing next to an item event.
Use ATTACK, POWER, DEFEND, or RUN when a monster blocks the path.
Use INSPECT [item], EQUIP [item], or DROP [item] to manage inventory.
Use STATUS to show player stats.
Use QUIT or EXIT to close the game.

> D
> S
You found: knife
Type PICK or LEAVE.

> PICK
Picked up: knife

> INSPECT knife
INSPECTION: KNIFE
Description: A sharp knife
Market value: 5 coins
Power: 3
Critical chance: 5.0%

> EQUIP knife
Equipped: knife. Combat stats increased.

> STATUS
HP: 30
Attack: 5
Critical chance: 15.0%
Weapon: knife
Coins: 0
Inventory slots: 0/10
Position: (0, 1)

> S
> D
> D
A wolf blocks the path.
Enemy HP: 9 | Enemy attack: 2
Choose ATTACK, POWER, DEFEND, or RUN.

> POWER
You deal 10 damage to wolf.
Monster defeated. You earned 5 coins.

> DROP gun
No item named 'GUN' in inventory.

> QUIT
Game closed.
```

## Grid Legend

- `P`: player.
- `#`: wall or blocked tile.
- `I`: item.
- `M`: regular monster. Defeating it gives a money reward and clears the tile.
- `B`: final boss. Defeating it ends the game and reveals the treasure.

## Combat System

When the player moves onto a tile occupied by a monster, the game enters an interaction state.

- Combat is turn-based: each combat command resolves one player action and one enemy response.
- `ATTACK` is the reliable standard hit.
- `POWER` can deal double damage, but it can miss and leaves the player more exposed.
- `DEFEND` skips the player attack and reduces incoming damage.
- `RUN` cancels the interaction and leaves the player in place.
- A critical hit deals double damage. The critical hit chance is stored in the player stats.
- Equipping a weapon updates the player's attack value and critical hit chance.
- The console prints player damage, enemy counterattacks, enemy HP, and player HP after each combat turn.
- If the player's HP reaches zero, the game ends.
- If a regular monster is defeated, the player receives its money reward and the monster is removed from the map.
- If the final boss is defeated, the treasure is found and the game ends.

## Commands

- `Z`: move up.
- `S`: move down.
- `Q`: move left.
- `D`: move right.
- `W`: move up.
- `A`: move left.
- `PICK`: pick up an item.
- `LEAVE`: leave an item.
- `ATTACK`: reliable enemy attack.
- `POWER`: risky heavy attack.
- `DEFEND`: reduce incoming damage for one turn.
- `RUN`: run away.
- `INSPECT [item]`: inspect an inventory item.
- `DROP [item]`: drop an inventory item.
- `EQUIP [item]`: equip a weapon.
- `STATUS`: show health, attack, critical chance, weapon, coins, inventory capacity, and position.
- `HELP`: show available commands.
- `QUIT` or `EXIT`: quit the game.
