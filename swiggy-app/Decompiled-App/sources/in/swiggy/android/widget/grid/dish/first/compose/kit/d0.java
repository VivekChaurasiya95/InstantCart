package in.swiggy.android.widget.grid.dish.first.compose.kit;

import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72149d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f72152g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f72150e = l2.b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72153h = "GridDishFirstToingUiItem";

    public d0(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.dls.imageloading.a aVar2, c0 c0Var) {
        this.f72148c = str;
        this.f72149d = aVar;
        this.f72151f = aVar2;
        this.f72152g = c0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f72148c, d0Var.f72148c) && Intrinsics.e(this.f72149d, d0Var.f72149d) && Intrinsics.e(this.f72150e, d0Var.f72150e) && Intrinsics.e(this.f72151f, d0Var.f72151f) && Intrinsics.e(this.f72152g, d0Var.f72152g);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72149d, this.f72148c.hashCode() * 31, 31);
        this.f72150e.getClass();
        int i2 = (341920149 + iC) * 31;
        in.swiggy.android.dls.imageloading.a aVar = this.f72151f;
        return this.f72152g.hashCode() + ((i2 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72153h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72150e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72148c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72149d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstToingUiItem(id=", this.f72148c, ", widthDimension=", this.f72149d, ", heightDimension=");
        sbW.append(this.f72150e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72151f);
        sbW.append(", data=");
        sbW.append(this.f72152g);
        sbW.append(")");
        return sbW.toString();
    }
}
