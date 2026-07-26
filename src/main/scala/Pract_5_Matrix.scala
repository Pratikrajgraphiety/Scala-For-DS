import breeze.linalg._
import breeze.stats.distributions.Rand

object Pract_5_Matrix {

  def main(args: Array[String]): Unit = {

    val matrix = DenseMatrix.rand[Double](3, 3, Rand.uniform)

    println("Random Matrix:")
    println(matrix)

    val transpose = matrix.t
    println("\nTranspose:")
    println(transpose)

    val determinant = det(matrix)
    println("\nDeterminant:")
    println(determinant)
  }
}