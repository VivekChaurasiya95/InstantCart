package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8502a;
    public final int b;

    public d(int i2, int i3) {
        this.f8502a = i2;
        this.b = i3;
        if (i2 >= 0 && i3 >= 0) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i3 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        int i2 = gVar.f8508c;
        s sVar = gVar.f8507a;
        int i3 = this.b;
        int iA = i2 + i3;
        if (((i2 ^ iA) & (i3 ^ iA)) < 0) {
            iA = sVar.a();
        }
        gVar.a(gVar.f8508c, Math.min(iA, sVar.a()));
        int i4 = gVar.b;
        int i5 = this.f8502a;
        int i6 = i4 - i5;
        if (((i5 ^ i4) & (i4 ^ i6)) < 0) {
            i6 = 0;
        }
        gVar.a(Math.max(0, i6), gVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f8502a == dVar.f8502a && this.b == dVar.b;
    }

    public final int hashCode() {
        return (this.f8502a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f8502a);
        sb.append(", lengthAfterCursor=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
