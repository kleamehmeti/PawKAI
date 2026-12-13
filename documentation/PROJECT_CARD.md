# Project card

## Team

Team name: PawKAI

| Name | GitHub username |
|------|-----------------|
| Klea Mehmeti | kleamehmeti |
| Ilari Xhoxha | ilarixhoxha |
| Adelajda Muzhaqi | adelajda-muzhaqi |

Repository: https://github.com/kleamehmeti/PawKAI

## The idea

What the program does, in two sentences: 
PawKAI is a console program for a veterinary clinic that keeps track of owners, their pets and every visit. It shows which pets are due for a check-up and calculates each owner's bill.


Who uses it, and what they want to get done:
The clinic staff, who want to register owners and pets, record visits, see which pets are due for a check-up and give an owner their bill.

## Classes

Four to eight classes. Leave out the console class and main.

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| Clinic | Keeps all registered owners and loops over a list of `Pet` (polymorphism), for example to find the pets due for a check-up or to let each pet make its sound. |
| Owner | Holds an owner's contact details and their pets, and adds up their bill. |
| Pet | Abstract class that holds a pet's visits and declares the methods each animal does its own way, such as `makeSound()`. |
| Dog | A pet with a weight; large dogs cost more and old dogs need check-ups more often. |
| Cat | A pet that is indoor or outdoor; outdoor cats need check-ups more often. |
| Rabbit | A pet with frequent check-ups whose treatments cost extra. |
| Visit | Records one visit: its type, the day it happened and the price charged. |
| VisitType | Enum of the kinds of visit the clinic offers, each with its price. |

## Relationships

- Hierarchy: abstract class `Pet` with subclasses `Dog`, `Cat` and `Rabbit`.
  The method each subclass does differently: `makeSound()` (a dog barks, a cat meows, a rabbit squeaks), `getCheckupIntervalMonths()` and `calculatePrice(VisitType type)` — a dog's depend on its age and weight, a cat's on whether it lives indoors, and a rabbit pays extra for treatments. `Clinic` loops over a list of `Pet` and calls these methods without knowing which animal each one is.
- Owns a list: `Owner` holds a list of `Pet` and is the only class that changes it.
- Enum: `VisitType` with the constants `CHECKUP`, `VACCINATION`, `TREATMENT`, each carrying a price.

## Menu

At least four actions:

1. Register an owner and a pet
2. Record a visit
3. Show the pets due for a check-up
4. Show an owner's bill
5. Show all pets, each with its own sound

## Sprint 2

What the finished program will do that this version will not, in one sentence: It will use real dates, save the data to a file, test when check-ups fall due and show the day's appointments in a window.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Klea Mehmeti | `Pet`, `Dog` and `VisitType` |
| Ilari Xhoxha | `Cat`, `Visit` and `Owner` |
| Adelajda Muzhaqi | `Rabbit`, `Clinic` and the console menu |
