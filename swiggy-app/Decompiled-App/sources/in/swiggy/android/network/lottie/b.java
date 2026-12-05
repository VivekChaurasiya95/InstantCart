package in.swiggy.android.network.lottie;

import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.w;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.airbnb.lottie.network.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.lottie.network.c f60277a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60278c;

    public b(com.airbnb.lottie.network.c cVar, in.swiggy.android.analytics.newrelic.b bVar, boolean z) {
        this.f60277a = cVar;
        this.b = bVar;
        this.f60278c = z;
    }

    @Override // com.airbnb.lottie.network.c
    public final com.airbnb.lottie.network.b a(String str) throws Exception {
        in.swiggy.android.analytics.newrelic.b bVar = this.b;
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (StringsKt.T(str)) {
                return new a();
            }
            com.airbnb.lottie.network.b bVarA = this.f60277a.a(str);
            bVarA.getClass();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (this.f60278c) {
                bVar.a("lottie_fetch", p0.g(new Pair(PaymentConstants.URL, str), new Pair("duration", Long.valueOf(jCurrentTimeMillis2))));
            }
            return bVarA;
        } catch (Exception e2) {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            w.l(b.class.getSimpleName(), e2);
            bVar.a("lottie_fetch_error", p0.g(new Pair(PaymentConstants.URL, str), new Pair("duration", Long.valueOf(jCurrentTimeMillis3)), new Pair("error_message", String.valueOf(e2.getMessage()))));
            throw e2;
        }
    }
}
