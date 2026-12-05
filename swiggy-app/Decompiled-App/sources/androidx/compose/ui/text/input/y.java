package androidx.compose.ui.text.input;

import androidx.compose.foundation.text.h2;
import androidx.compose.foundation.text.v0;
import androidx.compose.ui.text.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8539d = new androidx.work.impl.model.e(1, new h2(4), new v0(14));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f8540a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f8541c;

    public y(androidx.compose.ui.text.h hVar, long j2, a1 a1Var) {
        a1 a1Var2;
        this.f8540a = hVar;
        this.b = com.facebook.appevents.j.o(hVar.b.length(), j2);
        if (a1Var != null) {
            a1Var2 = new a1(com.facebook.appevents.j.o(hVar.b.length(), a1Var.f8309a));
        } else {
            a1Var2 = null;
        }
        this.f8541c = a1Var2;
    }

    public static y a(y yVar, androidx.compose.ui.text.h hVar, long j2, int i2) {
        if ((i2 & 1) != 0) {
            hVar = yVar.f8540a;
        }
        if ((i2 & 2) != 0) {
            j2 = yVar.b;
        }
        a1 a1Var = (i2 & 4) != 0 ? yVar.f8541c : null;
        yVar.getClass();
        return new y(hVar, j2, a1Var);
    }

    public static y b(y yVar, String str, long j2, int i2) {
        if ((i2 & 2) != 0) {
            j2 = yVar.b;
        }
        a1 a1Var = yVar.f8541c;
        yVar.getClass();
        return new y(new androidx.compose.ui.text.h(str), j2, a1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return a1.b(this.b, yVar.b) && Intrinsics.e(this.f8541c, yVar.f8541c) && Intrinsics.e(this.f8540a, yVar.f8540a);
    }

    public final int hashCode() {
        int iHashCode = this.f8540a.hashCode() * 31;
        int i2 = a1.f8308c;
        int iC = androidx.camera.camera2.internal.l.c(iHashCode, 31, this.b);
        a1 a1Var = this.f8541c;
        return iC + (a1Var != null ? Long.hashCode(a1Var.f8309a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f8540a) + "', selection=" + ((Object) a1.h(this.b)) + ", composition=" + this.f8541c + ')';
    }

    public y(int i2, String str, long j2) {
        this(new androidx.compose.ui.text.h((i2 & 1) != 0 ? "" : str), (i2 & 2) != 0 ? a1.b : j2, (a1) null);
    }
}
