@main def test() =

  val sample = Vector(2.0,5.0,8.0,4.0,15.0).map( Some(_) )
  assert(math.abs(Analyzer.mean(sample) - 6.8) < 1e-9, s"Mean check failed, get ${Analyzer.mean(sample)}")
  assert(math.abs(Analyzer.deviation(sample) - 5.069516742) < 1e-9, s"SD check failed, get ${Analyzer.deviation(sample)}")

  val equalSample = Vector(2.0, 2.0, 2.0, 2.0).map( Some(_) )
  assert(math.abs(Analyzer.mean(equalSample) - 2.0) < 1e-9, s"Mean check failed, get ${Analyzer.mean(equalSample)}")
  assert(Analyzer.deviation(equalSample) - 0.0 < 1e-9, s"SD check failed, get ${Analyzer.deviation(equalSample)}")

  val evenSample = Vector(-10.0, -7.0, -5.0, 4.0).map( Some(_) )
  assert(math.abs(Analyzer.median(evenSample) - (-6.0)) < 1e-9, s"Median check failed, get ${Analyzer.median(evenSample)}")
  assert(Analyzer.IQRAndQ1AndQ3(evenSample) == Quartile(-8.5, -0.5, 8.0), s"IQR, Q1, Q3 check failed for even sample")

  val oddSample = Vector(-6.0, -4.0, -2.0, 4.0, 8.0).map( Some(_) )
  assert(math.abs(Analyzer.median(oddSample) - (-2.0)) < 1e-9, s"Median check failed, get ${Analyzer.median(oddSample)}")
  assert(Analyzer.IQRAndQ1AndQ3(oddSample) == Quartile(-5.0, 6.0, 11.0), s"IQR, Q1, Q3 check failed for even sample")

  println("The test was successful")