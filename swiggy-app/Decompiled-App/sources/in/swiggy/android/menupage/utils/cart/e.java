package in.swiggy.android.menupage.utils.cart;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.repositories.cart.interfaces.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f56748a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f56749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.grouporder.a f56750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f56751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IMroCartService f56752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f56753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f56754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ICartService f56755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f56756j;

    public e(m mVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.grouporder.a aVar2, IFeatureFlags iFeatureFlags, IMroCartService iMroCartService) {
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        iMroCartService.getClass();
        this.f56748a = mVar;
        this.b = sharedPreferences;
        this.f56749c = aVar;
        this.f56750d = aVar2;
        this.f56751e = iFeatureFlags;
        this.f56752f = iMroCartService;
        this.f56753g = kotlinx.coroutines.flow.k.b(0, 1, null, 4);
        this.f56756j = s.a(new in.swiggy.android.analytics.newrelic.h(22));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final boolean a(String str) {
        boolean z;
        boolean zContains;
        if ((str == null || !this.f56752f.isMroCartSession(str)) && !com.facebook.appevents.f.b && ((in.swiggy.android.repositories.saveablecontexts.f) this.f56749c).T() && !this.f56750d.b.b) {
            IFeatureFlags iFeatureFlags = this.f56751e;
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_cart_prefetch_menu"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                String value = iFeatureFlags.getValue("android_cart_prefetch_config");
                if (value == null) {
                    value = "{\"enabled\":\"false\",\"cache_ttl_ms\":\"10000\",\"debounce_ms\":\"300\",\"network_gating_enabled\":\"false\",\"network_gating_speed\":[]}";
                }
                f fVarA = d.a(this, value);
                if (fVarA.e()) {
                    if (fVarA.c()) {
                        in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                        PerformanceLevel performanceLevelB = in.swiggy.android.perfkit.perfprofiling.a.b(4);
                        if (performanceLevelB == PerformanceLevel.UNKNOWN) {
                            zContains = true;
                        } else {
                            zContains = fVarA.d().contains(performanceLevelB.name());
                        }
                    } else {
                        zContains = true;
                    }
                    if (zContains) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final void b() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.remove("cart_prefetch_cache");
        editorEdit.commit();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final String c(String str) throws JSONException {
        Object jSONObject;
        if (!a(null)) {
            return null;
        }
        c cVarG = g();
        String strB = cVarG != null ? cVarG.b() : null;
        String strA = cVarG != null ? cVarG.a() : null;
        if (strA == null) {
            strA = "";
        }
        String value = this.f56751e.getValue("android_cart_prefetch_config");
        if (value == null) {
            value = "{\"enabled\":\"false\",\"cache_ttl_ms\":\"10000\",\"debounce_ms\":\"300\",\"network_gating_enabled\":\"false\",\"network_gating_speed\":[]}";
        }
        String strValueOf = String.valueOf(d.a(this, value).a());
        JSONObject jSONObjectP = com.appsflyer.internal.k.p("last_updated_timestamp", strA);
        if (strB == null || StringsKt.T(strB)) {
            jSONObject = JSONObject.NULL;
        } else {
            try {
                jSONObject = new JSONObject(strB);
            } catch (Exception unused) {
                jSONObject = JSONObject.NULL;
            }
        }
        jSONObjectP.put("response", jSONObject);
        jSONObjectP.put("cached_ttl", strValueOf);
        return JSONObjectInstrumentation.toString(jSONObjectP);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final void d(String str, String str2, String str3) {
        if (str == null && (str2 == null || StringsKt.T(str2))) {
            return;
        }
        c cVarG = g();
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                if (cVarG != null) {
                    str2 = cVarG.b();
                } else {
                    str2 = null;
                }
            }
        } else if (cVarG != null) {
            str2 = cVarG.b();
        } else {
            str2 = null;
        }
        if (str == null) {
            str = cVarG != null ? cVarG.a() : null;
        }
        String strD = this.f56756j.d(c.Companion.serializer(), new c(str2, str));
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString("cart_prefetch_cache", strD);
        editorEdit.commit();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final boolean e(Bundle bundle) {
        String string;
        return Intrinsics.e((bundle == null || (string = bundle.getString("cartSource")) == null) ? null : o6.o(string), "menu");
    }

    public final void f(d0 d0Var) {
        d0Var.getClass();
        if (a(null) || !this.f56754h) {
            this.f56754h = true;
            String value = this.f56751e.getValue("android_cart_prefetch_config");
            if (value == null) {
                value = "{\"enabled\":\"false\",\"cache_ttl_ms\":\"10000\",\"debounce_ms\":\"300\",\"network_gating_enabled\":\"false\",\"network_gating_speed\":[]}";
            }
            kotlinx.coroutines.flow.i.o(new n(new q(kotlinx.coroutines.flow.i.v(kotlinx.coroutines.flow.i.i(kotlinx.coroutines.flow.m.d(this.f56753g, d.a(this, value).b())), new CartPrefetchService$initPrefetchFlow$$inlined$flatMapLatest$1(this, null)), new CartPrefetchService$initPrefetchFlow$2(this, null), 3), new CartPrefetchService$initPrefetchFlow$3(), 1), d0Var);
        }
    }

    public final c g() {
        Object failure;
        String string = this.b.getString("cart_prefetch_cache", null);
        if (string == null) {
            return null;
        }
        if (StringsKt.T(string)) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = (c) this.f56756j.b(string, c.Companion.serializer());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (c) (failure instanceof Result.Failure ? null : failure);
    }

    public final void h() {
        if (a(null)) {
            b();
            this.f56753g.a(Long.valueOf(System.currentTimeMillis()));
        }
    }
}
