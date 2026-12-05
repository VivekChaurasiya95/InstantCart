package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetLoadType f74701a;
    public final WidgetListLoadSource b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f74702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f74703d;

    public s(WidgetLoadType widgetLoadType, WidgetListLoadSource widgetListLoadSource, a0 a0Var, long j2) {
        widgetLoadType.getClass();
        widgetListLoadSource.getClass();
        this.f74701a = widgetLoadType;
        this.b = widgetListLoadSource;
        this.f74702c = a0Var;
        this.f74703d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f74701a == sVar.f74701a && this.b == sVar.b && Intrinsics.e(this.f74702c, sVar.f74702c) && this.f74703d == sVar.f74703d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f74701a.hashCode() * 31)) * 31;
        a0 a0Var = this.f74702c;
        return Long.hashCode(this.f74703d) + ((iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31);
    }

    public final String toString() {
        return "WidgetLoadParams(loadType=" + this.f74701a + ", source=" + this.b + ", key=" + this.f74702c + ", generation=" + this.f74703d + ")";
    }
}
