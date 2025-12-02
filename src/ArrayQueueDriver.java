// ArrayQueueDriver.java
// Starter file for the Queue portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runQ2_CallCenterQueue).

public class ArrayQueueDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runQ1_PrintQueue();
        //runQ2_CallCenterQueue();
        //runQ3_ThemeParkRideLine();
        //runQ4_CustomerServiceTickets();
        //runQ5_TaskSchedulingQueue();
        //runQ6_CheckoutLine();
        //runQ7_MessageQueueChatApp();
        //runQ8_PrintSpoolingBurst();
        runQ9_RoundRobinService();
    }

    // Q1 – Print Queue
    private static void runQ1_PrintQueue() {
        // TODO: Implement task Q1 here.
        ArrayQueue<String> Print = new ArrayQueue<>();
        //I want to print out three documents so I put them into a queue
        Print.offer("Document 1");
        Print.offer("Document 2");
        Print.offer("Document 3");
        System.out.println(Print);
        //After some time now the first two documents get printed
        Print.poll();
        Print.poll();
        // Now shows what is left from the queue
        System.out.println(Print);

    }

    // Q2 – Call Center Queue
    private static void runQ2_CallCenterQueue() {
        // TODO: Implement task Q2 here.
        ArrayQueue<String> call = new ArrayQueue<>();
        //Three callers call a call center
        call.offer("Caller1");
        call.offer("Caller2");
        call.offer("Caller3");
        System.out.println(call);
        //now in the order they called they will get answered first
        call.poll();
        System.out.println(call);
        call.poll();
        System.out.println(call);
        call.poll();
        System.out.println(call);

    }

    // Q3 – Theme Park Ride Line
    private static void runQ3_ThemeParkRideLine() {
        // TODO: Implement task Q3 here.
        ArrayQueue<String> ParkRideLine = new ArrayQueue<>();
        //2 riders are waiting for a line for a theme park ride
        ParkRideLine.offer("Rider1");
        ParkRideLine.offer("Rider2");
        System.out.println(ParkRideLine);
        //two new people enter the line
        ParkRideLine.offer("Rider3");
        ParkRideLine.offer("Rider4");
        System.out.println(ParkRideLine);
        //the first two are going to go first since they been waiting the longest
        ParkRideLine.poll();
        ParkRideLine.poll();
        System.out.println(ParkRideLine);
        //Now the next two are going to go
        ParkRideLine.poll();
        ParkRideLine.poll();
        System.out.println(ParkRideLine);
    }

    // Q4 – Customer Service Tickets
    private static void runQ4_CustomerServiceTickets() {
        // TODO: Implement task Q4 here.
        ArrayQueue<String> CustomerServiceTickets = new ArrayQueue<>();
        //Three customers submit their tickets
        CustomerServiceTickets.offer("Customer1");
        CustomerServiceTickets.offer("Customer2");
        CustomerServiceTickets.offer("Customer3");
        System.out.println(CustomerServiceTickets);
        //The first customer gets thier ticket handled so they are dequeued
        CustomerServiceTickets.poll();
        System.out.println(CustomerServiceTickets);
        //Then customer two gets handled next
        CustomerServiceTickets.poll();
        System.out.println(CustomerServiceTickets);
        //Then customer three gets handled
        CustomerServiceTickets.poll();
        System.out.println(CustomerServiceTickets);

    }

    // Q5 – Task Scheduling Queue
    private static void runQ5_TaskSchedulingQueue() {
        // TODO: Implement task Q5 here.
        ArrayQueue<String> TaskSchedulingQueue = new ArrayQueue<>();
        //Lets say I am given a few tasks to do
        TaskSchedulingQueue.offer("Task1");
        TaskSchedulingQueue.offer("Task2");
        TaskSchedulingQueue.offer("Task3");
        TaskSchedulingQueue.offer("Task4");
        //Lets say I do task 1 and 2
        TaskSchedulingQueue.poll();
        TaskSchedulingQueue.poll();
        System.out.println(TaskSchedulingQueue);
        //Now instead I want to do task 4 first instead of task 3
        TaskSchedulingQueue.moveToFront();
        TaskSchedulingQueue.poll();
        System.out.println(TaskSchedulingQueue);
        //Now finally I do task 3
        TaskSchedulingQueue.poll();
        System.out.println(TaskSchedulingQueue);
    }

    // Q6 – Checkout Line at a Store
    private static void runQ6_CheckoutLine() {
        // TODO: Implement task Q6 here.
        ArrayQueue<String> CheckoutLine = new ArrayQueue<>();
        //Three customers are in line at a supermarket
        CheckoutLine.offer("Customer1");
        CheckoutLine.offer("Customer2");
        CheckoutLine.offer("Customer3");
        System.out.println(CheckoutLine);
        //Now one by one they slowly check out
        CheckoutLine.poll();
        System.out.println(CheckoutLine);
        CheckoutLine.poll();
        System.out.println(CheckoutLine);
        CheckoutLine.poll();
        System.out.println(CheckoutLine);

    }

    // Q7 – Message Queue in a Chat App
    private static void runQ7_MessageQueueChatApp() {
        // TODO: Implement task Q7 here.
        ArrayQueue<String> MessageQueue = new ArrayQueue<>();
        //Lets say I message three different things to the same friend the order is going to be the messages i sent first are on top
        MessageQueue.offer("Hi how are you?");
        MessageQueue.offer("Want to study later on today?");
        MessageQueue.offer("Want to go to the mall next week?");
        System.out.println(MessageQueue);
        //Now the message I sent first is going to be dequeued
        MessageQueue.poll();
        System.out.println(MessageQueue);
        // now the next message is going to go next since it was the second message sent
        MessageQueue.poll();
        System.out.println(MessageQueue);
        //Now the last message
        MessageQueue.poll();
        System.out.println(MessageQueue);
    }

    // Q8 – Print Spooling with Burst of Jobs
    private static void runQ8_PrintSpoolingBurst() {
        // TODO: Implement task Q8 here.
        ArrayQueue<String> SpoolingBurst = new ArrayQueue<>();
        // a burst of 5 jobs are enqueue
        SpoolingBurst.offer("Job1");
        SpoolingBurst.offer("Job2");
        SpoolingBurst.offer("Job3");
        SpoolingBurst.offer("Job4");
        SpoolingBurst.offer("Job5");
        System.out.println(SpoolingBurst);
        //now all 5 jobs are going to be dequeued
        SpoolingBurst.poll();
        System.out.println(SpoolingBurst);
        SpoolingBurst.poll();
        System.out.println(SpoolingBurst);
        SpoolingBurst.poll();
        System.out.println(SpoolingBurst);
        SpoolingBurst.poll();
        System.out.println(SpoolingBurst);
        SpoolingBurst.poll();
        System.out.println(SpoolingBurst);
    }

    // Q9 – Round-Robin Service (Single Queue Version)
    private static void runQ9_RoundRobinService() {
        // TODO: Implement task Q9 here.
        //Lets say 4 people are in need of service
        ArrayQueue<String> RoundRobinService = new ArrayQueue<>();
        RoundRobinService.offer("Person1");
        RoundRobinService.offer("Person2");
        RoundRobinService.offer("Person3");
        RoundRobinService.offer("Person4");
        System.out.println(RoundRobinService);
        //I serve the first two people
        RoundRobinService.poll();
        RoundRobinService.poll();
        System.out.println(RoundRobinService);
        //Now lets says the first person needs ot be in service again so they go in the back of the queue
        RoundRobinService.offer("Person1");
        System.out.println(RoundRobinService);
        //I serve the third person but now the second person needs to be in service again
        RoundRobinService.poll();
        RoundRobinService.offer("Person2");
        System.out.println(RoundRobinService);
        //This one I had trouble doing so tried the best I can

    }
}
