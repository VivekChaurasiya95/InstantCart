package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f90315c = new e(false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f90316d = new e(true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f90317a;
    public final boolean b;

    public e(boolean z, boolean z2) {
        this.f90317a = z;
        this.b = z2;
    }

    public final void a(org.jsoup.nodes.b bVar) {
        if (bVar == null || this.b) {
            return;
        }
        for (int i2 = 0; i2 < bVar.f90268a; i2++) {
            String[] strArr = bVar.b;
            strArr[i2] = org.jsoup.internal.a.a(strArr[i2]);
        }
    }
}
