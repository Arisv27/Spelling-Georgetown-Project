[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/pQIEr_O8)
[![Open in Codespaces](https://classroom.github.com/assets/launch-codespace-2972f46106e565e64193e422d61a12cf1da4916b45550586e14ef0a7c637dd04.svg)](https://classroom.github.com/open-in-codespaces?assignment_repo_id=17801233)
# Programming Assignment: NYT Spelling Bee Cheater
## COSC 2020 - Advanced Programming

- [Goals](#goals)
- [Description](#description)
- [Specification and requirements](#specification-and-requirements)
  - [Specification](#specification)
  - [Requirements](#requirements)
- [Grading rubric](#grading-rubric)


## Goals

To complete this assignment, you will
- Create and configure a development environment on GitHub Codespaces
- Read Java source code and perform minor modifications
- Submit and autograde yoru program using git

## Resources

For additional help completing this assignment, you may make use of the following resources:

* Instructions on setting up Codespaces for your COSC 2020 homework (on Canvas)
* [Git fundamentals](https://classroom.github.com/a/cTTmUZM7)  (highly recommended)
* [GitHub's "Understanding the codespace lifecycle"](https://docs.github.com/en/codespaces/getting-started/understanding-the-codespace-lifecycle)

## Description

In this assignment, you will modify the (nearly complete) skeleton of a solver for the 
[New York Times Spelling Bee](https://nytimes.com/puzzles/spelling-bee) puzzle.  

The Spelling Bee is a simple game in which the player tries to find words given a set of 7 letters.  The New York Times lists the following rules for the game:

> Words must contain at least 4 letters.  
> Words must include the center letter.  
> Our word list does not include words that are obscure, hyphenated, or proper nouns.  
> No cussing either, sorry.  
> Letters can be used more than once.

As an example, the following screenshot shows a puzzzle with the letters $\{m, l, i, v, d, a, e \}$.  Some words that include these (and only these) letters are found to the right -- it's the player's job to come up with these words.

<img src="resources/example.png" alt="Example Spelling Bee Puzzle" style="width:450px;" />

## Specification and requirements

This is a very short programming assignment -- you may even find most of the correct syntax in the
comments within the given code! The goal here is not to test your knowledge of Java, but to verify
that you've set up all your programming tools correctly.

### Specification

The provided code in this assignment prompts the user to enter the seven letters in the puzzle, and
will then spit out every word in (this repo's) dictionary that both (a) contains the center letter
and (b) consists ony of the letters in the puzzle.

The hardest work in this program is done by two methods with incomplete bodies, which you will
complete so the program can do its job properly.

#### Provided Code

The **vast** majority of the program has been written for you.  You can find the code in [SpellingBeeCheater.java](SpellingBeeCheater.java).

You have two jobs:

* [modify the `doesWordUseCenterLetter` function](SpellingBeeCheater.java#L57) to return true if and only iff the provided `word` argument contains the first letter of the provided `letters` argument.
* [modify the `doesWordUseOnlyTheseLetters` function](SpellingBeeCheater.java#L84) to return true if and only iff the provided `word` argument uses only the letters contained in the `letters` argument.

Before you dive into the code, let's review how the program works:

* In [main](SpellingBeeCheater.java#L143), the program prompts the user to enter in today's letters.  The center letter should be entered first.
* On [lines 164-165](SpellingBeeCheater.java#L164), a new instance of the SpellingBeeCheater class is instantiated, and teh `readDictionaryFile` method is called.  This latter method, as the name implies, reads in a dictionary and stores each word in a vector (i.e., a vector of strings, where each string is a word).
* The [findWords](SpellingBeeCheater.java#L109) function loops through each word in the dictionary.  For each word, it checks whether it only uses the allowed letters (i.e., `doesWordUseOnlyTheseLetters`) and whether it uses the center letter (i.e., `doesWordUseCenterLetter`).  Not incidentally, those are the two functions that you need to fill in.
* The `findWords` function returns the list of matching words, which `main` then prints out.

### Requirements

#### Working on this project

The workflow for this project (and future projects in this class) will look something like the following:
- You accept a GitHub Classroom assignment, which creates a repository ("repo") for you on the
  GitHub website
  - If you're reading this README in your web browser, you've very likely already finished this step!
- *Cloning* your repo to your working environment by creating a GitHub Codespace
- Modifying the `SpellingBeeCheater` file to complete the two methods described above.
- *Committing* your changes to save a snapshot of your work in your repo (i.e., on your Codespace)
- *Pushing* your new commits to GitHub to submit them and trigger the autograder action to run.

You will clone this assignment repo into your local develompent environment (e.g., a GitHub Codespace)
and modify the `SpellingBeeCheater` file to complete the two methods described above. 

The "official" development environment for this assignment is GitHub Codespaces, where you can edit
and run your program. There are instrucitons on how to do this on the course's Canvas site.

#### Editing your code

You should use GitHub Codespaces to edit your program. There are instructions on how to do this on the course's Canvas site.

#### Running your code

From GitHub Codespaces, press F5 to run your code.  Click on the "Terminal" window (see below) to type in the puzzle's keys and, more generally, interact with your program.

![Terminal](resources/terminal.png)

#### Submitting your code

You'll submit your code by using the Source Control environment that's built into Codespaces.  

![Git Commit](resources/git-commit.png)

Click on the Source Control button, as shown in the above figure (see the button on the left-side that's highlighted in yellow).  

Great, now you're in the Source Control section.  You need to choose which changes to "commit" (i.e., save) to your repository.  Chances are, you want to commit all of your changes, so you'll click on the highlighted plus sign.  (It won't appear unless you hover over the area with a mouse.)

Next, type in a meaningful message, e.g., "assignment seems to be working. woo!".

Then, click the Commit button.

OK, that commits your changes to your *local* copy of the repository.  But you also need to "push" your changes to GitHub.  To do that, click on "Sync".

That's it!  You've submitted your assignment.

You can do this repeatedly up to the deadline.


## Grading rubric

This assignment is autograded using GitHub Actions, which run each time you push one or more commits
to GitHub. Your score for this assignment is determined according to the following rubric:

Amazing Feat         | Description                                                             | Points Awarded 
---                  |---                                                                      | :---:
`test-compiles`      | Your `SpellingBeeCheater.java` compiles without error                   | 10
`test-center-letter` | Your `SpellingBeeCheater.doesWordUseCenterLetter` works correctly       | 10
`test-only-letters`  | Your `SpellingBeeCheater.doesWordUseOnlyTheseLetters` works correctly   | 10
**Total Points**|                                                                              | 30

### Checking the autograder

This homework assignment is autograded, meaning that it's graded by machine.

You can check the status of your assignment, once you push your first commit (see above), by clicking on the Actions button on your repository's GitHub page:

![GitHub Actions](resources/github-actions.png)

You'll then see your history of autograding for this assignment:

![GitHub Workflows](resources/github-workflow-list.png)

Each autograder run will be listed by the commit message (see above) that you submitted for that commit.  A red X means that you didn't earn full credit.  

OK, let's click on the first one to see what went wrong:

![GitHub Autograding Overview](resources/github-autograding-overview.png)

Well, it looks like we got 20 out of 30 points.  Let's click on the `run-autograding-tests` button to get more information.

![GitHub Autograding Detail](resources/github-autograding-detail.png)

At this point, we see that we failed one of the three test cases. In particular, we didn't pass the `test-only-letters` test. You can view the output of each individual test case by scrolling up and expanding that test case.

![GitHub Test Detail](resources/github-test-detail.png)

Our next step is going back and fixing our code, and then repeating the code submission process to restart the autograder.  Then, we re-check the autograder output and see that we've happily earned the green badge and received 30 (of 30) points on the assignment.  We declare success and live happily ever after.

