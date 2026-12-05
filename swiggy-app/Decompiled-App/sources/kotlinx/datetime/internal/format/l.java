package kotlinx.datetime.internal.format;

import kotlinx.datetime.format.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f88369a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f88370c;

    public l(q qVar, kotlinx.datetime.internal.a aVar, int i2) {
        String str = qVar.b;
        aVar = (i2 & 4) != 0 ? null : aVar;
        str.getClass();
        this.f88369a = qVar;
        this.b = str;
        this.f88370c = aVar;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final q a() {
        return this.f88369a;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final Object b() {
        return this.f88370c;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final String c() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final e0 d() {
        return null;
    }
}
