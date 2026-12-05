package androidx.work;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends f0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Class cls, long j2, TimeUnit timeUnit) {
        super(cls);
        timeUnit.getClass();
        androidx.work.impl.model.s sVar = this.f12388c;
        long millis = timeUnit.toMillis(j2);
        sVar.getClass();
        String str = androidx.work.impl.model.s.y;
        if (millis < 900000) {
            r.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j3 = millis < 900000 ? 900000L : millis;
        long j4 = millis < 900000 ? 900000L : millis;
        if (j3 < 900000) {
            r.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        sVar.f12660h = j3 >= 900000 ? j3 : 900000L;
        if (j4 < 300000) {
            r.e().h(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j4 > sVar.f12660h) {
            r.e().h(str, "Flex duration greater than interval duration; Changed to " + j3);
        }
        sVar.f12661i = kotlin.ranges.r.f(j4, 300000L, sVar.f12660h);
    }

    @Override // androidx.work.f0
    public final g0 c() {
        if (this.f12387a && this.f12388c.f12662j.f12380d) {
            com.google.gson.internal.c.t("Cannot set backoff criteria on an idle mode job");
            return null;
        }
        androidx.work.impl.model.s sVar = this.f12388c;
        if (!sVar.q) {
            return new a0(this.b, sVar, this.f12389d);
        }
        com.google.gson.internal.c.t("PeriodicWorkRequests cannot be expedited");
        return null;
    }

    @Override // androidx.work.f0
    public final f0 d() {
        return this;
    }
}
