package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z1 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1 f77856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t1 f77857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ListBuilder f77860h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f77863k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f77861i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f77862j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k2 f77864l = new k2(1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l2 f77865m = l2.b;
    public final String n = "rig_toing_v1";

    public z1(String str, s1 s1Var, t1 t1Var, String str2, boolean z, ListBuilder listBuilder, Function1 function1) {
        this.f77855c = str;
        this.f77856d = s1Var;
        this.f77857e = t1Var;
        this.f77858f = str2;
        this.f77859g = z;
        this.f77860h = listBuilder;
        this.f77863k = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return Intrinsics.e(this.f77855c, z1Var.f77855c) && Intrinsics.e(this.f77856d, z1Var.f77856d) && Intrinsics.e(this.f77857e, z1Var.f77857e) && Intrinsics.e(this.f77858f, z1Var.f77858f) && this.f77859g == z1Var.f77859g && Intrinsics.e(this.f77860h, z1Var.f77860h) && Intrinsics.e(this.f77861i, z1Var.f77861i) && Intrinsics.e(this.f77862j, z1Var.f77862j) && Intrinsics.e(this.f77863k, z1Var.f77863k);
    }

    public final int hashCode() {
        int iHashCode = (this.f77857e.hashCode() + defpackage.w.c(this.f77855c.hashCode() * 31, 31, this.f77856d.f77805a)) * 31;
        String str = this.f77858f;
        int iHashCode2 = (this.f77860h.hashCode() + defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77859g)) * 31;
        Integer num = this.f77861i;
        return this.f77863k.hashCode() + defpackage.w.b((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31, 31, this.f77862j);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f77865m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77855c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77864l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigToingUiItem(id=");
        sb.append(this.f77855c);
        sb.append(", shell=");
        sb.append(this.f77856d);
        sb.append(", header=");
        sb.append(this.f77857e);
        sb.append(", title=");
        sb.append(this.f77858f);
        sb.append(", showTitle=");
        sb.append(this.f77859g);
        sb.append(", nestedItemSlots=");
        sb.append(this.f77860h);
        sb.append(", initialScrollIndex=");
        androidx.appcompat.widget.a1.y(this.f77861i, ", accessibilityLabel=", this.f77862j, ", onNestedImpression=", sb);
        return androidx.activity.a.q(sb, this.f77863k, ")");
    }
}
