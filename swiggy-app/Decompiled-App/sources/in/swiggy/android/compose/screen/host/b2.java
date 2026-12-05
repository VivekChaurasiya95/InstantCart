package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34664a;
    public final g2 b;

    public b2(String str, g2 g2Var) {
        this.f34664a = str;
        this.b = g2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Intrinsics.e(this.f34664a, b2Var.f34664a) && this.b.equals(b2Var.b);
    }

    public final int hashCode() {
        String str = this.f34664a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "StoredEntry(parentContentKey=" + this.f34664a + ", instance=" + this.b + ")";
    }
}
