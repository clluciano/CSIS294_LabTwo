import java.util.ArrayList;

public class MerkleTest {

    public static void main(String[] args) {

        // BEGIN Merkle Root Test
        // Create a list of leaves and add them to an ArrayList
        ArrayList<String> lstItems = new ArrayList<String>();
        lstItems.add("t1");
        lstItems.add("t2");
        lstItems.add("t3");
        lstItems.add("t4");
        // Create an instance of our new class and pass in our lstItems to get the merkle root
        Util oUtil = new Util();
        String sMerkleRoot = oUtil.getMerkleRoot(lstItems);
        System.out.println("Merkle Root : " + sMerkleRoot);
        // to test if this worked, go to a hashing website and manually hash the strings and combine their hashes

        // ****************************
        // ** Begin Multithread test **

        // 1. Create an instance of the target class.
        MinerThread oMiner1 = new MinerThread();
        oMiner1.threadName = "Miner 1";
        MinerThread oMiner2 = new MinerThread();
        oMiner2.threadName = "Miner 2";

        // 2. Instantiate a Thread class and pass in the above object.
        Thread oThread1 = new Thread(oMiner1);
        Thread oThread2 = new Thread(oMiner2);

        // 3. Call the start method on the Thread Instance.
        // **** COMMON MISTAKE ****
        // some people call the run method on oMiner1.run();
        // This is wrong, make sure to call the start method on the object that is the instance of the
        // Thread class, not the object that is created by the developer (us)
        oThread1.start();
        oThread2.start();
        System.out.println("This is the main thread");
    }
}


