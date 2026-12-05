package in.swiggy.android.widget.list.paging;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f74705a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f74707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.l f74708e;

    public u(List list, a0 a0Var, boolean z, Integer num, in.swiggy.android.tejas.feature.listing.l lVar) {
        list.getClass();
        this.f74705a = list;
        this.b = a0Var;
        this.f74706c = z;
        this.f74707d = num;
        this.f74708e = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            return Intrinsics.e(this.f74705a, uVar.f74705a) && Intrinsics.e(this.b, uVar.b) && this.f74706c == uVar.f74706c && Intrinsics.e(this.f74707d, uVar.f74707d) && this.f74708e == uVar.f74708e;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f74705a.hashCode() * 31;
        a0 a0Var = this.b;
        int iC = defpackage.w.c((iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31, 31, this.f74706c);
        Integer num = this.f74707d;
        return this.f74708e.hashCode() + ((iC + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Page(entities=" + this.f74705a + ", nextKey=" + this.b + ", endOfPaginationReached=" + this.f74706c + ", paginationPosition=" + this.f74707d + ", response=" + this.f74708e + ")";
    }
}
