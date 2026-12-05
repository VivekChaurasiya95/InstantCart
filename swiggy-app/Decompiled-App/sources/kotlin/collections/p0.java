package kotlin.collections;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public class p0 extends o0 {
    public static Map c() {
        EmptyMap emptyMap = EmptyMap.f87281a;
        emptyMap.getClass();
        return emptyMap;
    }

    public static Object d(Map map, Object obj) {
        map.getClass();
        if (map instanceof m0) {
            return ((m0) map).g();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        com.google.gson.internal.c.u(androidx.camera.camera2.internal.l.m(obj, "Key ", " is missing in the map."));
        return null;
    }

    public static HashMap e(Pair... pairArr) {
        HashMap map = new HashMap(o0.a(pairArr.length));
        m(map, pairArr);
        return map;
    }

    public static LinkedHashMap f(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(pairArr.length));
        m(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static Map g(Pair... pairArr) {
        if (pairArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(pairArr.length));
            m(linkedHashMap, pairArr);
            return linkedHashMap;
        }
        EmptyMap emptyMap = EmptyMap.f87281a;
        emptyMap.getClass();
        return emptyMap;
    }

    public static Map h(String str, Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(str);
        return j(linkedHashMap);
    }

    public static LinkedHashMap i(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(pairArr.length));
        m(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final Map j(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            EmptyMap emptyMap = EmptyMap.f87281a;
            emptyMap.getClass();
            return emptyMap;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap k(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map l(Map map, Pair pair) {
        map.getClass();
        if (map.isEmpty()) {
            return o0.b(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.f87263a, pair.b);
        return linkedHashMap;
    }

    public static void m(AbstractMap abstractMap, Pair[] pairArr) {
        pairArr.getClass();
        for (Pair pair : pairArr) {
            abstractMap.put(pair.f87263a, pair.b);
        }
    }

    public static Map n(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            r(iterable, linkedHashMap);
            return j(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            EmptyMap emptyMap = EmptyMap.f87281a;
            emptyMap.getClass();
            return emptyMap;
        }
        if (size == 1) {
            return o0.b((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(collection.size()));
        r(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static Map o(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            EmptyMap emptyMap = EmptyMap.f87281a;
            emptyMap.getClass();
            return emptyMap;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map p(Sequence sequence) {
        sequence.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.f87263a, pair.b);
        }
        return j(linkedHashMap);
    }

    public static Map q(Pair[] pairArr) {
        int length = pairArr.length;
        if (length == 0) {
            EmptyMap emptyMap = EmptyMap.f87281a;
            emptyMap.getClass();
            return emptyMap;
        }
        if (length == 1) {
            return o0.b(pairArr[0]);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(pairArr.length));
        m(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final void r(Iterable iterable, LinkedHashMap linkedHashMap) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.f87263a, pair.b);
        }
    }

    public static LinkedHashMap s(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
