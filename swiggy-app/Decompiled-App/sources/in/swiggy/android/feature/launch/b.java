package in.swiggy.android.feature.launch;

import in.swiggy.android.commons.utils.w;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49478a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f49480d;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f49478a = aVar;
        this.f49480d = System.currentTimeMillis();
    }

    public final void a(String str) {
        str.getClass();
        if (this.f49479c || !this.b) {
            return;
        }
        long j2 = this.f49480d;
        if (j2 == 0) {
            return;
        }
        this.f49479c = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        w.e("InteractivityTimeLogger", "aggregated_api_interactivity: business_line=" + str + " duration=" + jCurrentTimeMillis);
        ((in.swiggy.android.analytics.newrelic.b) this.f49478a.get()).e("aggregated_api_interactivity", jCurrentTimeMillis, p0.i(new Pair("is_preferred_bl", "true"), new Pair("path_taken", "aggregated"), new Pair("business_line", str)));
    }
}
