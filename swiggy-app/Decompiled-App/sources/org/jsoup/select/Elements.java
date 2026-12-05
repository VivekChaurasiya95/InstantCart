package org.jsoup.select;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class Elements extends ArrayList<org.jsoup.nodes.i> {
    @Override // java.util.ArrayList
    public final Object clone() {
        Elements elements = new Elements(size());
        Iterator<org.jsoup.nodes.i> it = iterator();
        while (it.hasNext()) {
            elements.add(it.next().clone());
        }
        return elements;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        for (org.jsoup.nodes.i iVar : this) {
            if (sbA.length() != 0) {
                sbA.append("\n");
            }
            sbA.append(iVar.q());
        }
        return org.jsoup.internal.b.g(sbA);
    }
}
