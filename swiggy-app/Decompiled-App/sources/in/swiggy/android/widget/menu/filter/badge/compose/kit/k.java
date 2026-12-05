package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f75267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75268g;

    public k(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, j jVar) {
        aVar2.getClass();
        this.f75264c = str;
        this.f75265d = aVar;
        this.f75266e = aVar2;
        this.f75267f = jVar;
        this.f75268g = "MenuFilterBadgeUiItem";
    }

    public static k n(k kVar, j jVar) {
        String str = kVar.f75264c;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = kVar.f75265d;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = kVar.f75266e;
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new k(str, aVar, aVar2, jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f75264c, kVar.f75264c) && Intrinsics.e(this.f75265d, kVar.f75265d) && Intrinsics.e(this.f75266e, kVar.f75266e) && Intrinsics.e(this.f75267f, kVar.f75267f);
    }

    public final int hashCode() {
        return this.f75267f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f75266e, com.swiggy.gandalf.widgets.v2.h.c(this.f75265d, this.f75264c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75268g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75266e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75264c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75265d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("MenuFilterBadgeUiItem(id=", this.f75264c, ", widthDimension=", this.f75265d, ", heightDimension=");
        sbW.append(this.f75266e);
        sbW.append(", data=");
        sbW.append(this.f75267f);
        sbW.append(")");
        return sbW.toString();
    }
}
