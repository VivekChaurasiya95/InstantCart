package in.swiggy.android.widget.menu.combo.item.compose.kit;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f75025f;

    public l(String str, k kVar) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        this.f75022c = str;
        this.f75023d = k2Var;
        this.f75024e = l2.b;
        this.f75025f = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f75022c, lVar.f75022c) && Intrinsics.e(this.f75023d, lVar.f75023d) && Intrinsics.e(this.f75024e, lVar.f75024e) && Intrinsics.e(this.f75025f, lVar.f75025f);
    }

    public final int hashCode() {
        return this.f75025f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f75024e, com.swiggy.gandalf.widgets.v2.h.c(this.f75023d, this.f75022c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75024e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75022c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75023d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("MenuComboItemUiItem(id=", this.f75022c, ", widthDimension=", this.f75023d, ", heightDimension=");
        sbW.append(this.f75024e);
        sbW.append(", data=");
        sbW.append(this.f75025f);
        sbW.append(")");
        return sbW.toString();
    }
}
