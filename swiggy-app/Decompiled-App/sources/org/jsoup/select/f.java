package org.jsoup.select;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90369a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f90370c;

    public f(int i2, String str, String str2, boolean z) {
        this.f90370c = i2;
        coil3.network.g.K(str);
        coil3.network.g.K(str2);
        this.f90369a = org.jsoup.internal.a.b(str);
        boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
        str2 = z2 ? w.f(1, 1, str2) : str2;
        String strA = (!z && z2) ? org.jsoup.internal.a.a(str2) : org.jsoup.internal.a.b(str2);
        this.b = strA;
    }

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        int i2 = this.f90370c;
        String str = this.b;
        String str2 = this.f90369a;
        switch (i2) {
            case 0:
                return iVar2.l(str2) && str.equalsIgnoreCase(iVar2.c(str2).trim());
            case 1:
                return iVar2.l(str2) && org.jsoup.internal.a.a(iVar2.c(str2)).contains(str);
            case 2:
                return iVar2.l(str2) && org.jsoup.internal.a.a(iVar2.c(str2)).endsWith(str);
            case 3:
                return !str.equalsIgnoreCase(iVar2.c(str2));
            default:
                return iVar2.l(str2) && org.jsoup.internal.a.a(iVar2.c(str2)).startsWith(str);
        }
    }

    public final String toString() {
        switch (this.f90370c) {
            case 0:
                return androidx.camera.camera2.internal.l.q("[", this.f90369a, "=", this.b, "]");
            case 1:
                return androidx.camera.camera2.internal.l.q("[", this.f90369a, "*=", this.b, "]");
            case 2:
                return androidx.camera.camera2.internal.l.q("[", this.f90369a, "$=", this.b, "]");
            case 3:
                return androidx.camera.camera2.internal.l.q("[", this.f90369a, "!=", this.b, "]");
            default:
                return androidx.camera.camera2.internal.l.q("[", this.f90369a, "^=", this.b, "]");
        }
    }
}
