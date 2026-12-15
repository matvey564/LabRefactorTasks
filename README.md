# Assignment 11 - Refactoring

This is the refactored code from LabRefactorTasks.zip.

All the unit tests pass. Some tests used constructors or public fields that I removed, so I updated them. I also wrote new tests for the bugs I found and fixed. In total there are 25 tests and they all pass.

## Ex1 - Matcher

The match() method was too long because it did three things at once: clipping the values, checking the length and comparing (Long Method). The comments inside it only said which part was which, so they weren't really needed if the parts had proper names (Comments). The bigger problem was that match() changed the actual array that the caller passed in, even though it should only return true or false. There was also an empty constructor that did nothing (Dead Code).

I moved the clipping and the comparison into separate methods, clip() and isWithinDelta(), so the names now explain what the comments used to (Extract Method). The clipped value is only used for the comparison and the original array stays the same (Separate Query from Modifier). Instead of the if inside the loop I used Math.min() (Substitute Algorithm). The length check now happens first, before the loop, and I deleted the empty constructor.

Bug fixed: the method modified the input array. Test: testMatchDoesNotModifyInput.

## Ex2 - Configuration

In load() the same steps were repeated for every property: read it, check for null, parse it and check that it's greater than 0. This was written three times, and the % interval check was written twice (Duplicated Code). Because of that the method was long (Long Method). The variables valueString and value were reused for every property, which made it harder to follow. The fields were public, so anyone could change them from outside without any validation.

I extracted the repeated code into readPositiveInt() and requireMultipleOf() (Extract Method). Each value now has its own variable: newInterval, newDuration and newDeparture (Split Temporary Variable). The fields are private now and have getters, and the test uses those getters (Encapsulate Field). I also replaced the deprecated StringBufferInputStream in the test with StringReader.

Bugs fixed:

- If a value wasn't a number, the code threw NumberFormatException instead of ConfigurationException. Test: testNonNumericValue.
- If load() failed halfway through, some fields had already been changed. Now the fields are only updated after all values are checked. Test: testFailedLoadKeepsPreviousValues.

## Ex3 - Expression

evaluate() used a switch on the op type code, so every new operation or new method would need another switch (Switch Statements). Some fields were only used in some cases: a constant didn't use left and right, and an operation didn't use constant (Temporary Field). The character 'c' was used to mean "constant", which isn't obvious when you read the code.

I made Expression abstract and created two subclasses, Constant and BinaryExpression, so each one handles its own evaluation and the switch is gone (Replace Type Code with Subclasses, Replace Conditional with Polymorphism). The operator is now an enum Operator where each value has its own function, so adding a new operator takes just one line (Replace Type Code with Class). Since Expression is abstract now, I added the factory methods Expression.constant() and Expression.binary(), and changed the test to use them (Replace Constructor with Factory Method).

Bug fixed: an unknown operator was accepted when the expression was created and only failed later in evaluate(). Now it's rejected right away. Test: testUnknownOperatorIsRejected.

## Ex4 - Person

Person was just a data class with public fields and no behaviour (Data Class). Every client read those fields and built the name on its own (Feature Envy). Client2, Client3 and Client4 all built the same "Last, First Middle" format (Duplicated Code), so if the format ever changed, every client would have to be changed too (Shotgun Surgery).

I moved the name building into Person as getFullName() and getFormalName(), and the clients just call these now (Move Method). Inside Person I added two small helper methods, hasMiddle() and middleWithLeadingSpace() (Extract Method). The fields are private and final with getters, and the first and last name can't be null anymore (Encapsulate Field).

## Ex5 - CsvWriter

The class had two different reasons to change: the CSV format and where the output goes (Divergent Change). Everything was printed straight to System.out, so the test couldn't actually check anything, it had no assertions at all. The ',' and '"' characters were written directly in the code (Magic Literals).

I split it into two classes. CsvFormatter builds the CSV text and CsvWriter only writes it (Extract Class). CsvWriter now takes a Writer in its constructor, and the constructor without arguments still writes to System.out (Parameterize). Quotes are doubled with String.replace(), and there's one loop for all the fields instead of a special case for the first one (Substitute Algorithm). The separator and quote characters are now the constants SEPARATOR and QUOTE (Replace Magic Literal with Symbolic Constant). The test writes to a StringWriter and compares the result with the expected output.

Bug fixed: a field with a line break wasn't put in quotes, which makes the CSV invalid. Test: testFieldWithLineBreakIsQuoted.

## Ex6 - TicTacToe

winner() checked rows, columns and diagonals with almost the same code three times (Duplicated Code), and both winner() and suggestMove() were too long (Long Method). There were comments like // check for horizontal winner that were only needed because the code wasn't split into methods (Comments). board was a public StringBuffer, so anyone could change it. There were a lot of magic numbers like '-', 9, -1, 3 and 6 (Magic Numbers). And the constructor with 3 arguments was only used inside makeMove().

Now winner() goes through a WINNING_LINES array in one loop and uses isCompleteLine(), instead of three similar checks (Substitute Algorithm). I extracted findWinningMove(), findFirstEmptyCell() and isEmpty(), so the comments aren't needed anymore (Extract Method). The board is a private immutable String with a getter, and makeMove() returns a new game (Encapsulate Field). The magic numbers are replaced with the constants EMPTY, CELLS and NO_MOVE (Replace Magic Number with Symbolic Constant). I removed the 3-argument constructor and used StringBuilder instead of StringBuffer.

Bugs fixed:

- makeMove() could overwrite a cell that was already taken. Test: testMoveOnTakenCellIsRejected.
- A board with the wrong length was accepted and only failed later with an exception from charAt(). Now the constructor rejects it. Test: testBoardOfWrongSizeIsRejected.
