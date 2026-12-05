package in.swiggy.android.feature.launch;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f49475a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49477d;

    public a(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f49475a = bVar;
        this.b = System.currentTimeMillis();
    }

    public final void a(String str) {
        HashMap mapP = androidx.compose.ui.unit.a.p("aggr_type", str);
        mapP.put("aggr_time", Long.valueOf(System.currentTimeMillis() - this.b));
        mapP.put("experiment_enabled", Boolean.FALSE);
        this.f49475a.a("aggregated_launch_time", mapP);
    }

    public final void b() {
        if (this.f49476c) {
            return;
        }
        a("food_rating");
        this.f49476c = true;
    }

    public final void c() {
        a("home_api_completion");
    }
}
