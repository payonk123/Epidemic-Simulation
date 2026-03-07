# Epidemic Simulation
The epidemic simulation depicts a rapid spread of the disease among the population commuting at changing speed. Some individuals that exit the simulation area won't come back. The epidemic begins after infected individuals join the population. The transmission of the disease is determined by distance and time - healthy individuals have to be close to sick ones for a certain amount of time to get infected.

## Design patterns
The simulation allows for saving and loading the state of the population. Also, the condition of each individual is constantly changing. Thus, the implementation is based on memento and state design pattern.

### State pattern

Individuals are divided into four groups: infected with symptoms (red dots), infected without symptoms (yellow dots), healthy (white dots) and immune (green dots). All infected individuals get immune after a certain amount of time, but the ones that don't show any symptoms have smaller chances of infecting others. Only healthy individuals are susceptible to infection. The immune group is forever safe from the disease.

### Memento pattern

To manage saving and restoring the simulation safely, memento pattern stores a single snapshot in a memento object and a list of all snapshots in a Caretaker object. Thanks to that solution, the list of individuals, which is a simulation's state, can remain private.

## Execution

1. Create a new folder
2. Open the folder in the terminal
3. Enter the command `git clone https://github.com/payonk123/Epidemic-Simulation.git .`
4. Open the folder in Intellij IDEA (file -> open ...)
5. Start the simulation from the main.java file (click ▶️)

![epidemic_simulation](.github/images/epidemic_simulation.gif)


