package in.swiggy.android.widget.menu.header.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m1 f75588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75589g;

    public n1(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, m1 m1Var) {
        aVar2.getClass();
        this.f75585c = str;
        this.f75586d = aVar;
        this.f75587e = aVar2;
        this.f75588f = m1Var;
        this.f75589g = "MenuHeaderUiItem";
    }

    public static n1 n(n1 n1Var, m1 m1Var) {
        String str = n1Var.f75585c;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = n1Var.f75586d;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = n1Var.f75587e;
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new n1(str, aVar, aVar2, m1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Intrinsics.e(this.f75585c, n1Var.f75585c) && Intrinsics.e(this.f75586d, n1Var.f75586d) && Intrinsics.e(this.f75587e, n1Var.f75587e) && Intrinsics.e(this.f75588f, n1Var.f75588f);
    }

    public final int hashCode() {
        return this.f75588f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f75587e, com.swiggy.gandalf.widgets.v2.h.c(this.f75586d, this.f75585c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75589g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75587e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75585c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75586d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("MenuHeaderUiItem(id=", this.f75585c, ", widthDimension=", this.f75586d, ", heightDimension=");
        sbW.append(this.f75587e);
        sbW.append(", data=");
        sbW.append(this.f75588f);
        sbW.append(")");
        return sbW.toString();
    }
}
