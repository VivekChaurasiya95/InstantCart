package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f72257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72258h = "GridDishFirstImmersiveCompactUiItem";

    public q(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.dls.imageloading.a aVar3, j0 j0Var) {
        this.f72253c = str;
        this.f72254d = aVar;
        this.f72255e = aVar2;
        this.f72256f = aVar3;
        this.f72257g = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f72253c, qVar.f72253c) && Intrinsics.e(this.f72254d, qVar.f72254d) && Intrinsics.e(this.f72255e, qVar.f72255e) && Intrinsics.e(this.f72256f, qVar.f72256f) && Intrinsics.e(this.f72257g, qVar.f72257g);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72255e, com.swiggy.gandalf.widgets.v2.h.c(this.f72254d, this.f72253c.hashCode() * 31, 31), 31);
        in.swiggy.android.dls.imageloading.a aVar = this.f72256f;
        return this.f72257g.hashCode() + ((iC + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72258h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72255e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72253c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72254d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstImmersiveCompactUiItem(id=", this.f72253c, ", widthDimension=", this.f72254d, ", heightDimension=");
        sbW.append(this.f72255e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72256f);
        sbW.append(", data=");
        sbW.append(this.f72257g);
        sbW.append(")");
        return sbW.toString();
    }
}
