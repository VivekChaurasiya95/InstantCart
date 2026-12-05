package in.swiggy.android.widget.menu.reorder.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f75738e;

    public d0(String str) {
        str.getClass();
        this.f75736c = str;
        this.f75737d = "MenuVerticalItemCollapsedUiItem";
        this.f75738e = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.e(this.f75736c, ((d0) obj).f75736c);
    }

    public final int hashCode() {
        return this.f75736c.hashCode();
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75737d;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75738e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75736c;
    }

    public final String toString() {
        return defpackage.w.D("MenuVerticalItemCollapsedUiItem(id=", this.f75736c, ")");
    }
}
