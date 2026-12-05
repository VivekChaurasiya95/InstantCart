package in.swiggy.android.widget.menu.filter.badge.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75303a;
    public final float b;

    public q(float f2, boolean z) {
        this.f75303a = z;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f75303a == qVar.f75303a && androidx.compose.ui.unit.g.c(this.b, qVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Boolean.hashCode(this.f75303a) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("MenuFilterDecoration(showBottomSeparator=", ", bottomContentPadding=", androidx.compose.ui.unit.g.d(this.b), this.f75303a, ")");
    }
}
