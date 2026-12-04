import scala.io.Source

@main def analysis() =

// Print how many days have the average temperature recorded
  println(Analyzer.actualAverageTempRecord().size)

// Print the number of days in the dataset
  println(Analyzer.totalRecords.size)

// Print the mean of all 10 years
  println(Analyzer.mean(Analyzer.takeAverageTemp))

// Print the standard deviation of all 10 years
  println(Analyzer.deviation(Analyzer.takeAverageTemp))

end analysis
