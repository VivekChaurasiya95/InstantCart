package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f70920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70921g;

    public k0(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, j0 j0Var) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f70917c = str;
        this.f70918d = aVar;
        this.f70919e = aVar2;
        this.f70920f = j0Var;
        this.f70921g = "menu_category_header";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f70917c, k0Var.f70917c) && Intrinsics.e(this.f70918d, k0Var.f70918d) && Intrinsics.e(this.f70919e, k0Var.f70919e) && Intrinsics.e(this.f70920f, k0Var.f70920f);
    }

    public final int hashCode() {
        return this.f70920f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f70919e, com.swiggy.gandalf.widgets.v2.h.c(this.f70918d, this.f70917c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f70921g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f70919e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70917c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f70918d;
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("MenuCategoryHeaderUiItem(id=", this.f70917c, ", widthDimension=", this.f70918d, ", heightDimension=");
        sbW.append(this.f70919e);
        sbW.append(", data=");
        sbW.append(this.f70920f);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ k0(String str, j0 j0Var) {
        this(str, new k2(1.0f), l2.b, j0Var);
    }
}
