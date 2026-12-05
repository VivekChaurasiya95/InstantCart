package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f42207a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.b f42209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.usecases.q f42210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.c0 f42211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f42214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f42215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f42216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f42217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f42218m;
    public final ObservableInt n;
    public final ObservableInt o;
    public Integer p;
    public final Lazy q;
    public final ObservableBoolean r;
    public final Lazy s;
    public final Lazy t;
    public boolean u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;

    public f0(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.clusterwidget.masthead.b bVar2, in.swiggy.android.discovery.usecases.q qVar, in.swiggy.android.apputils.c0 c0Var, in.swiggy.android.analytics.interfaces.a aVar, boolean z, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        c0Var.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f42207a = bVar;
        this.b = kVar;
        this.f42208c = cVar;
        this.f42209d = bVar2;
        this.f42210e = qVar;
        this.f42211f = c0Var;
        this.f42212g = aVar;
        this.f42213h = z;
        this.f42214i = iFeatureFlags;
        this.f42215j = LazyKt.lazy(new e0(this, 1 == true ? 1 : 0));
        this.f42216k = LazyKt.lazy(new e0(this, 2));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42217l = mutableLiveData;
        this.f42218m = mutableLiveData;
        this.n = new ObservableInt(0);
        this.o = new ObservableInt(g());
        this.q = LazyKt.lazy(new e0(this, 3));
        in.swiggy.android.clusterwidget.masthead.d dVar = bVar2.f31242k;
        this.r = new ObservableBoolean(dVar != null && dVar.c());
        this.s = LazyKt.lazy(new e0(this, 4));
        this.t = LazyKt.lazy(new e0(this, 5));
        this.v = new ObservableBoolean(false);
        this.w = new ObservableBoolean(false);
    }

    public final int a() {
        int iG;
        in.swiggy.android.clusterwidget.masthead.b bVar = this.f42209d;
        in.swiggy.android.clusterwidget.masthead.d dVar = bVar.f31242k;
        if (dVar == null || !dVar.c()) {
            iG = g();
        } else {
            iG = com.google.android.play.core.appupdate.b.Q(bVar.c(), ((in.swiggy.android.commons.utils.contextservice.b) this.f42208c).f31949a) + this.o.b + (((in.swiggy.android.discovery.datamanager.c) this.f42207a).D() ? 0 : ((Number) this.s.getF87262a()).intValue());
        }
        in.swiggy.android.clusterwidget.masthead.d dVar2 = bVar.f31242k;
        return this.b.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp) + iG + (dVar2 != null ? dVar2.b() : 0);
    }

    public final void b(int i2) {
        int i3 = this.o.b;
        in.swiggy.android.clusterwidget.masthead.b bVar = this.f42209d;
        in.swiggy.android.clusterwidget.masthead.d dVar = bVar.f31242k;
        boolean z = dVar != null && dVar.c();
        in.swiggy.android.clusterwidget.masthead.d dVar2 = bVar.f31242k;
        this.f42217l.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.d0(i2, i3, z, dVar2 != null && dVar2.c() && dVar2.f31246d)));
    }

    public final boolean c() {
        ObservableInt observableInt = this.o;
        in.swiggy.android.discovery.usecases.q qVar = this.f42210e;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f42207a;
        if (qVar == null) {
            boolean zU = ((in.swiggy.android.discovery.datamanager.c) bVar).u();
            Integer num = this.p;
            int iIntValue = num != null ? num.intValue() : g();
            if (observableInt.b != iIntValue) {
                observableInt.f(iIntValue);
            }
            return zU;
        }
        boolean z = ((in.swiggy.android.discovery.datamanager.c) bVar).u() && this.f42213h && qVar.i() != null && (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar) || ((in.swiggy.android.dish.dishviewmodels.s.J(qVar) && !qVar.E()) || in.swiggy.android.dish.dishviewmodels.s.K(qVar)));
        Integer num2 = this.p;
        int iIntValue2 = num2 != null ? num2.intValue() : g();
        if (observableInt.b != iIntValue2) {
            observableInt.f(iIntValue2);
        }
        return z;
    }

    public final BottomBarEntity d(in.swiggy.android.discovery.dynamicbottombar.d dVar, String str) {
        dVar.getClass();
        ArrayList arrayListH = ((in.swiggy.android.discovery.datamanager.c) this.f42207a).h();
        if (arrayListH == null || arrayListH.isEmpty()) {
            return null;
        }
        if (str == null) {
            in.swiggy.android.discovery.usecases.q qVar = this.f42210e;
            str = qVar != null ? qVar.i() : null;
        }
        if (str == null) {
            str = "";
        }
        return (BottomBarEntity) CollectionsKt.W(dVar.a(str), arrayListH);
    }

    public final int e(int i2) {
        int i3 = this.o.b + i2;
        float fC = this.f42209d.c();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f42208c;
        return this.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) + ((bVar.u().z().intValue() + (((Number) this.s.getF87262a()).intValue() + (com.google.android.play.core.appupdate.b.Q(fC, bVar.f31949a) + i3))) - Math.abs(this.n.b));
    }

    public final int f() {
        Integer num = this.f42211f.f30305i;
        if ((num != null ? num.intValue() : 0) <= 0) {
            return g() + ((in.swiggy.android.commons.utils.contextservice.b) this.f42208c).u().z().intValue();
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int g() {
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) this.f42207a;
        if (!cVar.u()) {
            return 0;
        }
        Integer num = this.f42211f.f30305i;
        if ((num != null ? num.intValue() : 0) > 0) {
            int iIntValue = num != null ? num.intValue() : 0;
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f42208c).u().z();
            numZ.getClass();
            return iIntValue - numZ.intValue();
        }
        int i2 = in.swiggy.dls.componentkit.e.dls_ck_address_selector_item_height;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        int iN = kVar.n(i2);
        ArrayList arrayListH = cVar.h();
        if ((arrayListH != null ? arrayListH.size() : 0) > 1) {
            return kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp) + cVar.e() + iN;
        }
        return iN;
    }

    public final ObservableInt h() {
        return this.n;
    }

    public final void i(int i2, int i3, Function1 function1) {
        if (c() && !this.u) {
            ObservableInt observableInt = this.o;
            int iMin = Math.min(i2, observableInt.b) * (-1);
            in.swiggy.android.clusterwidget.masthead.b bVar = this.f42209d;
            BusinessLine businessLine = bVar.f31236e;
            BusinessLine businessLine2 = bVar.f31236e;
            BusinessLine businessLine3 = BusinessLine.Food;
            ObservableInt observableInt2 = this.n;
            if (businessLine != businessLine3) {
                observableInt2.f(iMin);
                if (businessLine2 == BusinessLine.Instamart) {
                    int iAbs = Math.abs(iMin);
                    int i4 = observableInt.b;
                    ObservableBoolean observableBoolean = this.w;
                    if (iAbs == i4) {
                        observableBoolean.f(true);
                    } else {
                        observableBoolean.f(false);
                    }
                }
                if (businessLine2 == BusinessLine.Dineout || businessLine2 == BusinessLine.Gifting) {
                    int i5 = observableInt2.b;
                    if (i5 == observableInt.b * (-1)) {
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(i3 < 0));
                        }
                    } else if (i5 == 0 && function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
            } else {
                int iIntValue = ((Number) this.s.getF87262a()).intValue() + com.google.android.play.core.appupdate.b.Q(bVar.c(), ((in.swiggy.android.commons.utils.contextservice.b) this.f42208c).f31949a) + observableInt.b;
                int i6 = observableInt.b;
                if (i6 < 0) {
                    i6 = 0;
                }
                Lazy lazy = this.f42215j;
                if (i2 == 0 && i3 == 0) {
                    observableInt2.f(0);
                } else if (i3 > 0) {
                    if (!((Boolean) lazy.getF87262a()).booleanValue()) {
                        i6 = iIntValue;
                    }
                    if (i2 < i6) {
                        observableInt2.f(i2 * (-1));
                    } else {
                        observableInt2.f(Math.max((Math.abs(i3) * (-1)) + observableInt2.b, i6 * (-1)));
                    }
                } else if (i3 == 0) {
                    if (i2 >= i6 && observableInt2.b == i6 * (-1)) {
                        return;
                    } else {
                        observableInt2.f(Math.max(i2 * (-1), i6 * (-1)));
                    }
                } else if (i2 <= i6) {
                    observableInt2.f(Math.min(i2 * (-1), 0));
                } else {
                    observableInt2.f(Math.min((i3 * (-1)) + observableInt2.b, i6 * (-1)));
                }
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    boolean z = i3 > 0;
                    int i7 = observableInt.b * (-1);
                    int i8 = observableInt2.b;
                    if (i8 == i7 && z) {
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    } else if (i8 != i7 || z) {
                        if (i8 == 0 && function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    } else if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                } else {
                    int i9 = observableInt2.b;
                    if (i9 == iIntValue * (-1)) {
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    } else if (observableInt.b * (-1) == i9) {
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    } else if (i9 == 0 && function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
            }
            m();
            b(iMin);
            j();
        }
    }

    public final void j() {
        if (this.f42209d.f31236e == BusinessLine.Instamart) {
            this.f42217l.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.i0.f57297a));
        }
    }

    public final ObservableBoolean k() {
        return this.w;
    }

    public final void l(boolean z) {
        this.u = z;
    }

    public final void m() {
        ObservableBoolean observableBoolean = this.v;
        boolean z = observableBoolean.b;
        boolean z2 = false;
        boolean z3 = ((double) this.n.b) <= ((double) (-this.o.b)) * 0.5d;
        if (c() && ((Boolean) this.f42215j.getF87262a()).booleanValue() && z3) {
            z2 = true;
        }
        if (z != z2) {
            observableBoolean.f(z2);
        }
    }
}
