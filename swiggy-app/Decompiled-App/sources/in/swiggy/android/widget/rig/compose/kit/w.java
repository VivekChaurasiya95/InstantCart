package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f77831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ListBuilder f77834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f77835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f77836i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f77838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f77839l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f77837j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k2 f77840m = new k2(1.0f);
    public final l2 n = l2.b;
    public final String o = "rig_optimised";

    public w(String str, q qVar, String str2, boolean z, ListBuilder listBuilder, boolean z2, Integer num, String str3, Function1 function1) {
        this.f77830c = str;
        this.f77831d = qVar;
        this.f77832e = str2;
        this.f77833f = z;
        this.f77834g = listBuilder;
        this.f77835h = z2;
        this.f77836i = num;
        this.f77838k = str3;
        this.f77839l = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f77830c, wVar.f77830c) && Intrinsics.e(this.f77831d, wVar.f77831d) && Intrinsics.e(this.f77832e, wVar.f77832e) && this.f77833f == wVar.f77833f && Intrinsics.e(this.f77834g, wVar.f77834g) && this.f77835h == wVar.f77835h && Intrinsics.e(this.f77836i, wVar.f77836i) && Intrinsics.e(this.f77837j, wVar.f77837j) && Intrinsics.e(this.f77838k, wVar.f77838k) && Intrinsics.e(this.f77839l, wVar.f77839l);
    }

    public final int hashCode() {
        int iHashCode = (this.f77831d.hashCode() + (this.f77830c.hashCode() * 31)) * 31;
        String str = this.f77832e;
        int iC = defpackage.w.c((this.f77834g.hashCode() + defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77833f)) * 31, 31, this.f77835h);
        Integer num = this.f77836i;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f77837j;
        return this.f77839l.hashCode() + defpackage.w.b((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.f77838k);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77830c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77840m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigOptimisedUiItem(id=");
        sb.append(this.f77830c);
        sb.append(", header=");
        sb.append(this.f77831d);
        sb.append(", title=");
        androidx.compose.ui.unit.a.A(sb, this.f77832e, ", showTitle=", this.f77833f, ", nestedItemSlots=");
        sb.append(this.f77834g);
        sb.append(", isPartOfCollection=");
        sb.append(this.f77835h);
        sb.append(", fixedRailHeightDp=");
        androidx.appcompat.widget.a1.A(sb, this.f77836i, ", initialScrollIndex=", this.f77837j, ", accessibilityLabel=");
        sb.append(this.f77838k);
        sb.append(", onNestedImpression=");
        sb.append(this.f77839l);
        sb.append(")");
        return sb.toString();
    }
}
