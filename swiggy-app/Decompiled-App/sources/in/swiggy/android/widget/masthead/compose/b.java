package in.swiggy.android.widget.masthead.compose;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2 f74845d;

    public b(c2 c2Var, String str) {
        c2Var.getClass();
        this.f74844c = str;
        this.f74845d = c2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f74844c, bVar.f74844c) && Intrinsics.e(this.f74845d, bVar.f74845d);
    }

    public final int hashCode() {
        return this.f74845d.hashCode() + (this.f74844c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74844c;
    }

    public final String toString() {
        return "MastheadUiItem(id=" + this.f74844c + ", uiItem=" + this.f74845d + ")";
    }
}
