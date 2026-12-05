package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.e2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e2 f72202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e2 f72203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f72204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72205g = "GridDishFirstUiItem";

    public k0(String str, e2 e2Var, e2 e2Var2, j0 j0Var) {
        this.f72201c = str;
        this.f72202d = e2Var;
        this.f72203e = e2Var2;
        this.f72204f = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f72201c, k0Var.f72201c) && Intrinsics.e(this.f72202d, k0Var.f72202d) && Intrinsics.e(this.f72203e, k0Var.f72203e) && Intrinsics.e(this.f72204f, k0Var.f72204f);
    }

    public final int hashCode() {
        return this.f72204f.hashCode() + a1.c(this.f72203e.b, a1.c(this.f72202d.b, this.f72201c.hashCode() * 31, 31), 961);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f72205g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72203e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72201c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72202d;
    }

    public final String toString() {
        return "GridDishFirstUiItem(id=" + this.f72201c + ", widthDimension=" + this.f72202d + ", heightDimension=" + this.f72203e + ", imageBuilder=null, data=" + this.f72204f + ")";
    }
}
