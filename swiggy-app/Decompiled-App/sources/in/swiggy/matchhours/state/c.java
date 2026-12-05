package in.swiggy.matchhours.state;

import in.swiggy.android.commons.utils.w;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f85147a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public final a a(String str) {
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.b;
        Integer num = (Integer) concurrentHashMap.get(str);
        concurrentHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        ConcurrentHashMap concurrentHashMap2 = this.f85147a;
        Object obj = concurrentHashMap2.get(str);
        if (obj == null) {
            w.n("MatchStateManagerFactory", "Creating new state manager for event type: " + str + " (refs: " + concurrentHashMap.get(str) + ")");
            b bVar = new b();
            Object objPutIfAbsent = concurrentHashMap2.putIfAbsent(str, bVar);
            obj = objPutIfAbsent == null ? bVar : objPutIfAbsent;
        }
        return (a) obj;
    }

    public final boolean b() {
        Collection collectionValues = this.f85147a.values();
        collectionValues.getClass();
        Collection collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((b) ((a) it.next())).f85143d) {
                return true;
            }
        }
        return false;
    }
}
