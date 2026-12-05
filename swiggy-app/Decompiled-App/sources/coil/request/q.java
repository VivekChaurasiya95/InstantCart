package coil.request;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements Iterable, kotlin.jvm.internal.markers.a {
    public static final q b = new q(p0.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13378a;

    public q(Map map) {
        this.f13378a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return Intrinsics.e(this.f13378a, ((q) obj).f13378a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13378a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f13378a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair((String) entry.getKey(), (p) entry.getValue()));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f13378a + ')';
    }
}
