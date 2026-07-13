package org.example;

import java.util.ArrayList;
import java.util.List;

public class GiacomoLikedList {

    private Giacomo list;

    public GiacomoLikedList() {
        this.list = new Giacomo();
    }

    public GiacomoLikedList(Giacomo list) {
        this.list = list;
    }

    public int size() {
        List<Giacomo> ignore = new ArrayList<>();
        return _size(this.list, ignore);
    }

    public boolean isSquared() {
        int s = size();
        int l = (int)Math.sqrt(s);

        return l*l == s;
    }

    public int getSide() {
        int s = size();
        int l = (int)Math.sqrt(s);

        if (l*l != s)
            throw new IllegalStateException("The list is not squared");

        return l;
    }

    private static int _size(Giacomo list, List<Giacomo> ignore) {
        if (list == null || ignore.contains(list)) return 0;
        ignore.add(list);

        return 1 +
                _size(list.next0, ignore) +
                _size(list.next1, ignore);
    }
}
