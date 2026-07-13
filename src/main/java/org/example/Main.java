package org.example;

public class Main {
    public static void main(String[] args) {
        Giacomo[] internalList = new Giacomo[9];
        for (int i = 0; i < internalList.length; ++i) {
            internalList[i] = new Giacomo();
        }

        // init list
        internalList[0].next0 = internalList[1];
        internalList[0].next1 = internalList[3];
        internalList[1].next0 = internalList[2];
        internalList[1].next1 = internalList[4];
        internalList[2].next0 = null;
        internalList[2].next1 = internalList[5];

        internalList[3].next0 = internalList[4];
        internalList[3].next1 = internalList[6];
        internalList[4].next0 = internalList[5];
        internalList[4].next1 = internalList[7];
        internalList[5].next0 = null;
        internalList[5].next1 = internalList[8];

        internalList[6].next0 = internalList[7];
        internalList[6].next1 = null;
        internalList[7].next0 = internalList[8];
        internalList[7].next1 = null;
        internalList[8].next0 = null;
        internalList[8].next1 = null;

        GiacomoLikedList list = new GiacomoLikedList(internalList[0]);

        // print tests in the terminal
        System.out.println("--- TEST SQUARED LIST ---");
        System.out.println("size: " + list.size());
        System.out.println("isSquared: " + list.isSquared());
        System.out.println();

        System.out.println("--- TEST PRIME GAPS ---");
        PrimeGaps.printStats(100000);
    }
}
