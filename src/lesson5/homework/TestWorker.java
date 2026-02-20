package lesson5.homework;

import java.util.Random;

public class TestWorker {

    private static final int WORKER_COUNT = 5;
    private static final int WORKER_AGE = 40;

    private static final  Random ageRandom = new java.util.Random();




    public static void main (String []args){

        Worker [] workers = new Worker[WORKER_COUNT];
        for ( int i = 0; i < WORKER_COUNT; i++){
            workers[i] = createWorker(i);
        }

        for (Worker fworker : workers )
            if (fworker.getAge() > WORKER_AGE){
                fworker.info();
            }


    }

    private static Worker createWorker(int i) {
         return new Worker ("name" + i,
                200 + i * 100,
                ageRandom.nextInt(20) + 30,
                "7 999 123 12 10" + i );

    }
}

// public class TestWorker {
//
//     public static final int AGE_WORKER = 40;
//     public  static final int WORKERS_NUMBER = 5;
//
//     public static Random randomWorkers = new Random();
//
//
//     public static void main(String[]args){
//
//         Worker [] workers = new Worker[WORKERS_NUMBER];
//         for (int i = 0; i < WORKERS_NUMBER; i++) {
//             workers[i] = forWorkers(i);
//         }
//
//         for (Worker fworkers : workers)
//             if (fworkers.getAge()> AGE_WORKER )
//                 fworkers.info();
//
//     }
//
//     private static Worker forWorkers(int i) {
//         return new Worker("name" + i,
//                200 + i * 100,
//                randomWorkers.nextInt(20) + 30,
//                "7 999 123 12 10" + i );
//     }
//
//
// }
