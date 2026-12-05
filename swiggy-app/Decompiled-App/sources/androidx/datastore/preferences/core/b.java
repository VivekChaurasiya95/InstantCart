package androidx.datastore.preferences.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f10380a;
    public final a b;

    public b(LinkedHashMap linkedHashMap, boolean z) {
        this.f10380a = linkedHashMap;
        this.b = new a(z);
    }

    @Override // androidx.datastore.preferences.core.g
    public final Map a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f10380a.entrySet();
        int iA = o0.a(b0.q(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                pair = new Pair(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.f87263a, pair.b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    @Override // androidx.datastore.preferences.core.g
    public final Object b(e eVar) {
        eVar.getClass();
        Object obj = this.f10380a.get(eVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void c() {
        if (this.b.f10379a.get()) {
            defpackage.e.f("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void d(e eVar, Object obj) {
        eVar.getClass();
        c();
        LinkedHashMap linkedHashMap = this.f10380a;
        if (obj == null) {
            c();
            linkedHashMap.remove(eVar);
        } else if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.I0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(eVar, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(eVar, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(eVar, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zE;
        if (obj instanceof b) {
            LinkedHashMap linkedHashMap = ((b) obj).f10380a;
            LinkedHashMap linkedHashMap2 = this.f10380a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zE = Intrinsics.e(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zE = true;
                                } else {
                                    zE = false;
                                }
                            } else {
                                zE = false;
                            }
                            if (!zE) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.f10380a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return CollectionsKt.b0(this.f10380a.entrySet(), ",\n", "{\n", "\n}", MutablePreferences$toString$1.b, 24);
    }

    public /* synthetic */ b(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
