package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e2 f72232d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f72234f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l2 f72233e = l2.b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72235g = "GridDishFirstCompactUiItem";

    public n(String str, e2 e2Var, m mVar) {
        this.f72231c = str;
        this.f72232d = e2Var;
        this.f72234f = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f72231c, nVar.f72231c) && Intrinsics.e(this.f72232d, nVar.f72232d) && Intrinsics.e(this.f72233e, nVar.f72233e) && Intrinsics.e(this.f72234f, nVar.f72234f);
    }

    public final int hashCode() {
        int iC = a1.c(this.f72232d.b, this.f72231c.hashCode() * 31, 31);
        this.f72233e.getClass();
        return this.f72234f.hashCode() + ((341920149 + iC) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72235g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72233e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72231c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72232d;
    }

    public final String toString() {
        return "GridDishFirstCompactUiItem(id=" + this.f72231c + ", widthDimension=" + this.f72232d + ", heightDimension=" + this.f72233e + ", data=" + this.f72234f + ")";
    }
}
