# P00_JavaIntro

<!--
This readme will serve as your lab notebook for this Project 00

Feel free to add to or change the structure of this file to fit your narrative.
Just make sure that the required information for the project is clear!

Prompt questions are given for each section.
-->


# Author

|                  |                                  |
| :--------------- |:---------------------------------|
| Name             | Twidy Kwae                       |
| Computer + OS    | Dell Windows 11                  |
| Time to Complete | about 2-3 hours                  |
| Partner          | No Partner                       |
| Additional Help  | Programming with Mosh on Youtube |


# Implementations

<!--
Provide a brief summary of how the algorithm or data structure works.
Describe briefly how you implemented each class/function/data structure/algorithm/etc.
How did you check whether the program was working correctly?
Did you test parts individually?
How long did it take to run each implementation against each set of data?
How does the length/structure of the data impact the runtime of the algorithm?
Do the results surprise you?
Provide a short explanation on what you learned about these two implementations.
How are they the same? How are they different?
What happens to when you run each implementation (Brute Force and Binary Search) on the tiny data sets without sorting first?
-->
Here I describe the two implementations: brute force search and binary search.
I used the Algorithms book (page 47 and 48 ) to implement the binary search and brute force search algorithm.
I would say they're both different. For the binary search the list has to be sorted, but for the brute force, it does not need to be sorted. Also, the brute force is easier to implement.
From these implementations, what ive learned is that, although the brute force is easier to implement, it's way less efficient than the binary search, and efficiency is always important
<!-- xxx -->


## Brute Force Search

<!-- xxx -->
The Brute force algorithm iterates/goes through each item and then if it matches the number/key we want, it returns the index, but if not it returns -1. For this algorithm the array does not need to be sorted.

## Binary Search

<!-- xxx -->
The binary search algorithm does require the list to be sorted. For this algorithm, the list is split into half, to easily find the number we're looking for.
So we divide the list into two in the middle, and if the number we're looking for is lesser than the middle, we ignore the right half and search the left half, and vice versa.
This is repeated until the number we're looking for is found, so if the list is not sorted, it would be difficult to have a correct answer since we would not have an ordered list.


# Performance

## Runtimes
The runtime for the brute force grows linearly. So if the number of elements increase, the comparisons increases, hence larger lists takes longer.
For the tiny data sets, both algorithms used less than 5 secs to produce an output and for the large datasets, the binary search algorithm used between 10-15 secs but the 
brute force took a really long time.
The results from the brute force were quite surprising, but it makes sense considering if we had a number at the end of the list and having to go through each element. That would obviously take a lot of time.

<!--
Update the table below with your input sizes and runtimes.
Create additional rows as needed (should run more than 2 tests!).
-->

| Algorithm | Whitelist Size | Testlist Size | Time (secs) |
| :-------- |---------------:|--------------:|------------:|
| brute     |             60 |            72 |    < 5 secs |
| binary    |             60 |            72 |    < 5 secs |
| brute     |             60 |            72 |    < 5 secs |
| binary    |             60 |            72 |    < 5 secs |
| brute     |        8000000 |     100000000 |   7760 secs |
| binary    |        8000000 |     100000000 |  12.38 secs |
| brute     |        8000000 |     100000000 |   5760 secs |
| binary    |        8000000 |     100000000 |  14.58 secs |

<!-- xxx -->



# Known Bugs / Limitations

<!--
What bugs or limitations were troublesome?
What bugs or limitations still remain?
Are these bugs or limitations a problem in your implementation, algorithm, or something else?
How do you know that you did not miss a bug?
What additional tests did you run to ensure that your implementations are correct?
-->
One of the things I struggled with was forgetting to sort the ist before running the binary search. Without sorting, it gave me 
incorrect results.
There are no current bugs. For the binary search algorithm, once the list is sorted, there would be no bugs.

<!-- xxx -->



# Reflections

<!--
Describe whatever help (if any) that you received.
Don't include readings, lectures, but do include any help from people (including course staff, lab TAs, classmates, friends, AI, etc.) and attribute them by name.
How did you discuss the problem with others? (ex: white-board algorithms, looking over code for bugs, looking at print out results, etc.)
Describe any serious problems you encountered.
How much time did you spend writing new code, debugging code, thinking about the algorithms, discussing with someone else, running tests, writing comments and documentation, etc.?
List any other comments here.
Feel free to provide any feedback on how much you learned from doing the assignment, and whether you enjoyed doing it.
-->
This was my first time programming in Java, so I had a lot of help from geeksforgeeks, and youtube to understand Java syntax.
I had to explain the binary search algorithm to myself with the rubber duck method, walking through each step aloud to ensure I understood how it works.
I spent a lot of time learning the Java syntax and also researching different algorithms for searching.
For the sizes of the files, I was not sure if I was to use the number of lines or the sie of the file, so I used this command to get the sizes of the files:
Get-ChildItem -Path .\data_ref
<!-- xxx -->
