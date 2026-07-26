import breeze.linalg._
object Pract4_DenseVector {

  def main(args: Array[String]): Unit = {

    val sparseVector = SparseVector(0.0, 2.0, 0.0, 4.0, 6.0)
    val denseVector = sparseVector.toDenseVector

    val vector2 = DenseVector(1.0, 3.0, 5.0, 7.0, 9.0)

    val sum = breeze.linalg.sum(denseVector)
    val mean = sum / denseVector.length
    val dotProduct = denseVector.dot(vector2)

    println("Sparse Vector: " + sparseVector)
    println("Dense Vector: " + denseVector)
    println("Second Vector: " + vector2)
    println("Sum: " + sum)
    println("Mean: " + mean)
    println("Dot Product: " + dotProduct)
  }
}