package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f88363a;

    public f(List list) {
        list.getClass();
        this.f88363a = list;
    }

    @Override // kotlinx.datetime.internal.format.k
    public kotlinx.datetime.internal.format.formatter.c a() {
        List list = this.f88363a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((m) it.next()).a());
        }
        return arrayList.size() == 1 ? (kotlinx.datetime.internal.format.formatter.c) CollectionsKt.o0(arrayList) : new kotlinx.datetime.internal.format.formatter.a();
    }

    @Override // kotlinx.datetime.internal.format.k
    public kotlinx.datetime.internal.format.parser.m b() {
        List list = this.f88363a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((m) it.next()).b());
        }
        return org.jose4j.mac.a.a(arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return Intrinsics.e(this.f88363a, ((f) obj).f88363a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88363a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("ConcatenatedFormatStructure("), CollectionsKt.b0(this.f88363a, ", ", null, null, null, 62), ')');
    }
}
