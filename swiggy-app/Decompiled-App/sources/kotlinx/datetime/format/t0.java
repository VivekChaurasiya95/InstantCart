package kotlinx.datetime.format;

import kotlinx.datetime.YearMonth;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.d f88346a;

    public t0(kotlinx.datetime.internal.format.d dVar) {
        this.f88346a = dVar;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.d a() {
        return this.f88346a;
    }

    @Override // kotlinx.datetime.format.a
    public final kotlinx.datetime.internal.format.parser.b b() {
        return u0.f88348a;
    }

    @Override // kotlinx.datetime.format.a
    public final Object d(kotlinx.datetime.internal.format.parser.b bVar) {
        s sVar = (s) bVar;
        sVar.getClass();
        Integer num = sVar.f88343a;
        u0.a(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = sVar.b;
        u0.a(num2, "monthNumber");
        return new YearMonth(iIntValue, num2.intValue());
    }
}
