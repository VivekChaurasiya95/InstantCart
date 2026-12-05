package in.swiggy.android.overlays.network;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61428a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f61429c;

    public b(String str, List list, List list2) {
        str.getClass();
        list2.getClass();
        this.f61428a = list;
        this.b = str;
        this.f61429c = list2;
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.f61428a;
    }

    public final List c() {
        return this.f61429c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f61428a, bVar.f61428a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f61429c, bVar.f61429c);
    }

    public final int hashCode() {
        return this.f61429c.hashCode() + w.b(this.f61428a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(com.google.android.gms.internal.ads.a.k("OrderDetails(orderIds=", ", businessLine=", this.b, this.f61428a, ", returns="), this.f61429c, ")");
    }

    public b(List list) {
        this("FOOD", list, EmptyList.f87280a);
    }
}
