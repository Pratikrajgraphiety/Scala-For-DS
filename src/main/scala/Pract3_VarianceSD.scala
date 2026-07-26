object Pract3_VarianceSD {

  def main(args: Array[String]): Unit = {

    val pushups = List(2,11,15,17,30,5,11,15,30)

    val mean = pushups.sum.toDouble / pushups.length

    val variance = pushups.map(x => math.pow(x - mean, 2)).sum / pushups.length

    val standardDeviation = math.sqrt(variance)

    println("Push-ups in 10 Gym Sessions: " + pushups)
    println("Mean: " + mean)
    println("Variance: " + variance)
    println("Standard Deviation: " + standardDeviation)
  }
}