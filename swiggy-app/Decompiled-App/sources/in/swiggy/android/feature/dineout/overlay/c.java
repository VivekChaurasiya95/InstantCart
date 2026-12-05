package in.swiggy.android.feature.dineout.overlay;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.camera.view.n;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.pageviewmodels.d;
import in.swiggy.android.discovery.pageviewmodels.e;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public String A;
    public String B;
    public d C;
    public final in.swiggy.android.dls.compose.filterchip.c D;
    public final n E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f48570a;
    public final in.swiggy.android.cappingsdk.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f48571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f48572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f48574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageviewmodels.b f48575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f48576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f48577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f48578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f48579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f48580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f48581m;
    public final e0 n;
    public a o;
    public u1 p;
    public u1 q;
    public boolean r;
    public boolean s;
    public e t;
    public long u;
    public FullScreenOverlayUseCase$WelcomeLottiePreloadState v;
    public String w;
    public a x;
    public boolean y;
    public long z;

    public c(q qVar, in.swiggy.android.cappingsdk.b bVar, d0 d0Var, Context context, in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.pageviewmodels.b bVar2) {
        qVar.getClass();
        d0Var.getClass();
        context.getClass();
        this.f48570a = qVar;
        this.b = bVar;
        this.f48571c = d0Var;
        this.f48572d = context;
        this.f48573e = aVar;
        this.f48574f = iFeatureFlags;
        this.f48575g = bVar2;
        Boolean bool = Boolean.FALSE;
        q0 q0VarA = i.a(bool);
        this.f48576h = q0VarA;
        this.f48577i = i.d(q0VarA);
        this.f48578j = new ObservableField("");
        q0 q0VarA2 = i.a(bool);
        this.f48579k = q0VarA2;
        this.f48580l = i.d(q0VarA2);
        q0 q0VarA3 = i.a(bool);
        this.f48581m = q0VarA3;
        this.n = i.d(q0VarA3);
        this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Idle;
        this.z = 1000L;
        this.D = new in.swiggy.android.dls.compose.filterchip.c(this, 9);
        this.E = new n(this, 13);
    }

    public final void a(FullScreenOverlayUseCase$WelcomeLottiePreloadState fullScreenOverlayUseCase$WelcomeLottiePreloadState) {
        this.v = fullScreenOverlayUseCase$WelcomeLottiePreloadState;
        if (fullScreenOverlayUseCase$WelcomeLottiePreloadState == FullScreenOverlayUseCase$WelcomeLottiePreloadState.Completed || fullScreenOverlayUseCase$WelcomeLottiePreloadState == FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped) {
            this.B = this.A;
        }
    }

    public final void b() {
        u1 u1Var = this.p;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.p = null;
        u1 u1Var2 = this.q;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.q = null;
    }

    public final void c() {
        FullScreenOverlayUseCase$WelcomeLottiePreloadState fullScreenOverlayUseCase$WelcomeLottiePreloadState;
        if (s.H(this.f48570a)) {
            b();
            i();
            boolean z = ((Boolean) this.f48577i.f87960a.getValue()).booleanValue() || this.o != null || (fullScreenOverlayUseCase$WelcomeLottiePreloadState = this.v) == FullScreenOverlayUseCase$WelcomeLottiePreloadState.Downloading || fullScreenOverlayUseCase$WelcomeLottiePreloadState == FullScreenOverlayUseCase$WelcomeLottiePreloadState.ReadyToShow || fullScreenOverlayUseCase$WelcomeLottiePreloadState == FullScreenOverlayUseCase$WelcomeLottiePreloadState.OnScreen;
            j(false);
            this.o = null;
            this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Idle;
            this.A = null;
            this.B = null;
            if (z) {
                in.swiggy.android.discovery.pageviewmodels.n.c();
            }
        }
    }

    public final boolean d() {
        return this.v == FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped;
    }

    public final boolean e() {
        if (((Boolean) this.f48577i.f87960a.getValue()).booleanValue()) {
            f(Boolean.FALSE);
            return i();
        }
        if (this.o == null) {
            boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            if (!in.swiggy.android.discovery.pageviewmodels.n.f42267e) {
                return i();
            }
        }
        b();
        this.o = null;
        a(FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped);
        boolean zI = i();
        in.swiggy.android.discovery.pageviewmodels.n.c();
        return zI;
    }

    public final void f(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (bool.equals(bool2)) {
            this.s = true;
        } else {
            if (!bool.equals(Boolean.FALSE)) {
                p.j();
                return;
            }
            this.s = false;
        }
        FullScreenOverlayUseCase$WelcomeLottiePreloadState fullScreenOverlayUseCase$WelcomeLottiePreloadState = (bool.equals(bool2) || this.r) ? FullScreenOverlayUseCase$WelcomeLottiePreloadState.Completed : FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped;
        if (((Boolean) this.f48577i.f87960a.getValue()).booleanValue() || this.o != null) {
            b();
            j(this.s);
            this.o = null;
            a(fullScreenOverlayUseCase$WelcomeLottiePreloadState);
            in.swiggy.android.discovery.pageviewmodels.n.c();
            return;
        }
        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
        if (in.swiggy.android.discovery.pageviewmodels.n.f42267e) {
            in.swiggy.android.discovery.pageviewmodels.n.c();
        }
        b();
        j(this.s);
        a(fullScreenOverlayUseCase$WelcomeLottiePreloadState);
    }

    public final void g(FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome fullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome, long j2) {
        this.o = null;
        a(FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped);
        in.swiggy.android.discovery.pageviewmodels.n.c();
        LinkedHashMap linkedHashMapH = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.h(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, this.w, p0.g(new Pair("preload_outcome", fullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome.getClickstreamValue()), new Pair("preload_duration_ms", String.valueOf(j2)), new Pair("preload_timeout_ms", String.valueOf(this.z))));
        String strS = this.f48570a.s();
        String clickstreamValue = fullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome.getClickstreamValue();
        in.swiggy.android.analytics.interfaces.a aVar = this.f48573e;
        aVar.a(aVar.v(9999, strS, "impression-dineout-new-to-city-welcome-lottie-preload", clickstreamValue, linkedHashMapH));
        kotlinx.coroutines.n.w(this.f48571c, null, null, new FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1(this, false, null), 3);
    }

    public final boolean h() {
        return this.v == FullScreenOverlayUseCase$WelcomeLottiePreloadState.ReadyToShow;
    }

    public final boolean i() {
        boolean z = ((Boolean) this.n.f87960a.getValue()).booleanValue() || this.t != null;
        this.t = null;
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.f48581m;
        q0Var.getClass();
        q0Var.l(null, bool);
        return z;
    }

    public final void j(boolean z) {
        this.r = false;
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.f48579k;
        q0Var.getClass();
        q0Var.l(null, bool);
        q0 q0Var2 = this.f48576h;
        q0Var2.getClass();
        q0Var2.l(null, bool);
        this.x = null;
        this.y = false;
        if (z) {
            return;
        }
        this.f48578j.f("");
    }

    public final void k() {
        this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Idle;
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.f48581m;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.t = null;
        this.w = null;
    }

    public final void l() {
        a aVar;
        if (((Boolean) this.f48577i.f87960a.getValue()).booleanValue() || (aVar = this.o) == null) {
            return;
        }
        u1 u1Var = this.p;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.p = kotlinx.coroutines.n.w(this.f48571c, null, null, new FullScreenOverlayUseCase$showPendingWelcomeLottieOnScreen$1(this, aVar, null), 3);
    }

    public final void m(boolean z) {
        if (!z && this.v == FullScreenOverlayUseCase$WelcomeLottiePreloadState.ReadyToShow) {
            l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0147  */
    /* JADX WARN: Code duplicated, block: B:75:0x014d  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    public final boolean n(List list, String str, String str2, boolean z, boolean z2, e eVar) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.c cVar;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarC;
        List info;
        RemoteLottieEntity remoteLottieEntity;
        RemoteLottieItem data;
        String str3;
        GridEntity gridEntityB;
        String widgetId;
        String entityType;
        if (!s.H(this.f48570a)) {
            k();
            return false;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.c) {
                    arrayList.add(obj);
                }
            }
            cVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.c) CollectionsKt.firstOrNull(arrayList);
        } else {
            cVar = null;
        }
        if (cVar == null || (aVarC = cVar.c()) == null || (info = aVarC.getInfo()) == null || (remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.W(0, info)) == null || (data = remoteLottieEntity.getData()) == null) {
            k();
            return false;
        }
        String lottieUrl = data.getLottieUrl();
        Uri uri = Uri.parse(lottieUrl);
        String queryParameter = uri.getQueryParameter("dark");
        if (queryParameter == null || StringsKt.T(queryParameter)) {
            str3 = lottieUrl;
        } else if (((Boolean) this.f48575g.invoke()).booleanValue()) {
            str3 = queryParameter;
        } else {
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj2 : queryParameterNames) {
                if (!Intrinsics.e((String) obj2, "dark")) {
                    arrayList2.add(obj2);
                }
            }
            for (String str4 : arrayList2) {
                List<String> queryParameters = uri.getQueryParameters(str4);
                queryParameters.getClass();
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str4, (String) it.next());
                }
            }
            lottieUrl = builderClearQuery.build().toString();
            lottieUrl.getClass();
            str3 = lottieUrl;
        }
        if (str3.length() == 0) {
            k();
            return false;
        }
        String str5 = !StringsKt.T(str2) ? str2 : null;
        if (str5 != null) {
            this.A = str5;
        }
        switch (b.f48569a[this.v.ordinal()]) {
            case 1:
            case 2:
            case 5:
                return false;
            case 3:
            case 4:
                if (str5 == null || !Intrinsics.e(this.B, str5)) {
                    if (str5 != null) {
                        b();
                        this.o = null;
                        j(false);
                        k();
                        b();
                        this.w = str;
                        this.t = eVar;
                        gridEntityB = cVar.b();
                        if (gridEntityB != null) {
                            widgetId = gridEntityB.getWidgetId();
                        } else {
                            widgetId = null;
                        }
                        String id = data.getId();
                        entityType = data.getEntityType();
                        if (entityType == null) {
                            entityType = "";
                        }
                        this.o = new a(str3, id, entityType, data.getFrequencyCapping(), data.isFrequencyCappingEnabled(), data.getAnalytics(), widgetId);
                        this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Downloading;
                        q0 q0Var = this.f48581m;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        q0Var.getClass();
                        q0Var.l(null, boolValueOf);
                        this.u = SystemClock.elapsedRealtime();
                        this.z = j.U(Long.parseLong("1000"), this.f48574f.getValue("dineout_new_to_city_welcome_lottie_preload_timeout_ms"));
                        boolean z3 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        in.swiggy.android.discovery.pageviewmodels.n.f42267e = true;
                        this.q = kotlinx.coroutines.n.w(this.f48571c, null, null, new FullScreenOverlayUseCase$startWelcomeLottiePreload$1(this, str3, null), 3);
                        return true;
                    }
                    return false;
                }
                if (z2) {
                    b();
                    this.o = null;
                    j(false);
                    this.B = null;
                    k();
                    b();
                    this.w = str;
                    this.t = eVar;
                    gridEntityB = cVar.b();
                    if (gridEntityB != null) {
                        widgetId = gridEntityB.getWidgetId();
                    } else {
                        widgetId = null;
                    }
                    String id2 = data.getId();
                    entityType = data.getEntityType();
                    if (entityType == null) {
                        entityType = "";
                    }
                    this.o = new a(str3, id2, entityType, data.getFrequencyCapping(), data.isFrequencyCappingEnabled(), data.getAnalytics(), widgetId);
                    this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Downloading;
                    q0 q0Var2 = this.f48581m;
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    q0Var2.getClass();
                    q0Var2.l(null, boolValueOf2);
                    this.u = SystemClock.elapsedRealtime();
                    this.z = j.U(Long.parseLong("1000"), this.f48574f.getValue("dineout_new_to_city_welcome_lottie_preload_timeout_ms"));
                    boolean z4 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                    in.swiggy.android.discovery.pageviewmodels.n.f42267e = true;
                    this.q = kotlinx.coroutines.n.w(this.f48571c, null, null, new FullScreenOverlayUseCase$startWelcomeLottiePreload$1(this, str3, null), 3);
                    return true;
                }
                return false;
            case 6:
                b();
                this.w = str;
                this.t = eVar;
                gridEntityB = cVar.b();
                if (gridEntityB != null) {
                    widgetId = gridEntityB.getWidgetId();
                } else {
                    widgetId = null;
                }
                String id3 = data.getId();
                entityType = data.getEntityType();
                if (entityType == null) {
                    entityType = "";
                }
                this.o = new a(str3, id3, entityType, data.getFrequencyCapping(), data.isFrequencyCappingEnabled(), data.getAnalytics(), widgetId);
                this.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.Downloading;
                q0 q0Var3 = this.f48581m;
                Boolean boolValueOf3 = Boolean.valueOf(z);
                q0Var3.getClass();
                q0Var3.l(null, boolValueOf3);
                this.u = SystemClock.elapsedRealtime();
                this.z = j.U(Long.parseLong("1000"), this.f48574f.getValue("dineout_new_to_city_welcome_lottie_preload_timeout_ms"));
                boolean z5 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                in.swiggy.android.discovery.pageviewmodels.n.f42267e = true;
                this.q = kotlinx.coroutines.n.w(this.f48571c, null, null, new FullScreenOverlayUseCase$startWelcomeLottiePreload$1(this, str3, null), 3);
                return true;
            default:
                p.j();
                return false;
        }
    }
}
