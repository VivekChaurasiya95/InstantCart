package in.swiggy.android.feature.dineout.loyalty;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.model.i;
import in.swiggy.android.mndutils.navigation.o0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static volatile Function0 u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f48531a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f48532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f48535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f48536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f48537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f48538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f48539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f48540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.a f48541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f48542m;
    public long n;
    public Boolean o;
    public Boolean p;
    public boolean q;
    public boolean r;
    public u1 s;
    public final Lazy t;

    public d(q qVar, d0 d0Var, p pVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, e eVar, f0 f0Var, IFeatureFlags iFeatureFlags, k kVar) {
        qVar.getClass();
        d0Var.getClass();
        pVar.getClass();
        eVar.getClass();
        f0Var.getClass();
        kVar.getClass();
        this.f48531a = qVar;
        this.b = d0Var;
        this.f48532c = pVar;
        this.f48533d = cVar;
        this.f48534e = aVar;
        this.f48535f = eVar;
        this.f48536g = f0Var;
        this.f48537h = iFeatureFlags;
        this.f48538i = kVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f48539j = mutableLiveData;
        this.f48540k = mutableLiveData;
        this.f48542m = new WeakReference(null);
        this.r = true;
        this.t = LazyKt.lazy(new b(this, 0));
    }

    public final void a() {
        u1 u1Var = this.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.s = null;
        if (s.H(this.f48531a)) {
            this.f48535f.f48543a = null;
            h();
        }
        u = null;
    }

    public final boolean b() {
        String str;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        this.f48539j.setValue(new l(new o0(new a(ref$ObjectRef, 0))));
        return s.H(this.f48531a) && (str = (String) ref$ObjectRef.f87429a) != null && com.bumptech.glide.e.A(str);
    }

    public final void c(RecyclerView recyclerView, int i2, boolean z) {
        this.f48542m = new WeakReference(recyclerView);
        if (this.r) {
            e eVar = this.f48535f;
            if (eVar.f48543a != null && z && b()) {
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null) {
                    return;
                }
                int iB1 = linearLayoutManager.b1();
                View viewC = linearLayoutManager.C(iB1);
                boolean z2 = i2 > 0;
                if (iB1 == 0 && viewC != null && viewC.getTop() == 0) {
                    Boolean bool = this.o;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.e(bool, bool2) || z2) {
                        return;
                    }
                    this.o = bool2;
                    this.p = Boolean.FALSE;
                    i iVar = eVar.f48543a;
                    if (iVar != null) {
                        iVar.f57216i = true;
                    }
                    f(true);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.n < 300) {
                    return;
                }
                this.n = jCurrentTimeMillis;
                Boolean bool3 = this.o;
                Boolean bool4 = Boolean.FALSE;
                if (Intrinsics.e(bool3, bool4) && Intrinsics.e(this.p, Boolean.TRUE)) {
                    return;
                }
                this.o = bool4;
                this.p = Boolean.TRUE;
                i iVar2 = eVar.f48543a;
                if (iVar2 != null) {
                    iVar2.f57216i = false;
                }
                f(false);
            }
        }
    }

    public final void d(in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar, boolean z) {
        List info;
        RemoteLottieEntity remoteLottieEntity;
        AnalyticsData analyticsData = (aVar == null || (info = aVar.getInfo()) == null || (remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.W(0, info)) == null) ? null : remoteLottieEntity.getAnalyticsData();
        if (analyticsData != null) {
            String clickObjectName = z ? analyticsData.getClickObjectName() : analyticsData.getImpressionObjectName();
            String screenName = analyticsData.getScreenName();
            if (clickObjectName == null) {
                clickObjectName = "";
            }
            String value = analyticsData.getValue();
            String strValueOf = String.valueOf(analyticsData.getPosition());
            String context = analyticsData.getContext();
            Map<String, String> extraData = analyticsData.getExtraData();
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f48534e;
            in.swiggy.android.analytics.gtm.c cVarI = aVar2.i(screenName, clickObjectName, value, strValueOf, context, extraData);
            if (z) {
                aVar2.d(cVarI);
            } else {
                aVar2.a(cVarI);
            }
        }
    }

    public final void e() {
        if (!b() || this.f48535f.f48543a == null) {
            return;
        }
        n.w(this.b, null, null, new DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1(this, null), 3);
    }

    public final void f(boolean z) {
        if (this.q) {
            return;
        }
        u1 u1Var = this.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.s = null;
        this.q = true;
        n.w(this.b, null, null, new DineoutLoyaltyUseCase$showHideLottieEvent$1(this, z, null), 3);
    }

    public final void g() {
        b();
        f(false);
    }

    public final void h() {
        this.f48539j.setValue(new l(new in.swiggy.android.mndutils.navigation.q(this.f48535f.f48543a)));
    }
}
