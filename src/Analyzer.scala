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

  def totalRecords = dataWithoutDescript

  def mean(sample: Vector[Option[Double]]) = sample.flatten.sum / sample.count(_.isDefined)

  def deviation(sample: Vector[Option[Double]]): Double =
    val realData = sample.flatten
    val average = mean(sample)
    val sumOfSquares = realData.map( x => (x - average) * (x - average) ).sum
    sqrt( sumOfSquares / (realData.size - 1 ) )

  val takeAverageTemp = records.map( row => row.averageTemp)

  source.close()

  //val test = Vector(Some(12.0), Some(10.0), Some(15.0), Some(30.6), None, None)