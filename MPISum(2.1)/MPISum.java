import mpi.*;

public class MPISum {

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

        // Local Sum
        int localSum = 0;

        for (int i = 0; i < recv.length; i++)
            localSum += recv[i];

        System.out.println(
                "Process " + rank +
                " Local Sum: " + localSum);

        // Gather
        int[] gathered = new int[size];

        MPI.COMM_WORLD.Gather(
                new int[]{localSum}, 0, 1, MPI.INT,
                gathered, 0, 1, MPI.INT,
                0);

        // Final Sum
        if (rank == 0) {

            int finalSum = 0;

            for (int i = 0; i < gathered.length; i++)
                finalSum += gathered[i];

            System.out.println("Final Sum: " + finalSum);
        }

        MPI.Finalize();
    }
}