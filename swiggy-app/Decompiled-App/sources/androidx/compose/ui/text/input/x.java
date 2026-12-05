package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8538a;
    public final int b;

    public x(int i2, int i3) {
        this.f8538a = i2;
        this.b = i3;
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        int iD = kotlin.ranges.r.d(this.f8538a, 0, gVar.f8507a.a());
        int iD2 = kotlin.ranges.r.d(this.b, 0, gVar.f8507a.a());
        if (iD < iD2) {
            gVar.f(iD, iD2);
        } else {
            gVar.f(iD2, iD);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f8538a == xVar.f8538a && this.b == xVar.b;
    }

    public final int hashCode() {
        return (this.f8538a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f8538a);
        sb.append(", end=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
