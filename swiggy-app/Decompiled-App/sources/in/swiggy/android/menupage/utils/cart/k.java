package in.swiggy.android.menupage.utils.cart;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import in.swiggy.android.repositories.cart.services.MroUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.l0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k implements in.swiggy.android.repositories.cart.interfaces.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f56767a;
    public final com.moengage.core.internal.utils.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f56768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f56769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.grouporder.a f56770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f56771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MroUtils f56772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f56773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f56774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f56775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f56776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f56777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f56778m;
    public final ConcurrentHashMap n;

    public k(l lVar, com.moengage.core.internal.utils.f fVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.grouporder.a aVar2, IFeatureFlags iFeatureFlags, MroUtils mroUtils) {
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        mroUtils.getClass();
        this.f56767a = lVar;
        this.b = fVar;
        this.f56768c = sharedPreferences;
        this.f56769d = aVar;
        this.f56770e = aVar2;
        this.f56771f = iFeatureFlags;
        this.f56772g = mroUtils;
        this.f56773h = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(this));
        this.f56774i = new ConcurrentHashMap();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        kotlin.enums.a entries = MroCartScope.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            MroCartScope mroCartScope = (MroCartScope) obj;
            if (mroCartScope.getDefaultAllowsMultiCart() && mroCartScope != MroCartScope.MRO) {
                arrayList.add(obj);
            }
        }
        keySetViewNewKeySet.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            keySetViewNewKeySet.add(((MroCartScope) it.next()).getScopeValue());
        }
        this.f56775j = keySetViewNewKeySet;
        this.f56776k = new AtomicInteger(0);
        this.f56777l = s.a(new in.swiggy.android.analytics.newrelic.h(23));
        this.f56778m = kotlinx.coroutines.flow.i.a(p0.c());
        this.n = new ConcurrentHashMap();
    }

    public static final void f(k kVar, String str, in.swiggy.android.repositories.cart.data.f fVar) {
        Object value;
        if (MroCartScope.INSTANCE.fromScopeValue(str) == MroCartScope.AIP) {
            q0 q0Var = kVar.f56778m;
            do {
                value = q0Var.getValue();
            } while (!q0Var.j(value, p0.l((Map) value, new Pair(str, fVar))));
        }
    }

    public static String g(String str) {
        return w.k("mro_cart_prefetch_cache_", str);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final boolean a(String str) {
        boolean zContains;
        if (str != null) {
            boolean zEquals = str.equals(MroCartScope.MRO.getScopeValue());
            ConcurrentHashMap.KeySetView keySetView = this.f56775j;
            MroUtils mroUtils = this.f56772g;
            if (zEquals) {
                zContains = mroUtils.isPrefetchEnabledForGlobalScope() && keySetView.contains(str);
            } else {
                zContains = keySetView.contains(str);
            }
            if (zContains && mroUtils.isFoodMultiCartEnabled() && !com.facebook.appevents.f.b && !this.f56770e.b.b) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final void b() {
        SharedPreferences.Editor editorEdit = this.f56768c.edit();
        kotlin.enums.a entries = MroCartScope.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((MroCartScope) obj).getDefaultAllowsMultiCart()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove(g(((MroCartScope) it.next()).getScopeValue()));
        }
        editorEdit.apply();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final String c(String str) throws JSONException {
        String strNormalizeScopeValue;
        Object jSONObject;
        String str2 = null;
        if (str == null || (strNormalizeScopeValue = MroCartScope.INSTANCE.normalizeScopeValue(str)) == null || !a(strNormalizeScopeValue)) {
            return null;
        }
        c cVarJ = j(strNormalizeScopeValue);
        String strB = cVarJ != null ? cVarJ.b() : null;
        String strA = cVarJ != null ? cVarJ.a() : null;
        if (strA == null) {
            strA = "";
        }
        String value = this.f56771f.getValue("android_cart_prefetch_config");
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
        if (MroCartScope.INSTANCE.fromScopeValue(strNormalizeScopeValue) == MroCartScope.AIP) {
            in.swiggy.android.repositories.cart.data.f fVar = (in.swiggy.android.repositories.cart.data.f) ((Map) this.f56778m.getValue()).get(strNormalizeScopeValue);
            in.swiggy.android.repositories.cart.data.c cVar = in.swiggy.android.repositories.cart.data.c.f62751a;
            if (fVar == null) {
                fVar = cVar;
            }
            if (fVar.equals(in.swiggy.android.repositories.cart.data.d.f62752a)) {
                str2 = "loading";
            } else if (fVar instanceof in.swiggy.android.repositories.cart.data.e) {
                str2 = "success";
            } else if (fVar.equals(in.swiggy.android.repositories.cart.data.b.f62750a)) {
                str2 = "failed";
            } else if (!fVar.equals(cVar)) {
                p.j();
                return null;
            }
            if (str2 != null) {
                jSONObjectP.put("cart_update_status", str2);
            }
        }
        return JSONObjectInstrumentation.toString(jSONObjectP);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final void d(String str, String str2, String str3) {
        if (str3 != null) {
            if (str == null && (str2 == null || StringsKt.T(str2))) {
                return;
            }
            c cVarJ = j(str3);
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    if (cVarJ != null) {
                        str2 = cVarJ.b();
                    } else {
                        str2 = null;
                    }
                }
            } else if (cVarJ != null) {
                str2 = cVarJ.b();
            } else {
                str2 = null;
            }
            if (str == null) {
                str = cVarJ != null ? cVarJ.a() : null;
            }
            String strD = this.f56777l.d(c.Companion.serializer(), new c(str2, str));
            SharedPreferences.Editor editorEdit = this.f56768c.edit();
            editorEdit.putString(g(str3), strD);
            editorEdit.apply();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.c
    public final boolean e(Bundle bundle) {
        String string;
        return Intrinsics.e((bundle == null || (string = bundle.getString("cartSource")) == null) ? null : o6.o(string), "menu");
    }

    public final void h(String str) {
        if (str == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f56768c.edit();
        editorEdit.remove(g(str));
        editorEdit.apply();
    }

    public final kotlinx.coroutines.flow.p0 i(String str) {
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.n;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            e0 e0VarU = kotlinx.coroutines.flow.i.u(new com.bureau.base.extensions.b(this.f56778m, str, 3), (d0) this.f56773h.getF87262a(), l0.f88055a, in.swiggy.android.repositories.cart.data.c.f62751a);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, e0VarU);
            obj = objPutIfAbsent == null ? e0VarU : objPutIfAbsent;
        }
        return (kotlinx.coroutines.flow.p0) obj;
    }

    public final c j(String str) {
        Object failure;
        String string = this.f56768c.getString(g(str), null);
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
            failure = (c) this.f56777l.b(string, c.Companion.serializer());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (c) (failure instanceof Result.Failure ? null : failure);
    }

    public final void k(String str) {
        str.getClass();
        if (Intrinsics.e(str, MroCartScope.MRO.getScopeValue())) {
            this.f56775j.remove(str);
        }
    }

    public final void l() {
        n.w((d0) this.f56773h.getF87262a(), in.swiggy.android.commons.utils.f.b().Z2(), null, new MroPrefetchService$restoreCartChangePrefetchSuppression$1(this, null), 2);
    }

    public final void m(String str) {
        str.getClass();
        if (this.f56776k.get() > 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f56774i;
        g1 g1Var = (g1) concurrentHashMap.get(str);
        if (g1Var != null) {
            g1Var.e(null);
        }
        concurrentHashMap.put(str, n.w((d0) this.f56773h.getF87262a(), null, null, new MroPrefetchService$triggerFlushCarts$1(this, str, null), 3));
    }

    public final void n(MroUpdateCartInput mroUpdateCartInput) {
        if (this.f56776k.get() > 0) {
            return;
        }
        String scope = mroUpdateCartInput.getScope();
        scope.getClass();
        this.f56775j.add(scope);
        ConcurrentHashMap concurrentHashMap = this.f56774i;
        g1 g1Var = (g1) concurrentHashMap.get(scope);
        if (g1Var != null) {
            g1Var.e(null);
        }
        concurrentHashMap.put(scope, n.w((d0) this.f56773h.getF87262a(), null, null, new MroPrefetchService$triggerUpdateCarts$1(this, scope, mroUpdateCartInput, null), 3));
    }
}
