package in.swiggy.android.widget.grid.dish.first.compose.kit;

import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72182d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f72185g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f72183e = l2.b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72186h = "GridDishFirstToingV2UiItem";

    public i0(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.dls.imageloading.a aVar2, h0 h0Var) {
        this.f72181c = str;
        this.f72182d = aVar;
        this.f72184f = aVar2;
        this.f72185g = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.f72181c, i0Var.f72181c) && Intrinsics.e(this.f72182d, i0Var.f72182d) && Intrinsics.e(this.f72183e, i0Var.f72183e) && Intrinsics.e(this.f72184f, i0Var.f72184f) && Intrinsics.e(this.f72185g, i0Var.f72185g);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72182d, this.f72181c.hashCode() * 31, 31);
        this.f72183e.getClass();
        int i2 = (341920149 + iC) * 31;
        in.swiggy.android.dls.imageloading.a aVar = this.f72184f;
        return this.f72185g.hashCode() + ((i2 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72186h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72183e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72181c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72182d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstToingV2UiItem(id=", this.f72181c, ", widthDimension=", this.f72182d, ", heightDimension=");
        sbW.append(this.f72183e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72184f);
        sbW.append(", data=");
        sbW.append(this.f72185g);
        sbW.append(")");
        return sbW.toString();
    }
}
