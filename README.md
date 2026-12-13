# PawKAI

**PawKAI** is a console program for a veterinary clinic. It keeps track of owners, their
pets and every visit, shows which pets are due for a check-up and calculates each owner's
bill.

It is built for the clinic staff, who need to register owners and pets, record visits, see
which pets are due for a check-up and give an owner their bill. The project covers classes
and objects, encapsulation, inheritance with an abstract class, polymorphism and enums.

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

## What it does

- **Owners and pets:** each owner has contact details and a list of pets. Only the owner changes that list.
- **Three kinds of pet:** dogs (with a weight), cats (indoor or outdoor) and rabbits.
- **Visits:** each visit records its type, the month it happened and the price charged.
- **Visit types:** `CHECKUP`, `VACCINATION` and `TREATMENT`, each with a label for people and its base price (2000, 3000 and 5000 lek).
- **Pricing:** dogs over 25 kg pay 20% more, a cat's price depends on whether it lives indoors, and rabbits pay extra for treatments.
- **Check-ups:** dogs older than 7 need one every 6 months instead of every 12; outdoor cats and rabbits are due for check-ups more often.
- **Bills:** an owner's bill adds up every visit across all of their pets.

## Classes

| Class | Responsibility |
|---|---|
| `Main` | Starts the program: creates the clinic, adds sample data and opens the menu. |
| `ClinicConsole` | The menu. The only class that reads what the user types and prints answers. |
| `Clinic` | Keeps all registered owners and loops over a list of `Pet`, for example to find the pets due for a check-up or to let each pet make its sound. |
| `Owner` | Holds an owner's contact details and their pets, and adds up their bill. |
| `Pet` | Abstract class that gives every pet its own id (P-1001, P-1002, ...), holds its visits and declares the methods each animal does its own way. Its visit list can be read from outside but not changed. |
| `Dog` | A pet with a weight. Dogs over 25 kg pay 20% more, and dogs older than 7 need a check-up every 6 months instead of every 12. |
| `Cat` | A pet that is indoor or outdoor. Outdoor cats need check-ups more often. |
| `Rabbit` | A pet with frequent check-ups whose treatments cost extra. |
| `Visit` | Records one visit: its type, the month it happened and the price charged. |
| `VisitType` | Enum of the kinds of visit the clinic offers, each with a label for people and its base price. |

### Class diagram

[![PawKAI class diagram](media/pawkai-class-diagram.svg)](media/pawkai-class-diagram.svg)

*Click the diagram to open it at full size.*

### Polymorphism

`Pet` declares three methods that each subclass does its own way:

| Method | Dog | Cat | Rabbit |
|---|---|---|---|
| `makeSound()` | barks | meows | squeaks |
| `getCheckupIntervalMonths()` | 6 months if older than 7, otherwise 12 | depends on whether it lives indoors | frequent |
| `calculatePrice(VisitType type)` | 20% more if over 25 kg | depends on whether it lives indoors | extra for treatments |

`Clinic` loops over a list of `Pet` and calls these methods without knowing which animal
each one is.

## Running

Requirements: a JDK.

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

## Roadmap

Sprint 2 will turn this version into the finished program:

- real dates instead of month numbers;
- saving the data to a file;
- tests for when check-ups fall due;
- a window that shows the day's appointments.

## Use of AI

We use AI tools throughout the project to help improve our documentation. Every AI-assisted change is reviewed and edited by the team before it's committed.

## Authors

- [Klea Mehmeti](https://github.com/kleamehmeti)
- [Ilari Xhoxha](https://github.com/ilarixhoxha)
- [Adelajda Muzhaqi](https://github.com/adelajda-muzhaqi)

## Team and responsibilities

Each member builds one pet class and two other parts first.

| | Klea Mehmeti | Ilari Xhoxha | Adelajda Muzhaqi |
|---|---|---|---|
| **Builds first** | `Pet`, `Dog`, `VisitType` | `Cat`, `Visit`, `Owner` | `Rabbit`, `Clinic`, the console menu |
