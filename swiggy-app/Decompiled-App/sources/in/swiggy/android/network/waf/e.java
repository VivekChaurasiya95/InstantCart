package in.swiggy.android.network.waf;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60302a;

    public e(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commoninterfaces.d dVar) {
        this.f60302a = bVar;
    }

    public final void a(String str, String str2, String str3) {
        str3.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("error", str2), new Pair("marker", str));
        if (str3.length() > 0) {
            linkedHashMapI.put(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, str3);
        }
        this.f60302a.a("aws_waf_sdk_error", linkedHashMapI);
    }
}
