

Project Name : Weekly Coding Practice Report

1 Objective

The objective of this program is to calculate and display a weekly coding practice report including statistics such as:

• Total Problems Attempted
• Total Problems Solved
• Success Percentage
• Total Practice Hours
• Average Problems Solved Per Day
• Productive Days and Non-Productive Days
• Weekly Target Status
• Consistency Status


2 Inputs

The program uses the following input values (hardcoded in the program):

• totalProblemsAttempted : int – Total number of problems attempted in the week.
• totalProblemsSolved    : int – Total number of problems solved in the week.
• totalPracticeHours     : double – Total hours spent on coding practice in the week.
• productiveDays         : int – Number of productive days in the week.
• nonProductiveDays      : int – Number of non-productive days in the week.


3 Processing

The program performs the following calculations:

  Success Percentage
  = (totalProblemsSolved * 100.0) / totalProblemsAttempted

  Total Days
  = productiveDays + nonProductiveDays

  Average Problems Solved Per Day
  = totalProblemsSolved / totalDays

  Practice Hours Per Day
  = totalPracticeHours / totalDays

  Problems Solved Per Day
  = totalProblemsSolved / totalDays

  Weekly Target Check
  If totalProblemsSolved >= 35
      Weekly Target = Achieved
  Else
      Weekly Target = Not Achieved

  Consistency Check
  If practiceHoursPerDay >= 2 AND problemsSolvedPerDay >= 5
      Consistency Status = Good
  Else
      Consistency Status = Need Improvement

 4 Outputs

  WEEKLY CODING PRACTICE REPORT
  
  Total Problems Attempted 50
  Total Problems Solved 37
  Success Percentage 74.0%
  Total Practice Hours 15.5
  Average Problems Solved Per Day 5.28
  Productive Days 6
  Non-Productive Days 1
  Weekly Target Status Achieved 
  Consistency Status Good 
