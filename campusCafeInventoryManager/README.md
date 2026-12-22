What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.

> We predicted 7.9 → 7 and 5 → 5.00 with double precision but that was wrong only single precision. Byte() does to signed 8 bit and wraps for numbers greater than 127 so that is -126.
> Not surprised by the lines.
 
 
What is the difference between the static variable totalProducts and the instance variable name?

> Variable name is associated to the object whereas the totalProducts is a variable of the class. This value changes by any call in any object and is universal across all objects of that class. 

What does the copy constructor do, and why does changing p2.name not change p1.name?

> Copy constructor is used for passing an object of the class or another class to copy certain parameters or all to a new object being instantiated. p2.name changes since we call name of that object which is not a static variable, and is unique to each object.

Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?

> Implicit type conversion can lead to loss of data/messy conversion. Explicit tells Java to drop that value and convert to int before making any calculations giving exact value which is coded.