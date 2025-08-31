public class MinerThread implements Runnable {

    public String threadName;
    // Just to re-iterate, in multithreaded classes the code that is to be executed begins in
    // the run method.
    public void run(){

        System.out.println(threadName + "has started");

        Util oUtil = new Util();
        // Endless loop to keep thead alive.
        while(true){
            oUtil.sleepRandomTime(threadName);

            System.out.println(threadName + " just woke up.");
        }
    }
}
