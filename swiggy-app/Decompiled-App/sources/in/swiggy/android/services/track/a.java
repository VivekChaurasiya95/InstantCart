package in.swiggy.android.services.track;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f64433a;
    public final d0 b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, d0 d0Var) {
        aVar.getClass();
        this.f64433a = aVar;
        this.b = d0Var;
    }

    public final void a(String str, LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
        }
        n.w(this.b, null, null, new TrackM2InstrumentationReporterImpl$report$1(this, str, p0.l(linkedHashMap2, new Pair("observed_at_epoch_ms", String.valueOf(System.currentTimeMillis()))), null), 3);
    }
}
