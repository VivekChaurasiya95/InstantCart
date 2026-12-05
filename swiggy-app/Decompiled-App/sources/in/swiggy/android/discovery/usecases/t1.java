package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.navigation.k2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.instamart.pathways.model.LoaderAnimationStats;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayMasthead;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 extends in.swiggy.android.mvvm.aarch.a {
    public in.swiggy.android.discovery.pageviewmodels.e A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public boolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public final ObservableBoolean G;
    public final Lazy H;
    public final Lazy I;
    public boolean J;
    public Function0 K;
    public in.swiggy.android.discovery.overlay.a L;
    public boolean M;
    public final Lazy N;
    public final ObservableField O;
    public boolean P;
    public boolean Q;
    public Map R;
    public final r1 S;
    public Integer T;
    public final Lazy U;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f42968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f42969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.pagination.d f42970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.usecase.a f42971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.i f42972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f42973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f42974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SharedPreferences f42975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function2 f42976m;
    public final MediatorLiveData n;
    public final in.swiggy.android.discovery.pageviewmodels.f0 o;
    public final dagger.a p;
    public final in.swiggy.android.mxn.grid.viewmodels.utils.a q;
    public y0 r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final in.swiggy.android.mndutils.theming.f u;
    public final a0 v;
    public final HashMap w;
    public in.swiggy.android.mxn.instamart.pathways.g x;
    public final LinkedHashMap y;
    public final ObservableField z;

    public t1(in.swiggy.android.mvvm.services.k kVar, q qVar, ObservableArrayList observableArrayList, in.swiggy.android.pagination.d dVar, in.swiggy.android.clusterwidget.usecase.a aVar, in.swiggy.android.clusterwidget.masthead.i iVar, in.swiggy.android.repositories.interfaces.a aVar2, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, d0 d0Var, MediatorLiveData mediatorLiveData, in.swiggy.android.discovery.pageviewmodels.f0 f0Var, dagger.a aVar3, in.swiggy.android.mxn.grid.viewmodels.utils.a aVar4, y0 y0Var, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, in.swiggy.android.mndutils.theming.f fVar, a0 a0Var) {
        qVar.getClass();
        observableArrayList.getClass();
        dVar.getClass();
        aVar.getClass();
        iVar.getClass();
        iFeatureFlags.getClass();
        d0Var.getClass();
        mediatorLiveData.getClass();
        f0Var.getClass();
        aVar3.getClass();
        aVar4.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        this.f42967d = kVar;
        this.f42968e = qVar;
        this.f42969f = observableArrayList;
        this.f42970g = dVar;
        this.f42971h = aVar;
        this.f42972i = iVar;
        this.f42973j = aVar2;
        this.f42974k = iFeatureFlags;
        this.f42975l = sharedPreferences;
        this.f42976m = d0Var;
        this.n = mediatorLiveData;
        this.o = f0Var;
        this.p = aVar3;
        this.q = aVar4;
        this.r = y0Var;
        this.s = observableBoolean;
        this.t = observableBoolean2;
        this.u = fVar;
        this.v = a0Var;
        this.w = new HashMap();
        this.y = new LinkedHashMap();
        this.z = new ObservableField();
        final int i2 = 0;
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableBoolean(false);
        ObservableBoolean observableBoolean3 = new ObservableBoolean(false);
        this.G = observableBoolean3;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.o1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                t1 t1Var = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp));
                    case 1:
                        return new in.swiggy.android.mxn.instamart.pathways.e(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 1);
                    case 2:
                        return new in.swiggy.android.tejas.feature.instamart.pathways.model.b(-1, true, LoaderAnimationStats.INVALID, ((in.swiggy.android.repositories.saveablecontexts.f) t1Var.f42973j).T() ? defpackage.w.D("Hello ", ((in.swiggy.android.dataencryption.userdetails.g) t1Var.p.get()).e(), "!") : t1Var.f42967d.getString(in.swiggy.android.nux_kit.c.hi_there_text), "Shop everything, groceries to gadgets in minutes!", "https://instamart-media-assets.swiggy.com/kirti/pathwayOnboardingMain.lottie");
                    default:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, t1Var.f42974k.getValue("android_im_pathway_theme_drop_visibility_v2"), false);
                }
            }
        });
        final int i3 = 1;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.o1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                t1 t1Var = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp));
                    case 1:
                        return new in.swiggy.android.mxn.instamart.pathways.e(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 1);
                    case 2:
                        return new in.swiggy.android.tejas.feature.instamart.pathways.model.b(-1, true, LoaderAnimationStats.INVALID, ((in.swiggy.android.repositories.saveablecontexts.f) t1Var.f42973j).T() ? defpackage.w.D("Hello ", ((in.swiggy.android.dataencryption.userdetails.g) t1Var.p.get()).e(), "!") : t1Var.f42967d.getString(in.swiggy.android.nux_kit.c.hi_there_text), "Shop everything, groceries to gadgets in minutes!", "https://instamart-media-assets.swiggy.com/kirti/pathwayOnboardingMain.lottie");
                    default:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, t1Var.f42974k.getValue("android_im_pathway_theme_drop_visibility_v2"), false);
                }
            }
        });
        this.J = true;
        final int i4 = 2;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.o1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                t1 t1Var = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp));
                    case 1:
                        return new in.swiggy.android.mxn.instamart.pathways.e(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 1);
                    case 2:
                        return new in.swiggy.android.tejas.feature.instamart.pathways.model.b(-1, true, LoaderAnimationStats.INVALID, ((in.swiggy.android.repositories.saveablecontexts.f) t1Var.f42973j).T() ? defpackage.w.D("Hello ", ((in.swiggy.android.dataencryption.userdetails.g) t1Var.p.get()).e(), "!") : t1Var.f42967d.getString(in.swiggy.android.nux_kit.c.hi_there_text), "Shop everything, groceries to gadgets in minutes!", "https://instamart-media-assets.swiggy.com/kirti/pathwayOnboardingMain.lottie");
                    default:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, t1Var.f42974k.getValue("android_im_pathway_theme_drop_visibility_v2"), false);
                }
            }
        });
        this.N = lazy;
        this.O = new ObservableField();
        this.Q = true;
        boolean zB = in.swiggy.android.discovery.utils.g.b(sharedPreferences, iFeatureFlags);
        this.D = zB;
        if (zB) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new k2(true, (in.swiggy.android.tejas.feature.instamart.pathways.model.b) lazy.getF87262a(), new in.swiggy.android.discovery.pageviewmodels.z(14))));
        }
        String value = iFeatureFlags.getValue("im_home_appbar_snap");
        observableBoolean3.f(com.facebook.appevents.j.O(value == null ? "true" : value, false));
        this.S = new r1(this, i2);
        final int i5 = 3;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.usecases.o1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                t1 t1Var = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp));
                    case 1:
                        return new in.swiggy.android.mxn.instamart.pathways.e(t1Var.f42967d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 1);
                    case 2:
                        return new in.swiggy.android.tejas.feature.instamart.pathways.model.b(-1, true, LoaderAnimationStats.INVALID, ((in.swiggy.android.repositories.saveablecontexts.f) t1Var.f42973j).T() ? defpackage.w.D("Hello ", ((in.swiggy.android.dataencryption.userdetails.g) t1Var.p.get()).e(), "!") : t1Var.f42967d.getString(in.swiggy.android.nux_kit.c.hi_there_text), "Shop everything, groceries to gadgets in minutes!", "https://instamart-media-assets.swiggy.com/kirti/pathwayOnboardingMain.lottie");
                    default:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, t1Var.f42974k.getValue("android_im_pathway_theme_drop_visibility_v2"), false);
                }
            }
        });
    }

    public static boolean U3(String str, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof in.swiggy.android.clusterwidget.k) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.clusterwidget.k) it.next()).P0(str)) {
                return true;
            }
        }
        return false;
    }

    public final void R3() {
        int iIntValue;
        ObservableArrayList observableArrayList = this.f42969f;
        if (CollectionsKt.firstOrNull(observableArrayList) instanceof in.swiggy.android.discovery.viewmodels.p) {
            return;
        }
        in.swiggy.android.discovery.pageviewmodels.f0 f0Var = this.o;
        boolean zC = f0Var.c();
        Lazy lazy = this.H;
        if (!zC) {
            observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(((Number) lazy.getF87262a()).intValue(), 0));
            return;
        }
        Integer num = this.T;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iIntValue2 = ((Number) lazy.getF87262a()).intValue() + f0Var.o.b;
            Integer num2 = (Integer) f0Var.f42216k.getF87262a();
            num2.getClass();
            iIntValue = iIntValue2 + num2.intValue();
        }
        observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(iIntValue, 0));
    }

    public final void S3(in.swiggy.android.mxn.instamart.pathways.g gVar) {
        ThemeType themeType;
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar = gVar.S3().f59898d;
        in.swiggy.android.tejas.feature.home.model.pageconfig.l themeDrop = aVar.a().getThemeDrop();
        in.swiggy.android.mndutils.theming.f fVar = this.u;
        if (themeDrop == null) {
            if (fVar != null) {
                fVar.f57454c[2] = null;
                fVar.g(fVar.b(), false, true);
                return;
            }
            return;
        }
        PathwayMasthead backgroundMasthead = aVar.a().getBackgroundMasthead();
        if (backgroundMasthead == null || (themeType = backgroundMasthead.getThemeType()) == null) {
            themeType = ThemeType.THEME_TYPE_LIGHT;
        }
        BottomBarItemThemeConfig bottomBarItemThemeConfigG = com.google.android.gms.ads.y.G(aVar.a());
        if (fVar != null) {
            fVar.f57454c[2] = new in.swiggy.android.mndutils.theming.c(null, bottomBarItemThemeConfigG, themeType);
            fVar.g(fVar.b(), false, true);
        }
    }

    public final void T3(int i2, ArrayList arrayList) {
        if (this.x != null) {
            Integer numValueOf = Integer.valueOf(i2);
            HashMap map = this.w;
            ArrayList arrayList2 = (ArrayList) map.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            if (arrayList2.isEmpty()) {
                e4();
                d4();
            }
            arrayList2.addAll(arrayList);
            map.put(Integer.valueOf(i2), arrayList2);
            W3(i2);
        }
        if (this.x == null && this.D) {
            V3();
        }
    }

    public final void V3() {
        this.D = false;
        this.n.setValue(new in.swiggy.android.commons.utils.l(new k2(false, in.swiggy.android.tejas.feature.instamart.pathways.model.b.a((in.swiggy.android.tejas.feature.instamart.pathways.model.b) this.N.getF87262a(), LoaderAnimationStats.INVALID), new in.swiggy.android.discovery.pageviewmodels.z(15))));
    }

    public final void W3(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.y;
        List<q1> list = (List) linkedHashMap.get(numValueOf);
        if (list == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.w.get(Integer.valueOf(i2));
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList = this.f42969f;
        }
        linkedHashMap.remove(Integer.valueOf(i2));
        for (q1 q1Var : list) {
            y0 y0Var = this.r;
            if (y0Var != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).s5(q1Var.b, q1Var.f42954a, arrayList);
            }
        }
    }

    public final int X3() {
        ObservableInt observableInt;
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.x;
        if (gVar == null || (observableInt = gVar.f59919l) == null) {
            return 0;
        }
        return observableInt.b;
    }

    public final ObservableBoolean Y3() {
        return this.B;
    }

    public final void Z3(String str) {
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.x;
        if (gVar != null) {
            gVar.U3(str);
        }
    }

    public final void a4(boolean z) {
        if (z) {
            return;
        }
        c4();
        ObservableArrayList observableArrayList = this.f42969f;
        Iterator<T> it = observableArrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.p) {
                break;
            } else {
                i2++;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
        }
    }

    public final HashMap b4() {
        Map<String, String> mapC;
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.x;
        if (gVar == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            AnalyticsData analyticsData = gVar.S3().f59901g;
            if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                mapC = kotlin.collections.p0.c();
            }
            String str = mapC.get("pathwayTabVal");
            if (str != null) {
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c4() {
        ObservableInt observableInt;
        this.f42968e.o = null;
        this.w.clear();
        this.y.clear();
        in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) this.z.b;
        if (kVar != null) {
            kVar.S = null;
        }
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.x;
        if (gVar != null && (observableInt = gVar.f59919l) != null) {
            observableInt.y3(this.S);
        }
        this.x = null;
        this.B.f(false);
    }

    public final void d4() {
        boolean zC = this.o.c();
        in.swiggy.android.clusterwidget.usecase.a aVar = this.f42971h;
        if (!zC) {
            aVar.f31291a.f(200);
            aVar.b.f(264);
            return;
        }
        ObservableInt observableInt = aVar.f31291a;
        Integer num = this.T;
        observableInt.f(num != null ? num.intValue() : 0);
        ObservableInt observableInt2 = aVar.b;
        Integer num2 = this.T;
        observableInt2.f((num2 != null ? num2.intValue() : 0) + 64);
    }

    public final void e4() {
        if (this.x != null) {
            in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) this.z.b;
            if (kVar != null) {
                kVar.u1(false);
            }
            this.f42972i.G(true);
        }
    }

    public final void f4() {
        y0 y0Var;
        in.swiggy.android.clusterwidget.masthead.i iVar;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        ObservableArrayList observableArrayList;
        int iX3 = X3();
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.x;
        in.swiggy.android.mvvm.base.a aVar = (gVar == null || (observableArrayList = gVar.f59918k) == null) ? null : (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iX3, observableArrayList);
        in.swiggy.android.mxn.instamart.pathways.d dVar = aVar instanceof in.swiggy.android.mxn.instamart.pathways.d ? (in.swiggy.android.mxn.instamart.pathways.d) aVar : null;
        if (dVar != null) {
            y0 y0Var2 = this.r;
            if (y0Var2 != null) {
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var2;
                y yVar = kVar.L3;
                if (yVar != null && (cVarF4 = yVar.f4()) != null) {
                    cVarF4.b(true);
                }
                y yVar2 = kVar.L3;
                if (yVar2 != null && (iVar = yVar2.f43020l) != null) {
                    iVar.d(true);
                }
            }
            if (dVar.U3() == null || (y0Var = this.r) == null) {
                return;
            }
            ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).S3(dVar.U3());
        }
    }
}
