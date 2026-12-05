package kotlinx.serialization.descriptors;

import androidx.collection.d1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.b0;
import kotlin.collections.j0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements SerialDescriptor, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88482a;
    public final com.facebook.appevents.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f88484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f88485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f88486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SerialDescriptor[] f88487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List[] f88488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f88489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f88490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SerialDescriptor[] f88491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f88492l;

    public g(String str, com.facebook.appevents.internal.e eVar, int i2, List list, a aVar) {
        list.getClass();
        this.f88482a = str;
        this.b = eVar;
        this.f88483c = i2;
        this.f88484d = aVar.b;
        ArrayList arrayList = aVar.f88467c;
        this.f88485e = CollectionsKt.C0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f88486f = strArr;
        this.f88487g = j1.b(aVar.f88469e);
        this.f88488h = (List[]) aVar.f88470f.toArray(new List[0]);
        this.f88489i = CollectionsKt.y0(aVar.f88471g);
        strArr.getClass();
        j0 j0Var = new j0(new in.swiggy.android.swiggylytics.eventHandlers.a(strArr, 6));
        ArrayList arrayList2 = new ArrayList(b0.q(j0Var, 10));
        Iterator it = j0Var.iterator();
        while (true) {
            d1 d1Var = (d1) it;
            if (!((Iterator) d1Var.f2116c).hasNext()) {
                this.f88490j = p0.n(arrayList2);
                this.f88491k = j1.b(list);
                this.f88492l = LazyKt.lazy(new in.swiggy.android.swiggylytics.eventHandlers.a(this, 9));
                return;
            }
            IndexedValue indexedValue = (IndexedValue) d1Var.next();
            arrayList2.add(new Pair(indexedValue.b, Integer.valueOf(indexedValue.f87283a)));
        }
    }

    @Override // kotlinx.serialization.internal.m
    public final Set a() {
        return this.f88485e;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.f88490j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f88483c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.f88482a.equals(serialDescriptor.i()) && Arrays.equals(this.f88491k, ((g) obj).f88491k)) {
                int iE = serialDescriptor.e();
                int i2 = this.f88483c;
                if (i2 == iE) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        SerialDescriptor[] serialDescriptorArr = this.f88487g;
                        if (Intrinsics.e(serialDescriptorArr[i3].i(), serialDescriptor.h(i3).i()) && Intrinsics.e(serialDescriptorArr[i3].d(), serialDescriptor.h(i3).d())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.f88486f[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        return this.f88488h[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.f88484d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        return this.f88487g[i2];
    }

    public final int hashCode() {
        return ((Number) this.f88492l.getF87262a()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.f88482a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        return this.f88489i[i2];
    }

    public final String toString() {
        return j1.g(this);
    }
}
