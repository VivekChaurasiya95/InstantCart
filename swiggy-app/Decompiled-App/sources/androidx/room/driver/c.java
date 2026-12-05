package androidx.room.driver;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.sqlite.b, androidx.sqlite.db.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AutoCloseable f11786a;

    public c(androidx.sqlite.db.d dVar) {
        dVar.getClass();
        this.f11786a = dVar;
    }

    @Override // androidx.sqlite.db.f
    public String d() {
        return ((g) this.f11786a).b;
    }

    @Override // androidx.sqlite.db.f
    public void e(androidx.sqlite.db.e eVar) {
        g gVar = (g) this.f11786a;
        int length = gVar.f11790d.length;
        for (int i2 = 1; i2 < length; i2++) {
            int i3 = gVar.f11790d[i2];
            if (i3 == 1) {
                eVar.b(i2, gVar.f11791e[i2]);
            } else if (i3 == 2) {
                eVar.p(i2, gVar.f11792f[i2]);
            } else if (i3 == 3) {
                String str = gVar.f11793g[i2];
                str.getClass();
                eVar.n0(i2, str);
            } else if (i3 == 4) {
                byte[] bArr = gVar.f11794h[i2];
                bArr.getClass();
                eVar.G0(i2, bArr);
            } else if (i3 == 5) {
                eVar.i(i2);
            }
        }
    }

    @Override // androidx.sqlite.b
    public androidx.sqlite.a l(String str) {
        str.getClass();
        return new a(((androidx.sqlite.db.d) this.f11786a).I0());
    }

    public c(g gVar) {
        this.f11786a = gVar;
    }
}
