package androidx.work;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y0;
import kotlin.text.StringsKt__StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12387a;
    public UUID b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.work.impl.model.s f12388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f12389d;

    public f0(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = this.b.toString();
        string.getClass();
        this.f12388c = new androidx.work.impl.model.s(string, (WorkInfo$State) null, cls.getName(), (String) null, (g) null, (g) null, 0L, 0L, 0L, (e) null, 0, (BackoffPolicy) null, 0L, 0L, 0L, 0L, false, (OutOfQuotaPolicy) null, 0, 0L, 0, 0, (String) null, 16777210);
        this.f12389d = y0.d(cls.getName());
    }

    public final f0 a(String str) {
        str.getClass();
        this.f12389d.add(str);
        return d();
    }

    public final g0 b() {
        g0 g0VarC = c();
        e eVar = this.f12388c.f12662j;
        boolean z = eVar.b() || eVar.f12381e || eVar.f12379c || eVar.f12380d;
        androidx.work.impl.model.s sVar = this.f12388c;
        if (sVar.q) {
            if (z) {
                com.google.gson.internal.c.t("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (sVar.f12659g > 0) {
                com.google.gson.internal.c.t("Expedited jobs cannot be delayed");
                return null;
            }
        }
        if (sVar.x == null) {
            List listSplit$default = StringsKt__StringsKt.split$default(sVar.f12655c, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null);
            String strI = listSplit$default.size() == 1 ? (String) listSplit$default.get(0) : (String) CollectionsKt.c0(listSplit$default);
            if (strI.length() > 127) {
                strI = kotlin.text.b0.I(127, strI);
            }
            sVar.x = strI;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        androidx.work.impl.model.s sVar2 = this.f12388c;
        sVar2.getClass();
        this.f12388c = new androidx.work.impl.model.s(string, sVar2.b, sVar2.f12655c, sVar2.f12656d, new g(sVar2.f12657e), new g(sVar2.f12658f), sVar2.f12659g, sVar2.f12660h, sVar2.f12661i, new e(sVar2.f12662j), sVar2.f12663k, sVar2.f12664l, sVar2.f12665m, sVar2.n, sVar2.o, sVar2.p, sVar2.q, sVar2.r, sVar2.s, sVar2.u, sVar2.v, sVar2.w, sVar2.x, 524288);
        return g0VarC;
    }

    public abstract g0 c();

    public abstract f0 d();

    public final f0 e(BackoffPolicy backoffPolicy, long j2, TimeUnit timeUnit) {
        backoffPolicy.getClass();
        timeUnit.getClass();
        this.f12387a = true;
        androidx.work.impl.model.s sVar = this.f12388c;
        sVar.f12664l = backoffPolicy;
        long millis = timeUnit.toMillis(j2);
        String str = androidx.work.impl.model.s.y;
        if (millis > 18000000) {
            r.e().h(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            r.e().h(str, "Backoff delay duration less than minimum value");
        }
        sVar.f12665m = kotlin.ranges.r.f(millis, 10000L, 18000000L);
        return d();
    }

    public final f0 f(long j2, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.f12388c.f12659g = timeUnit.toMillis(j2);
        if (Long.MAX_VALUE - System.currentTimeMillis() > this.f12388c.f12659g) {
            return d();
        }
        com.google.gson.internal.c.t("The given initial delay is too large and will cause an overflow!");
        return null;
    }
}
