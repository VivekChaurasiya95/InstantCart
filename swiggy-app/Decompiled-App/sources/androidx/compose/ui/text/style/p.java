package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f8667c = new p(com.google.android.gms.dynamite.f.o0(0), com.google.android.gms.dynamite.f.o0(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8668a;
    public final long b;

    public p(long j2, long j3) {
        this.f8668a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return androidx.compose.ui.unit.o.a(this.f8668a, pVar.f8668a) && androidx.compose.ui.unit.o.a(this.b, pVar.b);
    }

    public final int hashCode() {
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.f8668a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) androidx.compose.ui.unit.o.e(this.f8668a)) + ", restLine=" + ((Object) androidx.compose.ui.unit.o.e(this.b)) + ')';
    }
}
