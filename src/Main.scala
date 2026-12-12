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

// Print the unusually hot days by mean and deviation
  println("Number of extreme hot days: " + Analyzer.classifiedDaysByMeanAndDeviation.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot))

// Print the unusually cold days by mean and deviation
  println("Number of extreme cold days: " + Analyzer.classifiedDaysByMeanAndDeviation.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold))

// Print the total abnormal days by mean and deviation
  println(s"Number of anomalies: ${Analyzer.classifiedDaysByMeanAndDeviation.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot) + Analyzer.classifiedDaysByMeanAndDeviation.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold)}")

// Print 10 hottest days
  println("Top 10 most unusually hot days (by z-score): ")
  Analyzer.top10Hottest.foreach(println)

// Print 10 coldest days
  println("Top 10 most unusually cold days (by z-score): ")
  Analyzer.top10Coldest.foreach(println)

// Print the unusually hot days by iqr
  println("Number of extreme hot days (by IQR): " + Analyzer.classifiedDaysByIQR.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot))

// Print the unusually cold days by iqr
  println("Number of extreme cold days (by IQR): " + Analyzer.classifiedDaysByIQR.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold))

// Print the total abnormal days by iqr
  println(s"Number of anomalies (by IQR): ${Analyzer.classifiedDaysByIQR.count( _._2 == Analyzer.WeatherStatus.UnusuallyHot) + Analyzer.classifiedDaysByIQR.count( _._2 == Analyzer.WeatherStatus.UnusuallyCold)}")

// Print the anomalies in which the mean and deviation method marks but not the iqr method
  println("Mean and deviation difference from iqr: " + Analyzer.meanDiffByIQR.size)

// Print the anomalies in which the iqr marks but not the mean and deviation method
  println("IQR difference from mean and deviation: " + Analyzer.iqrDiffByMean.size)

// Print the total anomalies that both methods marked
  println("Intersect in two methods: " + Analyzer.intersectInTwoMethods.size)

// Print the temperature range for each month
  println("Temperature range for each month: ")
  Analyzer.sortedTempRange.foreach(println)

// Print the percentage of anomalies in each year by the IQR method
  println("The percentage of anomalies in each year by the IQR method: ")
  Analyzer.percentageIQR.foreach(println)
  
// Print the percentage of anomalies in each year by the mean and deviation method
  println("The percentage of anomalies in each year by the mean and standard deviation method: ")
  Analyzer.percentageMean.foreach(println)

// Print the total anomalies of every month in the 10-year period (12 groups) by the IQR methods:
  println("Total anomalies in each month(by IQR): " +  Analyzer.anomaliesByMonthIQR)

  // Print the total anomalies of every month in the 10-year period (12 groups) by the mean and standard deviation methods:
  println("Total anomalies in each month(by mean and deviation): " + Analyzer.anomaliesByMonthMean)

  // Print the streak of anomalies
  println("Consecutive days that are anomalies (by IQR): ")
  Analyzer.streak.foreach(println)

end analysis
