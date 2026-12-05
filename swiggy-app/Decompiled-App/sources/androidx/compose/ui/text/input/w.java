package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f8537a;
    public final int b;

    public w(String str, int i2) {
        this.f8537a = new androidx.compose.ui.text.h(str);
        this.b = i2;
    }

    @Override // androidx.compose.ui.text.input.f
    public final void a(g gVar) {
        int i2 = gVar.f8509d;
        androidx.compose.ui.text.h hVar = this.f8537a;
        if (i2 != -1) {
            int i3 = gVar.f8510e;
            String str = hVar.b;
            String str2 = hVar.b;
            gVar.d(i2, i3, str);
            if (str2.length() > 0) {
                gVar.e(i2, str2.length() + i2);
            }
        } else {
            int i4 = gVar.b;
            int i5 = gVar.f8508c;
            String str3 = hVar.b;
            String str4 = hVar.b;
            gVar.d(i4, i5, str3);
            if (str4.length() > 0) {
                gVar.e(i4, str4.length() + i4);
            }
        }
        int i6 = gVar.b;
        int i7 = gVar.f8508c;
        int i8 = i6 == i7 ? i7 : -1;
        int i9 = this.b;
        int iD = kotlin.ranges.r.d(i9 > 0 ? (i8 + i9) - 1 : (i8 + i9) - hVar.b.length(), 0, gVar.f8507a.a());
        gVar.f(iD, iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f8537a.b, wVar.f8537a.b) && this.b == wVar.b;
    }

    public final int hashCode() {
        return (this.f8537a.b.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f8537a.b);
        sb.append("', newCursorPosition=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
