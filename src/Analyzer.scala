import scala.io.Source

object Analyzer:

  val fileLocation = "data/kaisaniemi daily.csv"
  val source = Source.fromFile(fileLocation)
  val rows = source.getLines()
  val dataWithoutDescript = rows.drop(1).toVector

  def actualAverageTempRecord(): Vector[DailyWeather] =
    val records = dataWithoutDescript.map( set =>
      val daily = set.filterNot( _ == '"').split(",")
      DailyWeather(daily(0), daily(1).toInt, daily(2).toInt, daily(3).toInt, daily(5).toDoubleOption, daily(6).toDoubleOption, daily(7).toDoubleOption))
    val averageTempRecorded = records.filter( data => data.averageTemp.isDefined)
    averageTempRecorded

  def totalRecords = dataWithoutDescript

  source.close()