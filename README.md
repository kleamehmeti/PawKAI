<h1 align="center">PawKAI</h1>

<p align="center">
A console program for a veterinary clinic:<br>
owners, their pets, every visit, and the bill at the end.
</p>

<p align="center">
<a href="#see-it-run">See it run</a> ·
<a href="#running">Run it yourself</a> ·
<a href="#classes">Classes</a> ·
<a href="#design-decisions">Design decisions</a> ·
<a href="#team">Team</a>
</p>

---

PawKAI is built for the clinic staff, who need to register owners and pets, record visits, see
which pets are due for a check-up and give an owner their bill.

## See it run

The program starts with sample data, so there is something to show straight away. Here we ask
for Ada's bill, then for every pet's sound:

```text
Welcome to PawKAI Veterinary Clinic.

> 4
Owner's name: Ada Lovelace
  Rex: CHECKUP in month 1 - 2400.00 lek
  Bun: TREATMENT in month 2 - 6500.00 lek
Total for Ada Lovelace: 8900.00 lek

> 5
  Rex: Ham ham!
  Bun: Squeak squeak!
  Mia: Meow!
  Luna: Meow!
  Max: Ham ham!
```

*The menu is printed before every `>`. It is left out here to keep the example short.*

### The menu

| Option | Action |
|:---:|---|
| **1** | Register an owner and a pet |
| **2** | Record a visit |
| **3** | Show the pets due for a check-up |
| **4** | Show an owner's bill |
| **5** | Show all pets, each with its own sound |
| **0** | Quit |

## Meet the pets

Each animal answers the same three questions in its own way:

| | Dog | Cat | Rabbit |
|---|---|---|---|
| **Sound** | Ham ham! | Meow! | Squeak squeak! |
| **Check-up every** | 12 months, or 6 if older than 7 | 12 months indoors, 6 outdoors | 4 months |
| **Pays extra** | 20% if over 25 kg | 10% if it lives outdoors | 30% for treatments |

The extra is added to the base price of the visit:

| Visit | Check-up | Vaccination | Treatment |
|---|---|---|---|
| **Base price** | 2000 lek | 3000 lek | 5000 lek |

## Running

You need a JDK, version 14 or newer.

```bash
git clone https://github.com/kleamehmeti/PawKAI.git
```

```bash
cd PawKAI
```

```bash
javac -d out $(find src -name "*.java")
```

```bash
java -cp out Main
```

## Classes

| Class | Responsibility |
|---|---|
| `Main` | Starts the program: creates the clinic, adds sample data and opens the menu. |
| `ClinicConsole` | The menu. The only class that reads what the user types and prints answers. |
| `Clinic` | Keeps all registered owners and loops over their pets, for example to find the ones due for a check-up. |
| `Owner` | Holds an owner's contact details and their pets, and adds up their bill. |
| `Pet` | Abstract class with everything the animals share: an id (P-1001, P-1002, ...), the visits and the steps of pricing. |
| `Dog`, `Cat`, `Rabbit` | The three kinds of pet. Each has its own sound, check-up interval and surcharge. |
| `Visit` | Records one visit: its type, the month it happened and the price charged. |
| `VisitType` | Enum of the kinds of visit, each with a label for people and its base price. |

### Class diagram

[![PawKAI class diagram](media/pawkai-class-diagram.svg)](media/pawkai-class-diagram.svg)

*Click the diagram to open it at full size.*

## Design decisions

**Why is `Pet` abstract?**
Nobody brings "just a pet" to the clinic. It is always a dog, a cat or a rabbit, so `Pet` holds
what they share and can never be created on its own.

**Why is `calculatePrice` final?**
Every visit is priced with the same steps: the base price plus a surcharge. A subclass can change
the surcharge, but it cannot skip or rewrite the steps.

**Why does `Owner` hold pets instead of inheriting from `Pet`?**
An owner is not a kind of pet. An owner *has* pets, and can have many, so `Owner` keeps a list of
them and is the only class that changes it.

**Why does only `ClinicConsole` print?**
The rules stay apart from the screen. In Sprint 2 we can add a window without touching the
classes that hold the rules.

### Three kinds of method in `Pet`

| Kind | What it means | Methods |
|---|---|---|
| `abstract` | Every subclass must write it | `makeSound`, `getCheckupIntervalMonths` |
| Hook | Has a default that a subclass may override | `surchargeFor` (0 unless overridden) |
| `final` | The same for every pet | `calculatePrice`, `addVisit`, `isCheckupDue`, `getTotalCost` |

`Clinic` loops over a list of `Pet` and calls `makeSound` and `isCheckupDue` without knowing which
animal each one is.

## Use of AI

We used AI tools during the project. We reviewed every change, and each of us can explain the whole
program.

## Team

Each member built one pet class and two other parts first.

| Member | Built first |
|---|---|
| [Klea Mehmeti](https://github.com/kleamehmeti) | `Pet`, `Dog`, `VisitType` |
| [Ilari Xhoxha](https://github.com/ilarixhoxha) | `Cat`, `Visit`, `Owner` |
| [Adelajda Muzhaqi](https://github.com/adelajda-muzhaqi) | `Rabbit`, `Clinic`, the console menu |