package in.swiggy.dls.componentkit.transitioningsearchbar.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82207a;
    public final String b;

    public a(b bVar, String str) {
        str.getClass();
        this.f82207a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82207a.equals(aVar.f82207a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82207a.hashCode() * 31);
    }

    public final String toString() {
        return "BusinessLineDataModel(businessLineIndicatorDataModel=" + this.f82207a + ", businessLineHint=" + this.b + ")";
    }
}
