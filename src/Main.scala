@main def analysis() =

// Print how many days have the average temperature recorded
  println("Number of actual average temperature recorded: " + Analyzer.actualAverageTempRecord().size)

// Print the number of days in the dataset
  println("Total days: " + Analyzer.dataWithoutDescript.size)

// Print the mean of all 10 years
  println("Mean of 10 years: " + Analyzer.mean(Analyzer.takeAverageTemp))

// Print the standard deviation of all 10 years
  println("Standard deviation of 10 years: " + Analyzer.deviation(Analyzer.takeAverageTemp))

// Print the size of the mean and standard deviation by group of month and day
  println("Number of group classified by mean and standard deviation: " + Analyzer.meanAndDeviationByGroup.size)

// Print the unusually hot days
  println("Number of extreme hot days: " + Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot))

// Print the unusually cold days
  println("Number of extreme cold days: " + Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold))

// Print the total abnormal days
  println(s"Number of anomalies: ${Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot) + Analyzer.classifiedDays.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold)}")

// Print 10 hottest days
  println("Top 10 hottest days: ")
  println(Analyzer.top10Hottest.foreach(println))

// Print 10 coldest days
  println("Top 10 coldest days: ")
  println(Analyzer.top10Coldest.foreach(println))


end analysis
