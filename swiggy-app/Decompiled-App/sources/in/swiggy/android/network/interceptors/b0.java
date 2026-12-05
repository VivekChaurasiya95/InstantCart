package in.swiggy.android.network.interceptors;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.Message;
import com.swiggy.gandalf.widgets.v2.AggregatedResponse;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.MetaResponse;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import com.swiggy.sf.foundation.gateway.v1.Food;
import com.swiggy.sf.foundation.gateway.v1.LaunchResponse;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.repositories.saveablecontexts.EncodedLocationContextData;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60214a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.b f60215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.address.a f60216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f60217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f60218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f60219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.feature.loyalty.a f60221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.l f60223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f60224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f60225m;
    public final Lazy n;

    public b0(Context context, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.feature.logout.b bVar, in.swiggy.android.repositories.address.a aVar2, in.swiggy.koordinates.compass.core.b bVar2, IFeatureFlags iFeatureFlags, dagger.a aVar3, in.swiggy.android.analytics.newrelic.b bVar3, in.swiggy.android.feature.loyalty.a aVar4, in.swiggy.android.commons.utils.a aVar5, in.swiggy.android.commoninterfaces.l lVar, dagger.a aVar6) {
        context.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        aVar3.getClass();
        bVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        lVar.getClass();
        aVar6.getClass();
        this.f60214a = context;
        this.b = aVar;
        this.f60215c = bVar;
        this.f60216d = aVar2;
        this.f60217e = bVar2;
        this.f60218f = iFeatureFlags;
        this.f60219g = aVar3;
        this.f60220h = bVar3;
        this.f60221i = aVar4;
        this.f60222j = aVar5;
        this.f60223k = lVar;
        this.f60224l = aVar6;
        final int i2 = 0;
        this.f60225m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.a0
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SharedPreferences sharedPreferences;
                int i3 = i2;
                boolean zT = false;
                b0 b0Var = this.b;
                switch (i3) {
                    case 0:
                        String value = b0Var.f60218f.getValue("enable_sid_fix");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) b0Var.f60222j;
                        if (dVar.f() && (sharedPreferences = dVar.f41468c) != null) {
                            zT = v.t(sharedPreferences, "geekstats_tid_sid_invalid_check_disabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        }
                        return Boolean.valueOf(zT);
                }
            }
        });
        final int i3 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.a0
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SharedPreferences sharedPreferences;
                int i4 = i3;
                boolean zT = false;
                b0 b0Var = this.b;
                switch (i4) {
                    case 0:
                        String value = b0Var.f60218f.getValue("enable_sid_fix");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) b0Var.f60222j;
                        if (dVar.f() && (sharedPreferences = dVar.f41468c) != null) {
                            zT = v.t(sharedPreferences, "geekstats_tid_sid_invalid_check_disabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        }
                        return Boolean.valueOf(zT);
                }
            }
        });
    }

    public final AggregatedResponse a(String str, okio.f fVar) {
        Boolean boolValueOf;
        if (str != null) {
            try {
                boolValueOf = Boolean.valueOf(StringsKt.K(str, "application/json", false));
            } catch (Exception unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return Intrinsics.e(boolValueOf, Boolean.TRUE) ? (AggregatedResponse) GsonInstrumentation.fromJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.f60224l.get())).a(), fVar.clone().I(), AggregatedResponse.class) : AggregatedResponse.ADAPTER.decode(fVar);
    }

    public final EvaluatePageResponse b(String str, okio.f fVar) {
        Boolean boolValueOf;
        if (str != null) {
            try {
                boolValueOf = Boolean.valueOf(StringsKt.K(str, "application/json", false));
            } catch (Exception unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return Intrinsics.e(boolValueOf, Boolean.TRUE) ? (EvaluatePageResponse) GsonInstrumentation.fromJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.f60224l.get())).a(), fVar.clone().I(), EvaluatePageResponse.class) : EvaluatePageResponse.ADAPTER.decode(fVar);
    }

    public final Response c(String str, okio.f fVar) {
        Boolean boolValueOf;
        if (str != null) {
            try {
                boolValueOf = Boolean.valueOf(StringsKt.K(str, "application/json", false));
            } catch (Exception unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return Intrinsics.e(boolValueOf, Boolean.TRUE) ? (Response) GsonInstrumentation.fromJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.f60224l.get())).a(), fVar.clone().I(), Response.class) : Response.ADAPTER.decode(fVar);
    }

    public final LaunchResponse d(String str, okio.f fVar) {
        Boolean boolValueOf;
        if (str != null) {
            try {
                boolValueOf = Boolean.valueOf(StringsKt.K(str, "application/json", false));
            } catch (Exception unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return Intrinsics.e(boolValueOf, Boolean.TRUE) ? (LaunchResponse) GsonInstrumentation.fromJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.f60224l.get())).a(), fVar.clone().I(), LaunchResponse.class) : LaunchResponse.ADAPTER.decode(fVar);
    }

    public final boolean e(Message message) {
        boolean z = message instanceof AggregatedResponse;
        Lazy lazy = this.f60225m;
        if (z) {
            MetaResponse meta_fields = ((AggregatedResponse) message).getMeta_fields();
            return com.google.android.play.core.appupdate.b.t0(meta_fields != null ? meta_fields.getTid() : null) && ((Boolean) lazy.getF87262a()).booleanValue();
        }
        if (message instanceof Response) {
            return com.google.android.play.core.appupdate.b.t0(((Response) message).getTid()) && ((Boolean) lazy.getF87262a()).booleanValue();
        }
        return (message instanceof EvaluatePageResponse) && com.google.android.play.core.appupdate.b.t0(((EvaluatePageResponse) message).getTid()) && ((Boolean) lazy.getF87262a()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public final boolean f(Message message, okhttp3.Response response) {
        String tid;
        boolean z;
        String strHeader$default = okhttp3.Response.header$default(response, "tid", null, 2, null);
        if (strHeader$default == null) {
            strHeader$default = "";
        }
        boolean z2 = com.google.android.play.core.appupdate.b.t0(strHeader$default) || !in.swiggy.android.utils.k.c(strHeader$default);
        if (message instanceof Response) {
            Response response2 = (Response) message;
            if (com.google.android.play.core.appupdate.b.t0(response2.getTid()) || !in.swiggy.android.utils.k.c(response2.getTid())) {
                z = true;
            } else {
                z = false;
            }
        } else if (message instanceof EvaluatePageResponse) {
            EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) message;
            if (com.google.android.play.core.appupdate.b.t0(evaluatePageResponse.getTid()) || !in.swiggy.android.utils.k.c(evaluatePageResponse.getTid())) {
                z = true;
            } else {
                z = false;
            }
        } else if (message instanceof LaunchResponse) {
            LaunchResponse launchResponse = (LaunchResponse) message;
            Food food = launchResponse.getFood();
            String tid2 = food != null ? food.getTid() : null;
            if (tid2 == null) {
                tid2 = "";
            }
            if (!com.google.android.play.core.appupdate.b.t0(tid2)) {
                Food food2 = launchResponse.getFood();
                tid = food2 != null ? food2.getTid() : null;
                if (in.swiggy.android.utils.k.c(tid != null ? tid : "")) {
                    z = false;
                }
            }
            z = true;
        } else {
            if (message instanceof AggregatedResponse) {
                AggregatedResponse aggregatedResponse = (AggregatedResponse) message;
                MetaResponse meta_fields = aggregatedResponse.getMeta_fields();
                if (!com.google.android.play.core.appupdate.b.t0(meta_fields != null ? meta_fields.getTid() : null)) {
                    MetaResponse meta_fields2 = aggregatedResponse.getMeta_fields();
                    tid = meta_fields2 != null ? meta_fields2.getTid() : null;
                    if (!in.swiggy.android.utils.k.c(tid != null ? tid : "")) {
                    }
                }
                z = true;
            }
            z = false;
        }
        return z2 && z && ((Boolean) this.f60225m.getF87262a()).booleanValue();
    }

    public final void g(String str, String str2, String str3, String str4, String str5, String str6, String str7, FailureResponse failureResponse, boolean z) throws SwiggyExpiredTokenException {
        String strA;
        this.f60215c.c(failureResponse != null ? Integer.valueOf(failureResponse.getError_code()) : null, str7);
        String str8 = (StringsKt.T(str) || z) ? null : str;
        if (str8 != null) {
            v.y(StringsKt.u0(str8).toString(), str7, this.b);
        }
        String str9 = (StringsKt.T(str2) || z) ? null : str2;
        if (str9 != null) {
            v.x(StringsKt.u0(str9).toString(), str7, this.b);
        }
        String str10 = !StringsKt.T(str3) ? str3 : null;
        if (str10 != null) {
            ((in.swiggy.android.repositories.saveablecontexts.f) this.b).f0(StringsKt.u0(str10).toString());
        }
        String str11 = !StringsKt.T(str4) ? str4 : null;
        if (str11 != null) {
            ((in.swiggy.android.repositories.saveablecontexts.f) this.b).h0(StringsKt.u0(str11).toString());
        }
        String str12 = !StringsKt.T(str5) ? str5 : null;
        if (str12 != null && com.facebook.appevents.j.O(this.f60218f.getValue("location_context_caching_enabled"), false)) {
            in.swiggy.android.repositories.address.a aVar = this.f60216d;
            in.swiggy.koordinates.compass.core.b bVar = this.f60217e;
            aVar.getClass();
            bVar.getClass();
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar;
            if (((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
                in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).b;
                in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
                if (lVar != null && (strA = lVar.a()) != null) {
                    double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a;
                    double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b;
                    if (str12.length() != 0) {
                        synchronized (aVar.f62735i) {
                            try {
                                HashMap mapC = aVar.f62736j;
                                if (mapC == null) {
                                    mapC = aVar.c();
                                }
                                EncodedLocationContextData encodedLocationContextData = (EncodedLocationContextData) mapC.get(strA);
                                String b = encodedLocationContextData != null ? encodedLocationContextData.getB() : null;
                                if (mapC.isEmpty() || !mapC.containsKey(strA) || (b != null && !b.equals(str12))) {
                                    mapC.put(strA, new EncodedLocationContextData(System.currentTimeMillis(), str12, d2, d3));
                                    aVar.h();
                                    HashMap map = new HashMap(5);
                                    map.put(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, strA);
                                    map.put("location_context", str12);
                                    map.put(PaymentConstants.URL, str7);
                                    NewRelic.recordCustomEvent("location_context", "location_context_changed", map);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
        }
        String str13 = !StringsKt.T(str6) ? str6 : null;
        if (str13 == null || !com.facebook.appevents.j.O(this.f60218f.getValue("android_loyalty_caching_enabled"), false)) {
            return;
        }
        in.swiggy.android.feature.loyalty.a aVar2 = this.f60221i;
        aVar2.getClass();
        if (aVar2.c(str13)) {
            HashMap map2 = new HashMap(5);
            map2.put("loyalty_context", str13);
            map2.put(PaymentConstants.URL, str7);
            NewRelic.recordCustomEvent("loyalty_context_cache", "loyalty_context_changed", map2);
        }
    }

    public final void h(Message message, String str, Request request, okhttp3.Response response) throws SwiggyExpiredTokenException {
        boolean z = message instanceof Response;
        dagger.a aVar = this.f60219g;
        if (z) {
            Response response2 = (Response) message;
            if (in.swiggy.android.utils.k.c(response2.getTid()) && in.swiggy.android.utils.k.c(response2.getSid())) {
                g(response2.getTid(), response2.getSid(), response2.getJid(), response2.getFirst_psegment_id(), response2.getEncoded_location_ctx(), response2.getEncoded_loyalty_ctx(), str, response2.getFailure(), ((in.swiggy.android.network.a) aVar.get()).a(request));
                return;
            }
            return;
        }
        if (message instanceof EvaluatePageResponse) {
            EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) message;
            if (in.swiggy.android.utils.k.c(evaluatePageResponse.getTid()) && in.swiggy.android.utils.k.c(evaluatePageResponse.getSid())) {
                String strHeader = response.header("encoded-loyalty-context", "");
                g(evaluatePageResponse.getTid(), evaluatePageResponse.getSid(), evaluatePageResponse.getJid(), "", "", strHeader == null ? "" : strHeader, str, evaluatePageResponse.getFailure(), ((in.swiggy.android.network.a) aVar.get()).a(request));
                return;
            }
            return;
        }
        if (message instanceof AggregatedResponse) {
            AggregatedResponse aggregatedResponse = (AggregatedResponse) message;
            MetaResponse meta_fields = aggregatedResponse.getMeta_fields();
            String tid = meta_fields != null ? meta_fields.getTid() : null;
            if (tid == null) {
                tid = "";
            }
            if (in.swiggy.android.utils.k.c(tid)) {
                MetaResponse meta_fields2 = aggregatedResponse.getMeta_fields();
                String sid = meta_fields2 != null ? meta_fields2.getSid() : null;
                if (sid == null) {
                    sid = "";
                }
                if (in.swiggy.android.utils.k.c(sid)) {
                    MetaResponse meta_fields3 = aggregatedResponse.getMeta_fields();
                    String tid2 = meta_fields3 != null ? meta_fields3.getTid() : null;
                    if (tid2 == null) {
                        tid2 = "";
                    }
                    MetaResponse meta_fields4 = aggregatedResponse.getMeta_fields();
                    String sid2 = meta_fields4 != null ? meta_fields4.getSid() : null;
                    if (sid2 == null) {
                        sid2 = "";
                    }
                    MetaResponse meta_fields5 = aggregatedResponse.getMeta_fields();
                    String jid = meta_fields5 != null ? meta_fields5.getJid() : null;
                    if (jid == null) {
                        jid = "";
                    }
                    MetaResponse meta_fields6 = aggregatedResponse.getMeta_fields();
                    String first_psegment_id = meta_fields6 != null ? meta_fields6.getFirst_psegment_id() : null;
                    if (first_psegment_id == null) {
                        first_psegment_id = "";
                    }
                    MetaResponse meta_fields7 = aggregatedResponse.getMeta_fields();
                    String encoded_location_ctx = meta_fields7 != null ? meta_fields7.getEncoded_location_ctx() : null;
                    if (encoded_location_ctx == null) {
                        encoded_location_ctx = "";
                    }
                    MetaResponse meta_fields8 = aggregatedResponse.getMeta_fields();
                    String encoded_loyalty_ctx = meta_fields8 != null ? meta_fields8.getEncoded_loyalty_ctx() : null;
                    g(tid2, sid2, jid, first_psegment_id, encoded_location_ctx, encoded_loyalty_ctx != null ? encoded_loyalty_ctx : "", str, null, ((in.swiggy.android.network.a) aVar.get()).a(request));
                }
            }
        }
    }

    public final void i(Message message, String str, Request request, okhttp3.Response response) throws SwiggyExpiredTokenException {
        boolean z = message instanceof Response;
        in.swiggy.android.analytics.newrelic.b bVar = this.f60220h;
        dagger.a aVar = this.f60219g;
        if (z) {
            Response response2 = (Response) message;
            g(in.swiggy.android.utils.k.n(response2.getTid(), response, str, bVar), in.swiggy.android.utils.k.m(response2.getSid(), response, str, bVar), response2.getJid(), response2.getFirst_psegment_id(), response2.getEncoded_location_ctx(), response2.getEncoded_loyalty_ctx(), str, response2.getFailure(), ((in.swiggy.android.network.a) aVar.get()).a(request));
            return;
        }
        if (message instanceof EvaluatePageResponse) {
            EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) message;
            String str2 = response.getHeaders().get("jid");
            if (str2 == null) {
                str2 = "";
            }
            String strHeader = response.header("encoded-loyalty-context", "");
            if (strHeader == null) {
                strHeader = "";
            }
            g(in.swiggy.android.utils.k.n(evaluatePageResponse.getTid(), response, str, bVar), in.swiggy.android.utils.k.m(evaluatePageResponse.getSid(), response, str, bVar), str2, "", "", strHeader, str, evaluatePageResponse.getFailure(), ((in.swiggy.android.network.a) aVar.get()).a(request));
            return;
        }
        String encoded_loyalty_ctx = null;
        if (message instanceof LaunchResponse) {
            LaunchResponse launchResponse = (LaunchResponse) message;
            Food food = launchResponse.getFood();
            String tid = food != null ? food.getTid() : null;
            if (tid == null) {
                tid = "";
            }
            String strN = in.swiggy.android.utils.k.n(tid, response, str, bVar);
            Food food2 = launchResponse.getFood();
            String sid = food2 != null ? food2.getSid() : null;
            String strM = in.swiggy.android.utils.k.m(sid != null ? sid : "", response, str, bVar);
            int status_code = launchResponse.getStatus_code();
            boolean zA = ((in.swiggy.android.network.a) aVar.get()).a(request);
            this.f60215c.c(Integer.valueOf(status_code), str);
            if (StringsKt.T(strN) || zA) {
                strN = null;
            }
            in.swiggy.android.repositories.interfaces.a aVar2 = this.b;
            if (strN != null) {
                v.y(StringsKt.u0(strN).toString(), str, aVar2);
            }
            if (!StringsKt.T(strM) && !zA) {
                encoded_loyalty_ctx = strM;
            }
            if (encoded_loyalty_ctx != null) {
                v.x(StringsKt.u0(encoded_loyalty_ctx).toString(), str, aVar2);
                return;
            }
            return;
        }
        if (message instanceof AggregatedResponse) {
            AggregatedResponse aggregatedResponse = (AggregatedResponse) message;
            MetaResponse meta_fields = aggregatedResponse.getMeta_fields();
            String tid2 = meta_fields != null ? meta_fields.getTid() : null;
            if (tid2 == null) {
                tid2 = "";
            }
            MetaResponse meta_fields2 = aggregatedResponse.getMeta_fields();
            String sid2 = meta_fields2 != null ? meta_fields2.getSid() : null;
            if (sid2 == null) {
                sid2 = "";
            }
            MetaResponse meta_fields3 = aggregatedResponse.getMeta_fields();
            String jid = meta_fields3 != null ? meta_fields3.getJid() : null;
            if (jid == null) {
                jid = "";
            }
            MetaResponse meta_fields4 = aggregatedResponse.getMeta_fields();
            String first_psegment_id = meta_fields4 != null ? meta_fields4.getFirst_psegment_id() : null;
            if (first_psegment_id == null) {
                first_psegment_id = "";
            }
            MetaResponse meta_fields5 = aggregatedResponse.getMeta_fields();
            String encoded_location_ctx = meta_fields5 != null ? meta_fields5.getEncoded_location_ctx() : null;
            if (encoded_location_ctx == null) {
                encoded_location_ctx = "";
            }
            MetaResponse meta_fields6 = aggregatedResponse.getMeta_fields();
            encoded_loyalty_ctx = meta_fields6 != null ? meta_fields6.getEncoded_loyalty_ctx() : null;
            g(tid2, sid2, jid, first_psegment_id, encoded_location_ctx, encoded_loyalty_ctx != null ? encoded_loyalty_ctx : "", str, null, ((in.swiggy.android.network.a) aVar.get()).a(request));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1 A[Catch: Exception -> 0x0071, TryCatch #3 {Exception -> 0x0071, blocks: (B:14:0x004e, B:16:0x0060, B:18:0x006d, B:25:0x0077, B:26:0x007a, B:27:0x007b, B:29:0x008b, B:31:0x009c, B:39:0x00c3, B:42:0x00d2, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:56:0x0110, B:58:0x0114, B:60:0x0123, B:62:0x0127, B:64:0x012b, B:66:0x012f, B:68:0x0135, B:70:0x014e, B:32:0x00a1, B:34:0x00ab, B:35:0x00b0, B:37:0x00ba, B:38:0x00bf, B:17:0x0065, B:23:0x0075), top: B:83:0x004e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab A[Catch: Exception -> 0x0071, TryCatch #3 {Exception -> 0x0071, blocks: (B:14:0x004e, B:16:0x0060, B:18:0x006d, B:25:0x0077, B:26:0x007a, B:27:0x007b, B:29:0x008b, B:31:0x009c, B:39:0x00c3, B:42:0x00d2, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:56:0x0110, B:58:0x0114, B:60:0x0123, B:62:0x0127, B:64:0x012b, B:66:0x012f, B:68:0x0135, B:70:0x014e, B:32:0x00a1, B:34:0x00ab, B:35:0x00b0, B:37:0x00ba, B:38:0x00bf, B:17:0x0065, B:23:0x0075), top: B:83:0x004e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[Catch: Exception -> 0x0071, TryCatch #3 {Exception -> 0x0071, blocks: (B:14:0x004e, B:16:0x0060, B:18:0x006d, B:25:0x0077, B:26:0x007a, B:27:0x007b, B:29:0x008b, B:31:0x009c, B:39:0x00c3, B:42:0x00d2, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:56:0x0110, B:58:0x0114, B:60:0x0123, B:62:0x0127, B:64:0x012b, B:66:0x012f, B:68:0x0135, B:70:0x014e, B:32:0x00a1, B:34:0x00ab, B:35:0x00b0, B:37:0x00ba, B:38:0x00bf, B:17:0x0065, B:23:0x0075), top: B:83:0x004e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[Catch: Exception -> 0x0071, TryCatch #3 {Exception -> 0x0071, blocks: (B:14:0x004e, B:16:0x0060, B:18:0x006d, B:25:0x0077, B:26:0x007a, B:27:0x007b, B:29:0x008b, B:31:0x009c, B:39:0x00c3, B:42:0x00d2, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:56:0x0110, B:58:0x0114, B:60:0x0123, B:62:0x0127, B:64:0x012b, B:66:0x012f, B:68:0x0135, B:70:0x014e, B:32:0x00a1, B:34:0x00ab, B:35:0x00b0, B:37:0x00ba, B:38:0x00bf, B:17:0x0065, B:23:0x0075), top: B:83:0x004e, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf A[Catch: Exception -> 0x0071, TryCatch #3 {Exception -> 0x0071, blocks: (B:14:0x004e, B:16:0x0060, B:18:0x006d, B:25:0x0077, B:26:0x007a, B:27:0x007b, B:29:0x008b, B:31:0x009c, B:39:0x00c3, B:42:0x00d2, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:56:0x0110, B:58:0x0114, B:60:0x0123, B:62:0x0127, B:64:0x012b, B:66:0x012f, B:68:0x0135, B:70:0x014e, B:32:0x00a1, B:34:0x00ab, B:35:0x00b0, B:37:0x00ba, B:38:0x00bf, B:17:0x0065, B:23:0x0075), top: B:83:0x004e, inners: #0, #1 }] */
    @Override // okhttp3.Interceptor
    public final okhttp3.Response intercept(Interceptor.Chain chain) throws IOException {
        ResponseBody body;
        Message messageC;
        IFeatureFlags iFeatureFlags = this.f60218f;
        chain.getClass();
        Request request = chain.request();
        String url = request.getUrl().getUrl();
        try {
            okhttp3.Response responseProceed = chain.proceed(request);
            if (!in.swiggy.android.tejas.network.utils.i.q(request, in.swiggy.android.tejas.network.utils.k.class, in.swiggy.android.tejas.network.utils.l.class, in.swiggy.android.tejas.network.utils.a.class) || (body = responseProceed.getBody()) == null || body.getContentLength() == 0) {
                return responseProceed;
            }
            BufferedSource bodySource = body.getBodySource();
            bodySource.request(Long.MAX_VALUE);
            okio.f fVarClone = bodySource.c().clone();
            try {
                if ("gzip".equalsIgnoreCase(responseProceed.getHeaders().get("Content-Encoding"))) {
                    okio.u uVar = new okio.u(fVarClone);
                    try {
                        fVarClone = new okio.f();
                        fVarClone.T(uVar);
                        uVar.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(uVar, th);
                            throw th2;
                        }
                    }
                }
                String str = responseProceed.getHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
                if (in.swiggy.android.utils.k.i(iFeatureFlags)) {
                    ((in.swiggy.android.feature.web.a) this.f60223k).f50656c.getClass();
                    if ("https://disc.swiggy.com/api/v2/launch".equals(url)) {
                        messageC = d(str, fVarClone);
                    } else if (in.swiggy.android.tejas.network.utils.i.q(request, in.swiggy.android.tejas.network.utils.a.class)) {
                        messageC = b(str, fVarClone);
                    } else if (StringsKt.K(url, "unified-entity", false)) {
                        messageC = a(str, fVarClone);
                    } else {
                        messageC = c(str, fVarClone);
                    }
                } else if (in.swiggy.android.tejas.network.utils.i.q(request, in.swiggy.android.tejas.network.utils.a.class)) {
                    messageC = b(str, fVarClone);
                } else if (StringsKt.K(url, "unified-entity", false)) {
                    messageC = a(str, fVarClone);
                } else {
                    messageC = c(str, fVarClone);
                }
                boolean zI = in.swiggy.android.utils.k.i(iFeatureFlags);
                in.swiggy.android.analytics.newrelic.b bVar = this.f60220h;
                Lazy lazy = this.n;
                if (!zI) {
                    Boolean bool = (Boolean) lazy.getF87262a();
                    bool.getClass();
                    if (com.facebook.appevents.j.C(bool) && (((messageC instanceof Response) || (messageC instanceof EvaluatePageResponse) || (messageC instanceof AggregatedResponse)) && e(messageC))) {
                        bVar.a("invalid_tid_sid", o0.b(new Pair(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, responseProceed.getRequest().getUrl().encodedPath())));
                        return responseProceed;
                    }
                    h(messageC, url, request, responseProceed);
                    return responseProceed;
                }
                Boolean bool2 = (Boolean) lazy.getF87262a();
                bool2.getClass();
                if (com.facebook.appevents.j.C(bool2) && (((messageC instanceof Response) || (messageC instanceof EvaluatePageResponse) || (messageC instanceof LaunchResponse) || (messageC instanceof AggregatedResponse)) && f(messageC, responseProceed))) {
                    bVar.a("invalid_tid_sid", o0.b(new Pair(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, responseProceed.getRequest().getUrl().encodedPath())));
                    return responseProceed;
                }
                i(messageC, url, request, responseProceed);
                return responseProceed;
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("UserDetailsInterceptor", e2);
                in.swiggy.android.tejas.network.utils.i.c(url, e2, this.f60214a);
                return responseProceed;
            }
        } catch (IOException e3) {
            in.swiggy.android.commons.utils.w.l("UserDetailsInterceptor", e3);
            throw e3;
        }
    }
}
