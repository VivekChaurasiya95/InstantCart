package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8397a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8398c;

    public e0(int i2, long j2, long j3) {
        this.f8397a = j2;
        this.b = j3;
        this.f8398c = i2;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        if ((j2 & 1095216660480L) == 0) {
            androidx.compose.ui.text.internal.a.a("width cannot be TextUnit.Unspecified");
        }
        if ((1095216660480L & j3) == 0) {
            androidx.compose.ui.text.internal.a.a("height cannot be TextUnit.Unspecified");
        }
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.f8398c;
    }

    public final long c() {
        return this.f8397a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return androidx.compose.ui.unit.o.a(this.f8397a, e0Var.f8397a) && androidx.compose.ui.unit.o.a(this.b, e0Var.b) && this.f8398c == e0Var.f8398c;
    }

    public final int hashCode() {
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        return Integer.hashCode(this.f8398c) + androidx.camera.camera2.internal.l.c(Long.hashCode(this.f8397a) * 31, 31, this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Placeholder(width=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.f8397a));
        sb.append(", height=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.b));
        sb.append(", placeholderVerticalAlign=");
        int i2 = this.f8398c;
        if (i2 == 1) {
            str = "AboveBaseline";
        } else if (i2 == 2) {
            str = "Top";
        } else if (i2 == 3) {
            str = "Bottom";
        } else if (i2 == 4) {
            str = "Center";
        } else if (i2 == 5) {
            str = "TextTop";
        } else if (i2 == 6) {
            str = "TextBottom";
        } else {
            str = i2 == 7 ? "TextCenter" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
