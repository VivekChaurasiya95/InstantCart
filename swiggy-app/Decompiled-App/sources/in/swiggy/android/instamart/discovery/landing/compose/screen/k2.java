package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53780a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n f53781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.open.item.v4.compose.kit.y f53782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.open.item.v4.compose.kit.m f53783e;

    public k2(String str, boolean z, in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar, in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar) {
        yVar.getClass();
        mVar.getClass();
        this.f53780a = str;
        this.b = z;
        this.f53781c = nVar;
        this.f53782d = yVar;
        this.f53783e = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return Intrinsics.e(this.f53780a, k2Var.f53780a) && this.b == k2Var.b && Intrinsics.e(this.f53781c, k2Var.f53781c) && Intrinsics.e(this.f53782d, k2Var.f53782d) && Intrinsics.e(this.f53783e, k2Var.f53783e);
    }

    public final int hashCode() {
        String str = this.f53780a;
        int iC = defpackage.w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar = this.f53781c;
        return this.f53783e.hashCode() + ((this.f53782d.hashCode() + ((iC + (nVar != null ? nVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("TooltipEligibleItem(itemId=", this.f53780a, ", isSwitchItem=", this.b, ", badge=");
        sbR.append(this.f53781c);
        sbR.append(", pricing=");
        sbR.append(this.f53782d);
        sbR.append(", availability=");
        sbR.append(this.f53783e);
        sbR.append(")");
        return sbR.toString();
    }
}
