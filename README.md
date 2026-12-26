# SodaCanOptimization
A Java-based optimization program that calculates the optimal radius and height of a cylindrical soda can to minimize material usage while maintaining a user-specified volume.

## Project Purpose
This project uses Java and Calculus I optimization to calculate the radius and height that minimize a soda can's surface area while maintaining a user-specified fixed volume.

## How To Run
Compile and run sodacanOptimization using a Java development environment such as BlueJ.

## Mathematics
- V - volume; r - radius; h- height; SA - surface area
- V = πr^2h --> h = V/(πr^2)
- SA = 2πr^2 + 2πrh 
- Substituting h into the SA equation gives:
- SA = 2πr^2 + 2V/r
- Differentiate the SA equation
- SA' = 4πr - 2v/r^2
- Set SA' equal to zero to find critical points
- 4πr - 2v/r^2 = 0 --> r^3 = V/(2π) 
- r = cbrt(V/(2π))
- Assuming r will create a minimum
- Substitute r back into the earlier equation for h to get the optimized value of h

## Project Status 
Completed 
