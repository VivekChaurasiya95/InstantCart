package androidx.compose.foundation.text.selection;

/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5135a;
    public final long b;

    public c1(long j2, long j3) {
        this.f5135a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return androidx.compose.ui.graphics.a0.d(this.f5135a, c1Var.f5135a) && androidx.compose.ui.graphics.a0.d(this.b, c1Var.b);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.f5135a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        androidx.appcompat.widget.a1.u(this.f5135a, ", selectionBackgroundColor=", sb);
        sb.append((Object) androidx.compose.ui.graphics.a0.j(this.b));
        sb.append(')');
        return sb.toString();
    }
}
