# AI Usage Log

## Session Metadata

| Field | Details |
| :--- | :--- |
| **Date** | 2026-12-07 |
| **Time** | 15:45–16:02 (+07:00) |
| **AI Model** | Gemini (Google) |
| **Topic** | Design RPG Character — Level, Stats, and Damage Calculation |
| **Attached File** | `เอกสารไม่มีชื่อ (8).pdf` |

## Prompt Log

### Prompt 1 — 2026-12-07 15:45 (+07:00)

- **Attachment:** `เอกสารไม่มีชื่อ (8).pdf` (Java interface and class design for `RPGCharacter`, `Warrior`, `Swordman`, `Mage`, `Paladin`, `Spellblade`, `Accessory`, `Ring`, `Necklace`, `AttackRing`, `MagicNecklace`)
- **User Prompt:**
  > ช่วยคำนวณเลเวล แสตท แดเมจที่ทำได้ โดยแยกแต่ละอาชีพที่ทำ

### Prompt 2 — 2026-12-07 16:02 (+07:00)

- **User Prompt:**
  > record model and prompt create file log.md

## Output Summary (Prompt 1)

### Core Formulas

- **Level Range:** `1` to `99` (`levelUp()` increments level up to max `99`)
- **Linear Stat Scaling:** `Stat(L) = Base + (L - 1) × Growth`
- **Final Damage Mitigation:** `Final Damage = Raw Damage × (100 / (100 + Target Def))`
- **Accessories:**
  - `AttackRing` (`ringadd()`): HP +30, ATK +10, `spBonusATK` +15 (Total ATK +25), Mana +10, Def +5, SPD +3
  - `MagicNecklace` (`necklaceadd()`): HP +25, Sp.ATK +10, `spBonusSPATK` +15 (Total Sp.ATK +25), Mana +25, Def +5, SPD +3

### Class Stats and Skill Formulas

| Class | Lv.1 Base (HP / ATK / Sp.ATK / Mana / Def / SPD) | Growth per Level | Skills & Formulas |
| :--- | :--- | :--- | :--- |
| **Warrior** | 150 / 22 / 6 / 40 / 16 / 10 | +24 / +4.0 / +0.5 / +3 / +2.5 / +1.0 | `heavySlash`: `ATK × 1.8` (Mana 15); `buff`: ATK +25%, Def +20% (Mana 20) |
| **Swordman** | 120 / 20 / 8 / 50 / 12 / 20 | +18 / +3.5 / +1.0 / +4 / +1.5 / +3.0 | `quickStrike`: `ATK × 1.1 + SPD × 0.5` (Mana 10); `doubleslash`: `2 × (ATK × 0.85)` (Mana 20) |
| **Paladin** | 160 / 16 / 14 / 70 / 20 / 9 | +26 / +2.5 / +2.0 / +6 / +3.5 / +1.0 | `punish`: `ATK × 1.2 + Def × 0.6 + Sp.ATK × 0.4` (Mana 15); `heal`: `40 + Sp.ATK × 2.2` HP (Mana 25) |
| **Mage** | 90 / 8 / 25 / 100 / 8 / 14 | +12 / +0.5 / +4.5 / +10 / +1.0 / +1.5 | `castSpell`: `Sp.ATK × 1.9` (Mana 20); `armorBreak` (replaces reserved keyword `break`): `Sp.ATK × 1.3` + target Def −30% (Mana 25) |
| **Spellblade** | 115 / 17 / 17 / 75 / 12 / 16 | +17 / +3.0 / +3.0 / +7 / +1.5 / +2.0 | `enchantBlade`: bonus `ATK + Sp.ATK × 0.35` (Mana 20); `magicSlash`: `ATK × 1.1 + Sp.ATK × 1.1` (Mana 20) |

### Key Implementation Notes Identified

1. Renamed `Mage.break()` to `armorBreak(RPGCharacter target)` because `break` is a Java reserved keyword.
2. Noted parameter type `RPGCharacter target` should be standardized across attack methods (including fixing the `targett` typo in `Swordman.doubleslash`) and recommended adding `takeDamage(double amount)` to `RPGCharacter`.
