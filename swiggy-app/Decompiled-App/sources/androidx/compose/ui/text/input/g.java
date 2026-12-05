package androidx.compose.ui.text.input;

import androidx.compose.ui.text.a1;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f8507a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8510e;

    public g(androidx.compose.ui.text.h hVar, long j2) {
        String str = hVar.b;
        s sVar = new s();
        sVar.f8526a = str;
        sVar.f8527c = -1;
        sVar.f8528d = -1;
        this.f8507a = sVar;
        this.b = a1.f(j2);
        this.f8508c = a1.e(j2);
        this.f8509d = -1;
        this.f8510e = -1;
        int iF = a1.f(j2);
        int iE = a1.e(j2);
        if (iF < 0 || iF > str.length()) {
            com.google.gson.internal.c.i(str.length(), defpackage.w.r(iF, "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            com.google.gson.internal.c.i(str.length(), defpackage.w.r(iE, "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        com.google.gson.internal.c.t(defpackage.w.g(iF, iE, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i2, int i3) {
        long jE = com.facebook.appevents.j.e(i2, i3);
        this.f8507a.b(i2, i3, "");
        long jL = k.a.L(com.facebook.appevents.j.e(this.b, this.f8508c), jE);
        h(a1.f(jL));
        g(a1.e(jL));
        int i4 = this.f8509d;
        if (i4 != -1) {
            long jL2 = k.a.L(com.facebook.appevents.j.e(i4, this.f8510e), jE);
            if (a1.c(jL2)) {
                this.f8509d = -1;
                this.f8510e = -1;
            } else {
                this.f8509d = a1.f(jL2);
                this.f8510e = a1.e(jL2);
            }
        }
    }

    public final char b(int i2) {
        s sVar = this.f8507a;
        androidx.collection.i iVar = sVar.b;
        if (iVar == null) {
            return sVar.f8526a.charAt(i2);
        }
        if (i2 < sVar.f8527c) {
            return sVar.f8526a.charAt(i2);
        }
        int iH = iVar.h();
        int i3 = sVar.f8527c;
        return i2 < iH + i3 ? iVar.e(i2 - i3) : sVar.f8526a.charAt(i2 - ((iH - sVar.f8528d) + i3));
    }

    public final a1 c() {
        int i2 = this.f8509d;
        if (i2 != -1) {
            return new a1(com.facebook.appevents.j.e(i2, this.f8510e));
        }
        return null;
    }

    public final void d(int i2, int i3, String str) {
        s sVar = this.f8507a;
        if (i2 < 0 || i2 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i2, "start (", ") offset is outside of text region "));
            return;
        }
        if (i3 < 0 || i3 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i3, "end (", ") offset is outside of text region "));
        } else {
            if (i2 > i3) {
                com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "Do not set reversed range: ", " > "));
                return;
            }
            sVar.b(i2, i3, str);
            h(str.length() + i2);
            g(str.length() + i2);
            this.f8509d = -1;
            this.f8510e = -1;
        }
    }

    public final void e(int i2, int i3) {
        s sVar = this.f8507a;
        if (i2 < 0 || i2 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i2, "start (", ") offset is outside of text region "));
        } else if (i3 < 0 || i3 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i3, "end (", ") offset is outside of text region "));
        } else if (i2 >= i3) {
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "Do not set reversed or empty range: ", " > "));
        } else {
            this.f8509d = i2;
            this.f8510e = i3;
        }
    }

    public final void f(int i2, int i3) {
        s sVar = this.f8507a;
        if (i2 < 0 || i2 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i2, "start (", ") offset is outside of text region "));
        } else if (i3 < 0 || i3 > sVar.a()) {
            com.google.gson.internal.c.i(sVar.a(), defpackage.w.r(i3, "end (", ") offset is outside of text region "));
        } else if (i2 > i3) {
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "Do not set reversed range: ", " > "));
        } else {
            h(i2);
            g(i3);
        }
    }

    public final void g(int i2) {
        if (!(i2 >= 0)) {
            androidx.compose.ui.text.internal.a.a("Cannot set selectionEnd to a negative value: " + i2);
        }
        this.f8508c = i2;
    }

    public final void h(int i2) {
        if (!(i2 >= 0)) {
            androidx.compose.ui.text.internal.a.a("Cannot set selectionStart to a negative value: " + i2);
        }
        this.b = i2;
    }

    public final String toString() {
        return this.f8507a.toString();
    }
}
