## Overview

You have been hired by a railway company to build a prototype of the software to manage an interlocking for one corridor in their rail network:
An interlocking is the system that ensures signals and points in a section of railway do not allow trains to occupy the same section of track.

Your system needs to:

Allow trains to pass through the area without colliding.
Avoid deadlock & ensure all trains that enter the area are able to successfully pass through if possible.
Make efficient use of the track

## Your task

Your task is to plan and implement the system described above.

See Rail Network Details below for more information on system layout and requirements
 

First, plan out your system using Petri Nets

Refer to the Notes/Readings listed in the section below for ways to use Petri-nets to represent this type of system.
Include all of your working in your Github commit log/comments.
Since you won't have any code to commit at this stage, you could add your current diagram, or alternately keep a text-based log of your progress whose commits you can add comments on.
Please draw your Petri net diagram in any of the tools (such as https://lucid.app/) and upload it as a PDF file, we will not accept hand-drawings.
Finally, implement your code.

You are given a Java Interface HEREDownload HERE that provides function signatures that your implementing class(es) will need to implement.
Review this and make sure you understand it before writing code.
Your implementation should at minimum contain a class named InterlockingImpl in a file named InterlockingImpl.java that implements the interface above.
Event Driven systems are particularly prone to errors so you'll also need to:

Document your planning of the system (See Logging/Documenting your Progress below)
Write your own suite of test cases for your code (See Testing your Code below)
If you get stuck, ask on Discussion board. Feel free to discuss and plan with your peers, but write the Petri-net and code yourself.

## Programming Language/Software Requirements

Be sure to adhere to the following requirements. Not doing so may result in a reduction or complete loss of marks.

Architecture
Your system must be planned and developed using a Petri-net
Version Control System
Your work must be stored and submitted using GitHub
You will need to log your progress by commenting on your commits
Programming Language
You will need to use Java & JUnit to complete this assignment.

Your code will be run using JDK 11
Your test code will be run using JUnit 4
Your implementation may use any other libraries/classes available in the standard JDK and JUnit, but no other external libraries/classes.
Your classes will be run as shown below:
Compiled with
javac InterlockingImpl.java
Your class' methods will be run by a driver class.
You will need to implement your own driver code for testing.

Tests compiled with:

javac *_Test.java
Each Test run with:

java org.junit.runner.JUnitCore TestName_Test

## Railway Network Details

The corridor consists of 11 sections plus several junctions and crossings:

This can be split into 2 separate parts, a freight line that connects to a set of workshops:

And a passenger line:

These 2 parts use different tracks and trains cannot move between them.

## Junctions

There are 2 main junctions in the corridor.

One where the freight line splits and crosses the passenger line:

Passenger trains should always have priority at this junction.

And another where the passenger line splits from 2 tracks to 3 tracks:

## Entry and Exits

Trains enter and leave the corridor as follows:

Trains travelling South (left-to-right):
Can enter into sections 1 & 3.
Can exit from sections 4, 8, 9 & 11
Trains travelling North (right-to-left):
Can enter into sections 4, 9, 10 & 11
Can exit from sections 2 & 3

## Constraints

Your system needs to:

Allow trains to pass through the area without colliding.
A collision happens if trains:
Occupy the same section of track
i.e. a train should not be permitted to enter a section of track if another train is present
Cross paths as they move between sections
i.e. 2 trains should both not be permitted to enter the same part of an intersection.
Avoid deadlock & ensure all trains that enter the area are able to successfully pass through
i.e. trains should not get stuck.
There may be some scenarios in which avoiding deadlock is not possible, but your system should minimise these.
Avoid mixing freight and passenger trains
i.e. A freight train should not be able to switch to the passenger line
Make efficient use of the tracks
i.e. all sections of track can be utilised.



