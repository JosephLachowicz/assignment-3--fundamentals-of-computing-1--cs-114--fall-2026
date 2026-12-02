public class Matrix {

  private int[][] matrix;

  public Matrix(int size) {
    matrix = new int[size][size];
  }

  public void fillMatrix() {
    int value = 1;

    for (int row = 0; row < matrix.length; row++) {
      for (int col = 0; col < matrix[row].length; col++) {
        matrix[row][col] = value++;
      }
    }
  }

  public void printMatrix() {

    for (int row = 0; row < matrix.length; row++) {
      for (int col = 0; col < matrix[row].length; col++) {
        System.out.print(matrix[row][col] + " ");
      }
      System.out.println();
    }
  }

  public void flipAcrossDiagonal() {
    int size = matrix.length;

    for (int row = 0; row < size; row++) {
      for (int col = 0; col < size - row - 1; col++) {

        int temp = matrix[row][col];

        matrix[row][col] = matrix[size - 1 - col][size - 1 - row];

        matrix[size - 1 - col][size - 1 - row] = temp;
      }
    }
  }
}
