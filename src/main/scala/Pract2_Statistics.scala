object Pract2_Statistics {

  def main(args: Array[String]): Unit = {

    val numbers = List(5,15,10,30,20,55)

    val mean = numbers.sum.toDouble / numbers.length

    val sorted = numbers.sorted
    val median =
      if (sorted.length % 2 == 0)
        (sorted(sorted.length / 2 - 1) + sorted(sorted.length / 2)) / 2.0
      else
        sorted(sorted.length / 2)

    val mode = numbers
      .groupBy(identity)
      .mapValues(_.size)
      .maxBy(_._2)
      ._1

    println("Numbers: " + numbers)
    println("Mean: " + mean)
    println("Median: " + median)
    println("Mode: " + mode)
  }
}