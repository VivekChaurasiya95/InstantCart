package in.swiggy.android.blpathways;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.food.pageviewmodels.s;
import in.swiggy.android.mndutils.navigation.a3;
import in.swiggy.android.mndutils.navigation.l4;
import in.swiggy.android.tejas.feature.listing.l;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static boolean G;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f30599a;
    public final in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f30600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f30601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f30602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f30603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f30604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f30605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f30606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f30607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f30608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f30609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlin.jvm.functions.d f30610m;
    public final SharedPreferences n;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b o;
    public final in.swiggy.android.clusterwidget.masthead.d p;
    public final Function0 q;
    public final Function1 r;
    public final in.swiggy.android.blpathways.analytics.a s;
    public final b t;
    public final s u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public in.swiggy.android.blpathways.viewmodel.c x;
    public in.swiggy.android.tejas.feature.blpathways.model.a y;
    public String z;

    public e(in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, Function0 function0, Function0 function1, s sVar, ObservableArrayList observableArrayList, IFeatureFlags iFeatureFlags, dagger.b bVar, in.swiggy.android.cappingsdk.b bVar2, kotlin.jvm.functions.d dVar, SharedPreferences sharedPreferences, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3, in.swiggy.android.clusterwidget.masthead.d dVar2, Function0 function2, Function1 function3, in.swiggy.android.blpathways.analytics.a aVar, b bVar4, s sVar2) {
        jVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        observableArrayList.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        this.f30599a = iVar;
        this.b = jVar;
        this.f30600c = businessLine;
        this.f30601d = cVar;
        this.f30602e = kVar;
        this.f30603f = function0;
        this.f30604g = function1;
        this.f30605h = sVar;
        this.f30606i = observableArrayList;
        this.f30607j = iFeatureFlags;
        this.f30608k = bVar;
        this.f30609l = bVar2;
        this.f30610m = dVar;
        this.n = sharedPreferences;
        this.o = bVar3;
        this.p = dVar2;
        this.q = function2;
        this.r = function3;
        this.s = aVar;
        this.t = bVar4;
        this.u = sVar2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.v = mutableLiveData;
        this.w = mutableLiveData;
        this.A = LazyKt.lazy(new c(this, 2));
        this.B = LazyKt.lazy(new c(this, 3));
        this.C = LazyKt.lazy(new c(this, 0));
        this.D = LazyKt.lazy(new c(this, 4));
        this.E = LazyKt.lazy(new c(this, 5));
        this.F = LazyKt.lazy(new c(this, 6));
    }

    public final boolean a(boolean z) {
        boolean z2;
        if (z) {
            synchronized (in.swiggy.android.discovery.pmm.a.f42307a) {
                z2 = in.swiggy.android.discovery.pmm.a.f42308c != null;
            }
            if (!z2 && !n.f42264a && ((in.swiggy.android.discovery.datamanager.c) this.o).t() && ((in.swiggy.android.blpathways.datamodel.d) this.A.getF87262a()).getEnabled()) {
                if (((in.swiggy.android.blpathways.datamodel.d) this.A.getF87262a()).getFrequency() > this.n.getInt("bl_pathways_ftue_frequency_key", 0) && e().w.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(l lVar) {
        return (((in.swiggy.android.discovery.datamanager.c) this.o).t() && lVar.b() == null) ? false : true;
    }

    public final String c() {
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        String strI;
        in.swiggy.android.blpathways.viewmodel.c cVar2 = this.x;
        return (cVar2 == null || (cVar = cVar2.f30751l) == null || (strI = cVar.i()) == null) ? "" : strI;
    }

    public final in.swiggy.android.blpathways.cache.d d() {
        return (in.swiggy.android.blpathways.cache.d) this.F.getF87262a();
    }

    public final in.swiggy.android.blpathways.viewmodel.f e() {
        return (in.swiggy.android.blpathways.viewmodel.f) this.C.getF87262a();
    }

    public final boolean f() {
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        in.swiggy.android.blpathways.viewmodel.c cVar2 = this.x;
        return in.swiggy.android.nux.loginlimit.h.I((cVar2 == null || (cVar = cVar2.f30751l) == null) ? null : cVar.c());
    }

    public final void g() {
        this.v.setValue(new in.swiggy.android.commons.utils.l(a3.f57228a));
    }

    public final void h() {
        this.v.setValue(new in.swiggy.android.commons.utils.l(new l4(f())));
    }

    public final void i(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        boolean zF = f();
        if (z && zF) {
            return;
        }
        in.swiggy.android.blpathways.viewmodel.f fVarE = e();
        fVarE.getClass();
        fVarE.s = str;
        for (in.swiggy.android.mvvm.base.a aVar : fVarE.v) {
            in.swiggy.android.blpathways.viewmodel.i iVar = aVar instanceof in.swiggy.android.blpathways.viewmodel.i ? (in.swiggy.android.blpathways.viewmodel.i) aVar : null;
            if (iVar != null) {
                iVar.C3(str, false);
            }
        }
        fVarE.g4();
        fVarE.f4();
    }
}
