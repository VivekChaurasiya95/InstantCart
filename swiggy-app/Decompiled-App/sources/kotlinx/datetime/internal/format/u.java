package kotlinx.datetime.internal.format;

import kotlinx.datetime.format.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f88402a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f88403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f88404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f88405e;

    public u(q qVar, int i2, e0 e0Var, int i3) {
        int i4;
        String str = qVar.b;
        Integer num = (i3 & 16) != 0 ? null : 0;
        e0Var = (i3 & 32) != 0 ? null : e0Var;
        str.getClass();
        this.f88402a = qVar;
        this.b = str;
        this.f88403c = num;
        this.f88404d = e0Var;
        if (i2 < 10) {
            i4 = 1;
        } else if (i2 < 100) {
            i4 = 2;
        } else {
            if (i2 >= 1000) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Max value ", " is too large"));
                throw null;
            }
            i4 = 3;
        }
        this.f88405e = i4;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final q a() {
        return this.f88402a;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final Object b() {
        return this.f88403c;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final String c() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final e0 d() {
        return this.f88404d;
    }
}
