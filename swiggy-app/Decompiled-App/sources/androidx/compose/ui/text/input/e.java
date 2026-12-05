package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8504a;
    public final int b;

    public e(int i2, int i3) {
        this.f8504a = i2;
        this.b = i3;
        if (i2 >= 0 && i3 >= 0) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i3 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.f8504a; i3++) {
            int i4 = i2 + 1;
            int i5 = gVar.b;
            if (i5 <= i4) {
                i2 = i5;
                break;
            }
            i2 = (Character.isHighSurrogate(gVar.b((i5 - i4) + (-1))) && Character.isLowSurrogate(gVar.b(gVar.b - i4))) ? i2 + 2 : i4;
        }
        int iA = 0;
        for (int i6 = 0; i6 < this.b; i6++) {
            int i7 = iA + 1;
            int i8 = gVar.f8508c;
            s sVar = gVar.f8507a;
            if (i8 + i7 >= sVar.a()) {
                iA = sVar.a() - gVar.f8508c;
                break;
            }
            iA = (Character.isHighSurrogate(gVar.b((gVar.f8508c + i7) + (-1))) && Character.isLowSurrogate(gVar.b(gVar.f8508c + i7))) ? iA + 2 : i7;
        }
        int i9 = gVar.f8508c;
        gVar.a(i9, iA + i9);
        int i10 = gVar.b;
        gVar.a(i10 - i2, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8504a == eVar.f8504a && this.b == eVar.b;
    }

    public final int hashCode() {
        return (this.f8504a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f8504a);
        sb.append(", lengthAfterCursor=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
