@main def analysis() =

// Print how many days have the average temperature recorded
  println(Analyzer.actualAverageTempRecord().size)

// Print the number of days in the dataset
  println(Analyzer.dataWithoutDescript.size)

// Print the mean of all 10 years
  println(Analyzer.mean(Analyzer.takeAverageTemp))

// Print the standard deviation of all 10 years
  println(Analyzer.deviation(Analyzer.takeAverageTemp))

// Print the size of the mean and standard deviation by group of month and day
  println(Analyzer.meanAndDeviationByGroup.size)

// Print the unusually hot days
  println(Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot))

// Print the unusually cold days
  println(Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold))

// Print the total abnormal days
  println(Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot) + Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold))


end analysis
