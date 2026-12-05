package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8536a;
    public final int b;

    public v(int i2, int i3) {
        this.f8536a = i2;
        this.b = i3;
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        boolean z = gVar.f8509d != -1;
        s sVar = gVar.f8507a;
        if (z) {
            gVar.f8509d = -1;
            gVar.f8510e = -1;
        }
        int iD = kotlin.ranges.r.d(this.f8536a, 0, sVar.a());
        int iD2 = kotlin.ranges.r.d(this.b, 0, sVar.a());
        if (iD != iD2) {
            if (iD < iD2) {
                gVar.e(iD, iD2);
            } else {
                gVar.e(iD2, iD);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f8536a == vVar.f8536a && this.b == vVar.b;
    }

    public final int hashCode() {
        return (this.f8536a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f8536a);
        sb.append(", end=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
