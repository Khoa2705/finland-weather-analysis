import Analyzer.WeatherStatus
import Analyzer.WeatherStatus.{Normal, UnusuallyCold, UnusuallyHot}

import scala.io.Source
import scala.math.*
import java.time.LocalDate

object Analyzer:

  val fileLocation = "data/kaisaniemi daily.csv"
  val source = Source.fromFile(fileLocation)
  val rows = source.getLines()
  val dataWithoutDescript = rows.drop(1).toVector
  val records = dataWithoutDescript.map( set =>
      val daily = set.filterNot( _ == '"').split(",")
      DailyWeather(daily(0), daily(1).toInt, daily(2).toInt, daily(3).toInt, daily(5).toDoubleOption, daily(6).toDoubleOption, daily(7).toDoubleOption))

  // Return data where average temp is defined
  def actualAverageTempRecord(): Vector[DailyWeather] = records.filter( data => data.averageTemp.isDefined)

  def mean(sample: Vector[Option[Double]]) = sample.flatten.sum / sample.count(_.isDefined)

  def deviation(sample: Vector[Option[Double]]): Double =
    val realData = sample.flatten
    val average = mean(sample)
    val sumOfSquares = realData.map( x => (x - average) * (x - average) ).sum
    sqrt( sumOfSquares / (realData.size - 1 ) )

  // Return the averageTemp of every day in the period
  val takeAverageTemp = records.map( row => row.averageTemp)

  val daysWithoutLeapDay = records.filterNot( row => row.month == 2 && row.day == 29)

  // Group the data by day and month, meaning the same day and month in the 10-year period (etc. 1/1/2016, 1/1/2917, 1/1/2018, ...)
  val groupOfDayAndMonth = daysWithoutLeapDay.groupBy( row => (row.day, row.month) )

  // Take average temp for each group, compute mean and deviation on all group then put it into case class DayAndMonth
  val meanAndDeviationByGroup = groupOfDayAndMonth.map( (dayAndMonth, dailyWeather) =>
    val averageTempForGroup = dailyWeather.map( _.averageTemp)
    val dayMean = mean(averageTempForGroup)
    val dayDeviation = deviation(averageTempForGroup)
    dayAndMonth -> DayAndMonth(dayAndMonth._1, dayAndMonth._2, dayMean, dayDeviation) )

  enum WeatherStatus:
    case Normal, UnusuallyHot, UnusuallyCold

  // Abnormal is defined by T exceeds mean + 2 * deviation
  val classifiedDaysByMeanAndDeviation =
    daysWithoutLeapDay.flatMap( row => row.averageTemp.map( realAverageTemp =>
      val specificDay = meanAndDeviationByGroup(row.day, row.month)
      if realAverageTemp > specificDay.mean + 2 * specificDay.deviation then
        row -> WeatherStatus.UnusuallyHot
      else if realAverageTemp < specificDay.mean - 2 * specificDay.deviation then
        row -> WeatherStatus.UnusuallyCold
      else
        row -> WeatherStatus.Normal ) )

  // Sorting rule: sort by standard score (z-score): (averageTemp - mean) / deviation
  val top10Hottest = classifiedDaysByMeanAndDeviation.filter( _._2 == WeatherStatus.UnusuallyHot).map( _._1).sortBy( row => row.averageTemp.map( realAverageTemp =>
    val specificDay = meanAndDeviationByGroup(row.day, row.month)
    (realAverageTemp - specificDay.mean) / specificDay.deviation) ).reverse.take(10)

  val top10Coldest = classifiedDaysByMeanAndDeviation.filter( _._2 == WeatherStatus.UnusuallyCold).map( _._1).sortBy( row => row.averageTemp.map( realAverageTemp =>
    val specificDay = meanAndDeviationByGroup(row.day, row.month)
    (realAverageTemp - specificDay.mean) / specificDay.deviation) ).take(10)

  def median(sample: Vector[Option[Double]]): Double =
    val ascending = sample.flatten.sorted
    val sampleSize = ascending.size
    if sampleSize % 2 == 0 then
      (ascending.apply(sampleSize / 2) + ascending.apply((sampleSize - 1) / 2)) /2
    else
      ascending.apply( sampleSize / 2)

  // Return q1, q3 and IQR
  def IQRAndQ1AndQ3(sample: Vector[Option[Double]]): Quartile =
    val ascending = sample.flatten.sorted
    val sampleSize = ascending.size
    val splitSample = ascending.splitAt(sampleSize / 2)
    if sampleSize % 2 == 0 then
      val q1 = median(splitSample._1.map(Some(_)))
      val q3 = median(splitSample._2.map(Some(_)))
      Quartile(q1, q3, q3 - q1)
    else
      val q1 = median(splitSample._1.map(Some(_)))
      val q3 = median(splitSample._2.tail.map(Some(_)))
      Quartile(q1, q3, q3 - q1)

  val iqrByGroup: Map[(Int, Int), Quartile] = groupOfDayAndMonth.map( (dayAndMonth, dailyWeather) =>
    val averageTemp = dailyWeather.map( _.averageTemp)
    val iqr = IQRAndQ1AndQ3(averageTemp)
    dayAndMonth -> iqr )

  val classifiedDaysByIQR: Vector[(DailyWeather, WeatherStatus)] =
    daysWithoutLeapDay.flatMap( row => row.averageTemp.map( realAverageTemp =>
      val specificDay = iqrByGroup(row.day, row.month)
      if realAverageTemp > specificDay.q3 + 1.5 * specificDay.iqr then
        row -> WeatherStatus.UnusuallyHot
      else if realAverageTemp < specificDay.q1 - 1.5 * specificDay.iqr then
        row -> WeatherStatus.UnusuallyCold
      else
        row -> WeatherStatus.Normal ))

  val setOfClassifiedDaysByIQR = classifiedDaysByIQR.filter( _._2 != Normal).toSet

  val setOfClassifiedDaysByMeanAndDeviation = classifiedDaysByMeanAndDeviation.filter( _._2 != Normal).toSet
  
  val intersectInTwoMethods = setOfClassifiedDaysByIQR.intersect(setOfClassifiedDaysByMeanAndDeviation)
  
  val iqrDiffByMean = setOfClassifiedDaysByIQR.diff(setOfClassifiedDaysByMeanAndDeviation)
  
  val meanDiffByIQR = setOfClassifiedDaysByMeanAndDeviation.diff(setOfClassifiedDaysByIQR)

  def rangeTemp(max: Option[Double], min: Option[Double]) =
    max.flatMap( realMax => min.map( realMin => realMax - realMin) )

  val validMaxAndMin = records.filterNot( row => row.maxTemp.isEmpty || row.minTemp.isEmpty).map( row => TempRange(row.month, rangeTemp(row.maxTemp, row.minTemp)))

  val sortedTempRange = validMaxAndMin.groupBy( _.month).map( (month, monthRange) => month -> mean(monthRange.map(dayRange => dayRange.range)) ).toVector.sortBy( _._1)

  val daysPerYear = daysWithoutLeapDay.groupBy( _.year).map( (year, dailyWeather) => year -> dailyWeather.size ).toVector.sortBy( _._1).toMap

  val anomaliesInAYearIQR = classifiedDaysByIQR.filterNot(_._2 == Normal).groupBy(_._1.year).map( (year, status) => year -> status.size )

  val anomaliesInAYearMean = classifiedDaysByMeanAndDeviation.filterNot(_._2 == Normal).groupBy(_._1.year).map( (year, status) => year -> status.size )

  val percentageIQR = daysPerYear.map( (year, days) =>
    val anomalies = anomaliesInAYearIQR.getOrElse(year, 0)
    year -> (anomalies * 1.0 / days * 100)).toVector.sortBy( _._1)

  val percentageMean = daysPerYear.map( (year, days) =>
    val anomalies = anomaliesInAYearMean.getOrElse(year, 0)
    year -> (anomalies * 1.0 / days * 100)).toVector.sortBy( _._1)

  // Group by month will get 12 group (12 same years in the 10-year period as a group) while group by month and year will get each seperate month in a year, meaning there will be 12 group in a year * 10 years = 120 groups
  val anomaliesByMonthIQR = classifiedDaysByIQR.filterNot(_._2 == Normal).groupBy(_._1.month).map( (month, status) => month -> status.size ).toVector.sortBy( _._1)

  val anomaliesByMonthMean = classifiedDaysByMeanAndDeviation.filterNot(_._2 == Normal).groupBy(_._1.month).map( (month, status) => month -> status.size ).toVector.sortBy( _._1 )

  val sortedDays = classifiedDaysByIQR.filterNot( _._2 == Normal).sortBy( row => (row._1.year, row._1.month, row._1.day) )

  // Find the consecutive extreme days (acc is Vector[Vector[(DailyWeather, WeatherStatus)] type and curr is (DailyWeather, WeatherStatus) tuple2, return back every consecutive days in a tuple encapsulate by a vector
  val streak = sortedDays.foldLeft(Vector.empty[Vector[(DailyWeather, WeatherStatus)]])((acc, curr) =>
    if acc.isEmpty then
      Vector(Vector(curr))
    else
      val lastDay = acc.last.last // Find the yesterday (acc.last is Vector[(DailyWeather, WeatherStatus)] then last again takes the tuple), now current is today
      if LocalDate.of(lastDay._1.year, lastDay._1.month, lastDay._1.day).plusDays(1) == LocalDate.of(curr._1.year, curr._1.month, curr._1.day) && lastDay._2 == curr._2 then
        acc.init :+ (acc.last :+ curr) // a trick: acc.init take all except the last then we add the curr on the acc.last and add together (just like splitting and plus on the last part then conjugate again)
      else
        acc :+ Vector(curr) // just make a new Vector with 1 component
  ).filter( _.size >= 2 ).sortBy( _.size ).reverse.map( smallStreak =>
    val first = smallStreak.head._1
    val last = smallStreak.last._1
    val status = smallStreak.head._2
    val duration = smallStreak.size
    s"${first.year}/${first.month}/${first.day} - ${last.year}/${last.month}/${last.day}: $duration days($status)" // format: yyyy/mm/dd - yyyy/mm/dd: x days(status)
  )
  source.close()