import Analyzer.WeatherStatus
import Analyzer.WeatherStatus.{UnusuallyCold, UnusuallyHot}

import scala.io.Source
import scala.math.*

object Analyzer:

  val fileLocation = "data/kaisaniemi daily.csv"
  val source = Source.fromFile(fileLocation)
  val rows = source.getLines()
  val dataWithoutDescript = rows.drop(1).toVector
  val records = dataWithoutDescript.map( set =>
      val daily = set.filterNot( _ == '"').split(",")
      DailyWeather(daily(0), daily(1).toInt, daily(2).toInt, daily(3).toInt, daily(5).toDoubleOption, daily(6).toDoubleOption, daily(7).toDoubleOption))

  def actualAverageTempRecord(): Vector[DailyWeather] =
    val averageTempRecorded = records.filter( data => data.averageTemp.isDefined)
    averageTempRecorded

  def mean(sample: Vector[Option[Double]]) = sample.flatten.sum / sample.count(_.isDefined)

  def deviation(sample: Vector[Option[Double]]): Double =
    val realData = sample.flatten
    val average = mean(sample)
    val sumOfSquares = realData.map( x => (x - average) * (x - average) ).sum
    sqrt( sumOfSquares / (realData.size - 1 ) )

  val takeAverageTemp = records.map( row => row.averageTemp)

  val daysWithoutLeapDay = records.filterNot( row => row.month == 2 && row.day == 29)

  val groupOfDayAndMonth = daysWithoutLeapDay.groupBy( row => (row.day, row.month) )

  // Take average temp for each group, compute mean and deviation on all group then put it into case class DayAndMonth
  val meanAndDeviationByGroup = groupOfDayAndMonth.map( (dayAndMonth, dailyWeather) =>
    val averageTempForGroup = dailyWeather.map( _.averageTemp)
    val dayMean = mean(averageTempForGroup)
    val dayDeviation = deviation(averageTempForGroup)
    dayAndMonth -> DayAndMonth(dayAndMonth._1, dayAndMonth._2, dayMean, dayDeviation) )

  enum WeatherStatus:
    case Normal, UnusuallyHot, UnusuallyCold

  // Abnormal is defined by T exceeds mean + 2*deviation
  val classifiedDays =
    daysWithoutLeapDay.flatMap( row => row.averageTemp.map( realAverageTemp =>
      val specificDay = meanAndDeviationByGroup(row.day, row.month)
      if realAverageTemp > specificDay.mean + 2 * specificDay.deviation then
        row -> WeatherStatus.UnusuallyHot
      else if realAverageTemp < specificDay.mean - 2 * specificDay.deviation then
        row -> WeatherStatus.UnusuallyCold
      else
        row -> WeatherStatus.Normal ) )

  // Sorting rule: sort by standard score (z-score): (averageTemp - mean) / deviation
  val top10Hottest = classifiedDays.filter( _._2 == WeatherStatus.UnusuallyHot).map( _._1).sortBy( row => row.averageTemp.map( realAverageTemp =>
    val specificDay = meanAndDeviationByGroup(row.day, row.month)
    (realAverageTemp - specificDay.mean) / specificDay.deviation) ).reverse.take(10)

  val top10Coldest = classifiedDays.filter( _._2 == WeatherStatus.UnusuallyCold).map( _._1).sortBy( row => row.averageTemp.map( realAverageTemp =>
    val specificDay = meanAndDeviationByGroup(row.day, row.month)
    (realAverageTemp - specificDay.mean) / specificDay.deviation) ).take(10)


  source.close()