package in.swiggy.android.dagger.appanalytics;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.LruCache;
import androidx.camera.camera2.internal.l;
import androidx.collection.z0;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.play.core.integrity.d;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.analytics.gtm.e;
import in.swiggy.android.analytics.gtm.g;
import in.swiggy.android.analytics.gtm.h;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.analytics.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f39332a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f39333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f39334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f39335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z0 f39336f = new z0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LruCache f39337g = new LruCache(50);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f39338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f39339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f39340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f39341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f39342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f39343m;
    public final in.swiggy.android.commons.utils.a n;
    public final e o;
    public final in.swiggy.android.dependencyconfig.a p;
    public final in.swiggy.android.analytics.newrelic.b q;
    public CommonAppApplication r;
    public boolean s;

    public a(SharedPreferences sharedPreferences, d dVar, SwiggyApplication swiggyApplication, e eVar, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.a aVar, c cVar, in.swiggy.android.dependencyconfig.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, SwiggylyticsConfigManager swiggylyticsConfigManager, String str, Set set) {
        if (swiggyApplication == null) {
            kotlinx.io.a.s("context can't be null in SwiggyEventHandler");
            throw null;
        }
        this.b = aVar3;
        this.f39333c = dVar;
        this.f39334d = PreferenceManager.getDefaultSharedPreferences(swiggyApplication);
        this.f39335e = cVar;
        this.n = aVar;
        this.o = eVar;
        this.f39332a = h.b(swiggyApplication, aVar2, aVar, sharedPreferences, swiggylyticsConfigManager, set);
        this.p = aVar2;
        this.q = bVar;
        this.f39341k = str;
        String value = aVar2.f41464d.getValue("menu_source_attribution_steps_count");
        String str2 = APIConstants.TXN_S2S_FLOW_VALUE;
        this.f39342l = j.S(4, value == null ? APIConstants.TXN_S2S_FLOW_VALUE : value);
        String value2 = aVar2.f41464d.getValue("cart_source_attribution_steps_count");
        this.f39343m = j.S(4, value2 != null ? value2 : str2);
        sharedPreferences.getClass();
        this.f39338h = j.U(Long.parseLong("2000"), sharedPreferences.getString("duplicate_event_time", "2000"));
        this.f39339i = j.U(Long.parseLong("200"), sharedPreferences.getString("duplicate_event_block_time", "200"));
        this.f39340j = j.O(sharedPreferences.getString("duplicate_event_filtering_enabled", "true"), true);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void a(in.swiggy.android.analytics.gtm.c cVar) {
        try {
            cVar.f30019e = "impression";
            if (u.s(cVar, this.f39337g, this.q, this.o, this.f39338h, this.f39339i, this.f39340j)) {
                this.f39332a.e(cVar, this.o, false, this.q);
                in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVar);
                w(cVar);
            }
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void b(in.swiggy.android.analytics.gtm.c cVar) {
        e eVar = this.o;
        try {
            cVar.f30019e = "click";
            w.e("a", "Event queued: kafka realtime " + eVar.a(cVar));
            this.f39332a.d(cVar, eVar, CustomEventType.HighPriority);
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c c(String str, String str2, int i2, String str3) {
        String strX = x(str, str3);
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, "entity_image", str2, i2, this.b, this.f39334d, this.f39335e, this.n);
        cVar.f30019e = "swipe";
        cVar.n = strX;
        cVar.f30026l = in.swiggy.android.analytics.gtm.b.f30011c;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void d(in.swiggy.android.analytics.gtm.c cVar) {
        if (cVar != null) {
            try {
                cVar.f30019e = "click";
                if (u.s(cVar, this.f39337g, this.q, this.o, this.f39338h, this.f39339i, this.f39340j)) {
                    this.f39332a.e(cVar, this.o, true, this.q);
                    in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVar);
                    w(cVar);
                }
            } catch (Exception e2) {
                w.l("a", e2);
            }
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void e(in.swiggy.android.analytics.gtm.c cVar) {
        try {
            cVar.f30019e = "landing-source";
            this.f39332a.c(cVar, new g(this.n, this.b, this.f39333c, this.f39341k));
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVar);
            w(cVar);
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c f(int i2, String str, String str2, String str3, String str4) {
        String strX = x(str, str4);
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, i2, this.b, this.f39334d, this.f39335e, this.n);
        cVar.n = strX;
        cVar.f30026l = in.swiggy.android.analytics.gtm.b.f30011c;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c g(String str, String str2, String str3, String str4) {
        String strX = x(str, "-");
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, str4, this.b, this.f39334d, this.f39335e, this.n);
        cVar.n = strX;
        cVar.f30026l = in.swiggy.android.analytics.gtm.b.f30011c;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void h(String str) {
        try {
            in.swiggy.android.analytics.gtm.c cVarT = t(str, "-", "-", 9999);
            p(cVarT);
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVarT);
        } catch (Exception e2) {
            w.l("AppSwiggyEventHandler", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c i(String str, String str2, String str3, String str4, String str5, Map map) {
        String strX = x(str, str5);
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, str4, this.b, this.f39334d, this.f39335e, this.n);
        cVar.o = map;
        cVar.n = strX;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void j(String str, ArrayList arrayList) {
        x.F(new in.swiggy.android.analytics.appsflyer.j(this, arrayList, str));
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void k(Object obj) {
        z0 z0Var = this.f39336f;
        ArrayList arrayList = (ArrayList) z0Var.get("source_attribution");
        if (arrayList == null) {
            arrayList = new ArrayList();
            z0Var.put("source_attribution", arrayList);
        }
        arrayList.add(obj);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c l(String str, String str2, String str3, String str4, Map map) {
        String strX = x(str, "-");
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, str4, this.b, this.f39334d, this.f39335e, this.n);
        cVar.o = map;
        cVar.n = strX;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void m(in.swiggy.android.analytics.gtm.c cVar) {
        try {
            this.f39332a.e(cVar, this.o, false, this.q);
            io.reactivex.subjects.c cVar2 = in.swiggy.android.commons.rxjava.d.f31917a;
            cVar.getClass();
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVar);
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c n(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c("app-launch", str, str2, 9999, this.b, this.f39334d, this.f39335e, this.n);
        cVar.q = str3;
        cVar.r = str4;
        cVar.s = str6;
        cVar.t = str5;
        cVar.u = str7;
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c o(String str, String str2, String str3, int i2, String str4, Map map) {
        return new in.swiggy.android.analytics.gtm.c(str, str2, str3, i2, x(str, str4), map, this.b, this.f39334d, this.f39335e, this.n);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void p(in.swiggy.android.analytics.gtm.c cVar) {
        try {
            cVar.f30019e = "swiggy-screen-view";
            this.f39332a.e(cVar, this.o, false, this.q);
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(cVar);
            w(cVar);
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c q(String str, String str2, String str3, String str4, String str5) {
        String strX = x(str, str5);
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, str4, this.b, this.f39334d, this.f39335e, this.n);
        cVar.n = strX;
        cVar.f30026l = in.swiggy.android.analytics.gtm.b.f30011c;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void r(in.swiggy.android.analytics.gtm.c cVar) {
        e eVar = this.o;
        try {
            cVar.f30019e = "impression";
            w.e("a", "Event queued: kafka realtime " + eVar.a(cVar));
            this.f39332a.d(cVar, eVar, CustomEventType.HighPriority);
        } catch (Exception e2) {
            w.l("a", e2);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c s(String str, String str2, String str3, int i2, String str4, Map map) {
        return new in.swiggy.android.analytics.gtm.c(str, str2, str3, i2, x(str, str4), map, this.b, this.f39334d, this.f39335e, this.n);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c t(String str, String str2, String str3, int i2) {
        String strX = x(str, "-");
        in.swiggy.android.analytics.gtm.c cVar = new in.swiggy.android.analytics.gtm.c(str, str2, str3, i2, this.b, this.f39334d, this.f39335e, this.n);
        cVar.n = strX;
        cVar.f30026l = in.swiggy.android.analytics.gtm.b.f30011c;
        cVar.c();
        return cVar;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void u(String str, String str2, List list) {
        x.F(new in.juspay.airborne.ota.c(this, list, str, str2, 1));
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final in.swiggy.android.analytics.gtm.c v(int i2, String str, String str2, String str3, Map map) {
        return new in.swiggy.android.analytics.gtm.c(str, str2, str3, i2, x(str, "-"), map, this.b, this.f39334d, this.f39335e, this.n);
    }

    public final void w(in.swiggy.android.analytics.gtm.c cVar) {
        e eVar;
        if (cVar == null || (eVar = this.o) == null) {
            return;
        }
        w.e("a", "Event queued: " + eVar.a(cVar));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    public final String x(String str, String str2) {
        CommonAppApplication commonAppApplication;
        Object failure;
        boolean z;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        f1 f1VarK;
        if (!this.s || (commonAppApplication = this.r) == null) {
            return str2;
        }
        dagger.a aVar = commonAppApplication.o;
        if (aVar == null) {
            Intrinsics.l("flowUtilObj");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        f fVar = (f) obj;
        if (!"checkout".equals(str)) {
            return str2;
        }
        try {
            k kVar = Result.b;
            ICartService iCartService = fVar.f30324a;
            if (iCartService == null) {
                iCartService = null;
            }
            failure = (iCartService == null || (cart = iCartService.getCart()) == null || (f1VarK = cart.K()) == null) ? null : f1VarK.getCartSourceFlowType();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        String str3 = (String) (failure instanceof Result.Failure ? null : failure);
        if (str3 == null) {
            return str2;
        }
        if ((str2 != null ? StringsKt.R(str2, "{", 0, false, 6) : -1) <= -1) {
            z = (str2 != null ? StringsKt.R(str2, "[", 0, false, 6) : -1) > -1;
        }
        return !z ? l.o(str2, String.format("@@flow_id=%s", Arrays.copyOf(new Object[]{str3}, 1))) : str2;
    }
}
