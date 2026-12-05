package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f8475a;
    public final int b;

    public a(String str, int i2) {
        this(new androidx.compose.ui.text.h(str), i2);
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        int i2 = gVar.f8509d;
        androidx.compose.ui.text.h hVar = this.f8475a;
        if (i2 != -1) {
            gVar.d(i2, gVar.f8510e, hVar.b);
        } else {
            gVar.d(gVar.b, gVar.f8508c, hVar.b);
        }
        int i3 = gVar.b;
        int i4 = gVar.f8508c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int iD = kotlin.ranges.r.d(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - hVar.b.length(), 0, gVar.f8507a.a());
        gVar.f(iD, iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f8475a.b, aVar.f8475a.b) && this.b == aVar.b;
    }

    public final int hashCode() {
        return (this.f8475a.b.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f8475a.b);
        sb.append("', newCursorPosition=");
        return defpackage.w.o(sb, this.b, ')');
    }

    public a(androidx.compose.ui.text.h hVar, int i2) {
        this.f8475a = hVar;
        this.b = i2;
    }
}
