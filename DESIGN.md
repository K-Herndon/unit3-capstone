# Design explanation

**Why is this topic personal or humorous to you?**
I have an interest in sci-fi and eighteenth century ships

**What does each class represent and why does the primary class contain an object of the second class?**
The Ship class represents the attributes of a ship including the name, number of crewmembers, if it's underway, and the length. Each ship has a 
captain which could contain more attributes and thus necesitates having a second Leader class (though I didn't bother to write more instance 
variables for the Leader class)

**What defaults does your no-argument constructor use, and why?**
My no argument constructor has a null ship name, 0 crew, is not underway, is 0.0 meters long, and uses the no argument Leader constructor. 
I chose these values to make the no argument ship a blank slate.

**What is the purpose of your third constructor? Which arguments does it accept?**
My third constructor only accepts the ship name and length, while other values are set to 0, flase, and null. To me, this represents a ship
that is out of service at a dock for repairs since it doesn't have a crew or a captain and is not underway 
(though in L'Orient's case, it is exploded and sunk in Aboukir Bay).

**How do you ensure the creation counter increases exactly once per object?**
I only increased the counter after calling a constructor. For a more universal solution, I suppose I could've make a method to create an
new object that also increases the counter.

**What does your tester demonstrate?**
My tester calls each constructor once, then call's each constructed Ships toString once, then uses all of the setters to set new values for 
the no-argument constructor, and finally uses getters and print methods to print the new vlaues of the no argument constructor.