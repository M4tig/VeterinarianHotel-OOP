# Veterinary Hotel Management System

Terminal-based application for managing a veterinary hotel.

---

## Project Description

This project implements a management system for a veterinary hotel that includes:

* **Species**
* **Animals**
* **Habitats**
* **Trees**
* **Employees** (veterinarians and caretakers)
* **Vaccines**
* **Medical acts and vaccination history**

The system supports the registration and management of the hotel’s core entities, including habitat management, vaccination workflows, season progression, and persistent application state.

---

## Main Features

### Species and Animals

* Register new animals
* Associate animals with species and habitats
* Transfer animals between habitats
* View all registered animals
* Calculate the satisfaction of an animal

### Habitats and Trees

* Register habitats
* Change habitat area
* Define habitat influence over species
* Add trees to habitats
* View all habitats
* View all trees in a habitat

### Employees

* Register employees
* Manage employee responsibilities
* Support different employee roles:

  * **Veterinarians**
  * **Caretakers**
* View all employees
* Calculate employee satisfaction

### Vaccines and Medical Acts

* Register vaccines
* Vaccinate animals
* View vaccination history
* Track wrong or careless vaccinations

### Search / Lookup Operations

* Show animals in a habitat
* Show medical acts performed on an animal
* Show medical acts performed by a veterinarian
* Show wrong vaccinations

### Application Management

* Open and save application state
* Import data from text files
* Advance the current season
* Show global satisfaction

---

## Project Structure

```text
.
├── README.md
├── hva-app/                 # User interaction / UI layer
│   ├── Makefile
│   └── src/hva/app/
│       ├── animal/
│       ├── employee/
│       ├── habitat/
│       ├── vaccine/
│       ├── search/
│       ├── main/
│       └── exceptions/
├── hva-core/                # Core domain model and business logic
│   ├── Makefile
│   └── src/hva/
│       ├── Hotel.java
│       ├── HotelManager.java
│       └── exceptions/
└── po-uilib/                # Support library used by the project
```

---

## Technical Highlights

* Developed in **Java**
* Structured according to an **object-oriented design**
* Separation between:

  * **core domain logic** (`hva-core`)
  * **user interaction layer** (`hva-app`)
* Custom exception hierarchy for domain and UI validation
* Persistent state management through file operations
* Menu-driven command-line interface

---

## Domain Model Overview

The veterinary hotel manages multiple interconnected entities:

* **Species** are uniquely identified and group animals of the same type.
* **Animals** have a name, species, health status, and habitat.
* **Habitats** have an area, animals, trees, and species-specific influence.
* **Trees** contribute seasonal cleaning effort depending on type, age, and season.
* **Employees** are either veterinarians or caretakers, each with their own responsibilities.
* **Vaccines** can be administered to animals, with the possibility of incorrect vaccination records.

---

## Compilation

Depending on your local setup and the provided course libraries, the project is typically compiled module by module through the supplied `Makefile`s.

### Compile core

```bash
cd hva-core
make
```

### Compile app

```bash
cd ../hva-app
make
```

---

## Set the classpath

Replace /path_to_the_directory with the appropriate directory paths:

``` 
export CLASSPATH=/path_to_the_directory/po-uilib/po-uilib.jar:/path_to_the_directory/hva-core/hva-core.jar:/path_to_the_directory/hva-app/hva-app.jar
```

---

## Running the Project

After compiling, the application can typically be launched from the `hva-app` module.

Example:

```bash
cd hva-app
java -cp ... hva.app.App
```

The exact execution command may depend on:

* your local classpath
* the provided `po-uilib`

---

## Credits

This project was developed by:

* [Martim Afonso](https://github.com/M4tig)
* [Miguel Barbosa](https://github.com/MiguelCBar)

