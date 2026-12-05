package in.swiggy.android.network;

import android.content.SharedPreferences;
import androidx.transition.h;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.network.retrofit.utils.d;
import in.swiggy.android.tejas.network.retrofit.utils.g;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.tejas.network.retrofit.utils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f60194a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f60195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f60196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f60197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f60198f;

    public c(SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, d dVar) {
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        this.f60194a = sharedPreferences;
        this.b = bVar;
        this.f60195c = dVar;
    }

    public final long a(String str, String str2) {
        Long lS0;
        String string = this.f60194a.getString(str, str2);
        Long lS1 = StringsKt.s0(10, str2);
        return (string == null || (lS0 = StringsKt.s0(10, string)) == null) ? lS1 != null ? lS1.longValue() : 5000L : lS0.longValue();
    }

    public final void b(g gVar) {
        boolean zT;
        long jA;
        long jA2;
        gVar.getClass();
        Boolean bool = this.f60196d;
        if (bool != null) {
            zT = bool.booleanValue();
        } else {
            SharedPreferences sharedPreferences = this.f60194a;
            sharedPreferences.getClass();
            zT = v.t(sharedPreferences, "request_event_tracking_enabled", "true");
            this.f60196d = Boolean.valueOf(zT);
        }
        in.swiggy.android.analytics.newrelic.b bVar = this.b;
        if (zT) {
            long jZ = gVar.z();
            Long l2 = this.f60198f;
            if (l2 != null) {
                jA = l2.longValue();
            } else if (this.f60195c.s()) {
                jA = 0;
            } else {
                jA = a("log_request_metadata_threshold", "2000");
                this.f60198f = Long.valueOf(jA);
            }
            if (jZ > jA) {
                String strM = h.M(gVar.A());
                if (strM == null) {
                    strM = "";
                }
                LinkedHashMap linkedHashMapI = p0.i(new Pair("call_sequence", Long.valueOf(gVar.c())), new Pair(PaymentConstants.URL, gVar.A()), new Pair(PaymentConstants.Event.SCREEN, strM), new Pair("status_code", gVar.x()), new Pair("start_timestamp", Long.valueOf(gVar.w())), new Pair("end_timestamp", Long.valueOf(gVar.k())), new Pair("total_duration", Long.valueOf(gVar.z())), new Pair("dns_duration", Long.valueOf(gVar.j())), new Pair("tls_duration", Long.valueOf(gVar.y())), new Pair("connect_duration", Long.valueOf(gVar.d())), new Pair("connection_duration", Long.valueOf(gVar.f())), new Pair("connect_failed_count", Integer.valueOf(gVar.e())), new Pair("request_failed_count", Integer.valueOf(gVar.s())), new Pair("response_failed_count", Integer.valueOf(gVar.v())), new Pair("header_kong_upstream_latency", gVar.p()), new Pair("header_kong_proxy_latency", gVar.o()), new Pair("header_amazon_trace_id", gVar.n()), new Pair("request_header_content_encoding", gVar.r()), new Pair("response_header_content_encoding", gVar.u()), new Pair("protocol", gVar.q()), new Pair("bytes_received", Long.valueOf(gVar.a())), new Pair("bytes_sent", Long.valueOf(gVar.b())), new Pair("dispatcher_queue_duration", Long.valueOf(gVar.g())), new Pair("dispatcher_queue_size_at_start", Integer.valueOf(gVar.i())), new Pair("dispatcher_queue_size_at_end", Integer.valueOf(gVar.h())));
                long jZ2 = gVar.z();
                Long l3 = this.f60197e;
                if (l3 != null) {
                    jA2 = l3.longValue();
                } else {
                    jA2 = a("log_request_event_threshold", "5000");
                    this.f60197e = Long.valueOf(jA2);
                }
                if (jZ2 > jA2) {
                    linkedHashMapI.put("call_events", gVar.l());
                }
                bVar.a("request_perf", linkedHashMapI);
            }
        }
        if (gVar.m().length() > 0) {
            b.a(gVar, bVar);
        }
    }
}
