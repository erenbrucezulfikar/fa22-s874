# Project 3 Prep

**For tessellating pluses, one of the hardest parts is figuring out where to place each plus/how to easily place plus on screen in an algorithmic way.
If you did not implement tesselation, please try to come up with an algorithmic approach to place pluses on the screen. This means a strategy, pseudocode, or even actual code! 
Consider the `HexWorld` implementation provided near the end of the lab (within the lab video). Note that `HexWorld` was the lab assignment from a previous semester (in which students drew hexagons instead of pluses). 
How did your proposed implementation/algorithm differ from the given one (aside from obviously hexagons versus pluses) ? What lessons can be learned from it?**

Answer: The main difference between the tesselation of the pluses and the tesselation of hexagons is the starting point. In the hexagon tesselation you start with empty space and add after, while in the plus you start with a filled in tile. In addition, a recursive algorithim is not as favorable as each row of the plus is the same until it reaches the middle, while each row of the hexagon differs by size - 1. 

-----

**Can you think of an analogy between the process of tessellating pluses and randomly generating a world using rooms and hallways?
What is the plus and what is the tesselation on the Project 3 side?**

Answer: Yes, a room can be a plus and a hallway can be a collection of different pluses similar to how a hallway is a collection of rooms. 

-----
**If you were to start working on world generation, what kind of method would you think of writing first? 
Think back to the lab and the process used to eventually get to tessellating pluses.**

Answer: I would start with an add function that adds one singular version of the total world to the interface. Kind of like an addPlus for the plus tesselation 

-----
**What distinguishes a hallway from a room? How are they similar?**

Answer: a room is a bunch of tiles while a hallway are a group of tiles that connect "rooms" together. They are similar in the sense that they are tiles in which users can interact with.
