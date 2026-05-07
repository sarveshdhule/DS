import mpi.*;

public class MPIReciprocal {

    public static void main(String args[]) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = 8;
        int chunkSize = n / size;

        int[] send = null;
        int[] recv = new int[chunkSize];

        if (rank == 0)
            send = new int[]{1,2,3,4,5,6,7,8};
        else
            send = new int[n];

        // Scatter
        MPI.COMM_WORLD.Scatter(
                send, 0, chunkSize, MPI.INT,
                recv, 0, chunkSize, MPI.INT,
                0);

        // Reciprocal
        double[] recArr = new double[chunkSize];

        for (int i = 0; i < recv.length; i++)
            recArr[i] = 1.0 / recv[i];

        // Gather
        double[] result = new double[n];

        MPI.COMM_WORLD.Gather(
                recArr, 0, chunkSize, MPI.DOUBLE,
                result, 0, chunkSize, MPI.DOUBLE,
                0);

        // Print Result
        if (rank == 0) {

            System.out.print("Reciprocal Array: ");

            for (int i = 0; i < result.length; i++)
                System.out.print(result[i] + " ");

            System.out.println();
        }

        MPI.Finalize();
    }
}