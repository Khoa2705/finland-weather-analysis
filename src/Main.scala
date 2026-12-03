import scala.io.Source

@main def analysis() =

// Go to location of the data
  val fileLocation = "data/kaisaniemi daily.csv"

// Go inside and take out the data
  val source = Source.fromFile(fileLocation)
  val rows = source.getLines()

// Print how many days have the average temperature recorded
  println(Analyzer.actualAverageTempRecord().size)

// Print the number of days in the dataset
  println(Analyzer.totalRecords.size)
  
  source.close()

end analysis
