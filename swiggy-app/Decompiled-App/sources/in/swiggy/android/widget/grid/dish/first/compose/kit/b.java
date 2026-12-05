package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f72127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f72128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72129h = "GridDishFirstBasicUiItem";

    public b(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.dls.imageloading.a aVar3, a aVar4) {
        this.f72124c = str;
        this.f72125d = aVar;
        this.f72126e = aVar2;
        this.f72127f = aVar3;
        this.f72128g = aVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f72124c, bVar.f72124c) && Intrinsics.e(this.f72125d, bVar.f72125d) && Intrinsics.e(this.f72126e, bVar.f72126e) && Intrinsics.e(this.f72127f, bVar.f72127f) && Intrinsics.e(this.f72128g, bVar.f72128g);
    }

    public final int hashCode() {
        int iC = com.swiggy.gandalf.widgets.v2.h.c(this.f72126e, com.swiggy.gandalf.widgets.v2.h.c(this.f72125d, this.f72124c.hashCode() * 31, 31), 31);
        in.swiggy.android.dls.imageloading.a aVar = this.f72127f;
        return this.f72128g.hashCode() + ((iC + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72129h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72126e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72124c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72125d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridDishFirstBasicUiItem(id=", this.f72124c, ", widthDimension=", this.f72125d, ", heightDimension=");
        sbW.append(this.f72126e);
        sbW.append(", imageBuilder=");
        sbW.append(this.f72127f);
        sbW.append(", data=");
        sbW.append(this.f72128g);
        sbW.append(")");
        return sbW.toString();
    }
}
