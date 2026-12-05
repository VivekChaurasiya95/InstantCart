package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f53632a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53633c;

    public b0(in.swiggy.android.widget.compose.kit.h0 h0Var, String str, int i2) {
        this.f53632a = h0Var;
        this.b = str;
        this.f53633c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f53632a == b0Var.f53632a && this.b.equals(b0Var.b) && this.f53633c == b0Var.f53633c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53633c) + defpackage.w.b(this.f53632a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectionSlotEntry(slot=");
        sb.append(this.f53632a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", listIndex=");
        return androidx.camera.camera2.internal.l.r(sb, this.f53633c, ")");
    }
}
