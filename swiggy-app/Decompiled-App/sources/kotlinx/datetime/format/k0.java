package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.d f88316a;

    public k0(kotlinx.datetime.internal.format.d dVar) {
        this.f88316a = dVar;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.d a() {
        return this.f88316a;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.parser.b b() {
        return l0.f88320d;
    }

    @Override // kotlinx.datetime.format.a
    public final Object d(kotlinx.datetime.internal.format.parser.b bVar) {
        r rVar = (r) bVar;
        rVar.getClass();
        int i2 = Intrinsics.e(rVar.f88339a, Boolean.TRUE) ? -1 : 1;
        Integer num = rVar.b;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i2) : null;
        Integer num2 = rVar.f88340c;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i2) : null;
        Integer num3 = rVar.f88341d;
        return kotlinx.datetime.x.a(numValueOf, numValueOf2, num3 != null ? Integer.valueOf(num3.intValue() * i2) : null);
    }
}
