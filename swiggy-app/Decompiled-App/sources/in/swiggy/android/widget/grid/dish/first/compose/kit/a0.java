package in.swiggy.android.widget.grid.dish.first.compose.kit;

import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72119d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f72122g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f72120e = l2.b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72123h = "GridDishFirstToingBoldV2UiItem";

    public a0(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.dls.imageloading.a aVar2, z zVar) {
        this.f72118c = str;
        this.f72119d = aVar;
        this.f72121f = aVar2;
        this.f72122g = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f72118c, a0Var.f72118c) && Intrinsics.e(this.f72119d, a0Var.f72119d) && Intrinsics.e(this.f72120e, a0Var.f72120e) && Intrinsics.e(this.f72121f, a0Var.f72121f) && Intrinsics.e(this.f72122g, a0Var.f72122g);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72119d, this.f72118c.hashCode() * 31, 31);
        this.f72120e.getClass();
        int i2 = (341920149 + iC) * 31;
        in.swiggy.android.dls.imageloading.a aVar = this.f72121f;
        return this.f72122g.hashCode() + ((i2 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72123h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72120e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72118c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72119d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstToingBoldV2UiItem(id=", this.f72118c, ", widthDimension=", this.f72119d, ", heightDimension=");
        sbW.append(this.f72120e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72121f);
        sbW.append(", data=");
        sbW.append(this.f72122g);
        sbW.append(")");
        return sbW.toString();
    }
}
