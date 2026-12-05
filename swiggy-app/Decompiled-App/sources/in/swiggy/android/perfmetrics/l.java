package in.swiggy.android.perfmetrics;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f62135a;

    public l(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f62135a = bVar;
    }

    public final void a(String str, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.f62135a.c("similar_widget_load_trace", linkedHashMap);
    }
}
