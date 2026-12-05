package in.swiggy.android.network.dns;

import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.tejas.dns.e;
import in.swiggy.android.tejas.dns.f;
import in.swiggy.android.tejas.dns.m;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60207a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.tejas.network.retrofit.utils.d dVar) {
        super(dVar);
        bVar.getClass();
        dVar.getClass();
        this.f60207a = bVar;
    }

    @Override // in.swiggy.android.tejas.dns.m
    public final void b(f fVar) {
        fVar.getClass();
        HashMap map = new HashMap();
        if (fVar instanceof in.swiggy.android.tejas.dns.d) {
            map.put(LoggingConstants.THREE_DS_EVENT, "DNSError");
            in.swiggy.android.tejas.dns.d dVar = (in.swiggy.android.tejas.dns.d) fVar;
            map.put("message", dVar.a());
            map.put("stage", Integer.valueOf(dVar.b()));
            map.put("by_timeout", Boolean.valueOf(dVar.c()));
        } else if (fVar instanceof e) {
            map.put(LoggingConstants.THREE_DS_EVENT, "DNSResolved");
            e eVar = (e) fVar;
            map.put("server", eVar.d());
            map.put("code", Integer.valueOf(eVar.a()));
            map.put("host", eVar.b());
            map.put("tries", Integer.valueOf(eVar.c()));
            map.put("stage", Integer.valueOf(eVar.e()));
            map.put("by_timeout", Boolean.valueOf(eVar.f()));
        } else {
            if (!fVar.equals(f.a.INSTANCE)) {
                p.j();
                return;
            }
            map.put(LoggingConstants.THREE_DS_EVENT, "SystemTimeoutException");
        }
        this.f60207a.a("parallel_dns_resolution_v4", map);
    }
}
