@main def analysis() =

// Print how many days have the average temperature recorded
  println(Analyzer.actualAverageTempRecord().size)

// Print the number of days in the dataset
  println(Analyzer.totalRecords.size)

// Print the mean of all 10 years
  println(Analyzer.mean(Analyzer.takeAverageTemp))

// Print the standard deviation of all 10 years
  println(Analyzer.deviation(Analyzer.takeAverageTemp))

// Print the mean and standard deviation by group of month and day
  println(Analyzer.meanAndDeviationByGroup)

end analysis
