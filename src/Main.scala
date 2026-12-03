import scala.io.Source

@main def analysis() =

// Go to location of the data
  val fileLocation = "data/kaisaniemi daily.csv"

// Go inside and take out the data
  val source = Source.fromFile(fileLocation)
  val rows = source.getLines()

// Take first 5 rows
  val firstFiveRows = rows.take(5).foreach(println)

  source.close()

end analysis
