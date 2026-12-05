package in.swiggy.android.widget.primaryfilters;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.collection.y;
import in.swiggy.android.food.pageviewmodels.m;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.listingkit.handlers.c;
import in.swiggy.android.listingkit.interfaces.i;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.widget.clustercard.h;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.primaryfilters.internal.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends d implements j, s, i {
    public static boolean O;
    public final ObservableBoolean A;
    public final h B;
    public final in.swiggy.android.feature.listing.decorations.a C;
    public final int D;
    public final int E;
    public List F;
    public List G;
    public final f H;
    public final in.swiggy.android.widget.commons.i I;
    public final ObservableBoolean J;
    public final in.swiggy.android.widget.commons.i K;
    public final Lazy L;
    public final Handler M;
    public boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.d f76408a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f76410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f76411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewType f76412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f76413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f76414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f76415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f76417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f76418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f76419m;
    public final ObservableInt n;
    public final FacetAnimationType o;
    public boolean p;
    public final boolean q;
    public final ObservableInt r;
    public int s;
    public int t;
    public boolean u;
    public y v;
    public m w;
    public m x;
    public WeakReference y;
    public boolean z;

    public b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, c cVar2, ViewType viewType, in.swiggy.android.commons.utils.a aVar2, int i2, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences) {
        ThemeInfo defaultMode;
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        viewType.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        this.f76408a = dVar;
        this.b = analyticsData;
        this.f76409c = aVar;
        this.f76410d = kVar;
        this.f76411e = cVar2;
        this.f76412f = viewType;
        this.f76413g = iFeatureFlags;
        this.f76414h = sharedPreferences;
        this.f76415i = dVar.a().d();
        in.swiggy.android.widget.primaryfilters.internal.j jVar = new in.swiggy.android.widget.primaryfilters.internal.j(analyticsData, cVar, kVar, aVar, dVar.a().l(), this.f76411e, viewType, (viewType == ViewType.VIEW_TYPE_TABBED_UI || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_TICK || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) && (dVar.a().b() == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION || dVar.a().b() == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP), aVar2, i2);
        WidgetTheme widgetThemeM = dVar.a().m();
        this.f76416j = (widgetThemeM == null || (defaultMode = widgetThemeM.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor();
        this.f76417k = kVar.a(in.swiggy.android.commonsui.ui.f.white);
        l0 l0Var = new l0(23);
        Lazy lazy = p.f32020a;
        this.f76418l = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) l0Var);
        this.f76419m = new ObservableInt(0);
        this.n = new ObservableInt(0);
        FacetAnimationType facetAnimationTypeB = dVar.a().b();
        this.o = facetAnimationTypeB;
        this.q = facetAnimationTypeB == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION || facetAnimationTypeB == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP || facetAnimationTypeB == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER;
        this.r = new ObservableInt(-1);
        this.t = -1;
        this.A = new ObservableBoolean(false);
        int i3 = 2;
        this.B = new h(this, i3);
        float left = dVar.a().l().getLeft();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        Context context = bVar.f31949a;
        this.C = new in.swiggy.android.feature.listing.decorations.a(com.google.android.play.core.appupdate.b.Q(left, context), com.google.android.play.core.appupdate.b.Q(dVar.a().g(), context), com.google.android.play.core.appupdate.b.Q(dVar.a().l().getRight(), context), i3);
        bVar.o(dVar.a().l().getLeft());
        this.D = com.google.android.play.core.appupdate.b.Q(dVar.a().l().getTop(), context);
        bVar.o(dVar.a().l().getRight());
        this.E = com.google.android.play.core.appupdate.b.Q(dVar.a().l().getBottom(), context);
        this.F = jVar.a(dVar, true);
        this.G = jVar.a(dVar, false);
        this.H = new f(this.F, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        SeparatorConfig separatorConfigI = dVar.a().i();
        this.I = new in.swiggy.android.widget.commons.i(separatorConfigI != null ? separatorConfigI.getTop() : null, cVar);
        this.J = new ObservableBoolean(false);
        SeparatorConfig separatorConfigI2 = dVar.a().i();
        this.K = new in.swiggy.android.widget.commons.i(separatorConfigI2 != null ? separatorConfigI2.getBottom() : null, cVar);
        this.L = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 9));
        this.M = new Handler(Looper.getMainLooper());
    }

    public final void F0(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof e) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e) it.next()).f76431f = this.f76411e;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.i
    public final void H(boolean z) {
        boolean z2 = this.q;
        ObservableBoolean observableBoolean = this.J;
        if (z2) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(z);
        }
    }

    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.e I0() {
        Object next;
        Iterator it = this.f76408a.a().c().iterator();
        while (it.hasNext()) {
            next = it.next();
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) next;
            if (eVar.c() && eVar.p()) {
                return (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) next;
            }
        }
        next = null;
        return (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) next;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f A[RETURN] */
    public final boolean K0() {
        for (Object obj : this.f76408a.a().c()) {
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj;
            if (eVar.c() && eVar.p()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final void M0(float f2) {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.primaryfilters.internal.a) it.next()).J0(f2);
        }
    }

    public final void P0(List list, boolean z, boolean z2) {
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.widget.primaryfilters.internal.a aVar = (in.swiggy.android.widget.primaryfilters.internal.a) it.next();
            if ((aVar instanceof e) && ((e) aVar).f76427a.p()) {
                break;
            } else {
                i2++;
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            in.swiggy.android.widget.primaryfilters.internal.a aVar2 = (in.swiggy.android.widget.primaryfilters.internal.a) next;
            if ((aVar2 instanceof e) && ((e) aVar2).f76427a.p()) {
                break;
            }
        }
        in.swiggy.android.widget.primaryfilters.internal.a aVar3 = (in.swiggy.android.widget.primaryfilters.internal.a) next;
        if (aVar3 != null) {
            e eVar = (e) aVar3;
            eVar.S = z;
            eVar.T = true;
        }
        boolean z3 = this.F.size() > list.size();
        this.F = list;
        F0(list);
        ObservableBoolean observableBoolean = this.A;
        if (z2) {
            observableBoolean.f(true);
            observableBoolean.b();
            return;
        }
        this.z = z3;
        if (this.p) {
            this.p = false;
        } else {
            ObservableInt observableInt = this.r;
            observableInt.f(i2);
            observableInt.b();
        }
        FacetAnimationType facetAnimationType = FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION;
        FacetAnimationType facetAnimationType2 = this.o;
        if (facetAnimationType2 == facetAnimationType || facetAnimationType2 == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP) {
            observableBoolean.f(true);
            observableBoolean.b();
        }
    }

    public final void Q0(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar) {
        eVar.getClass();
        Iterator it = this.F.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.widget.primaryfilters.internal.a aVar = (in.swiggy.android.widget.primaryfilters.internal.a) it.next();
            if (aVar instanceof e ? ((e) aVar).f76427a.p() : false) {
                break;
            } else {
                i2++;
            }
        }
        Object obj = null;
        in.swiggy.android.widget.primaryfilters.internal.a aVar2 = i2 >= 0 && i2 < this.F.size() ? (in.swiggy.android.widget.primaryfilters.internal.a) this.F.get(i2) : null;
        for (Object obj2 : this.F) {
            in.swiggy.android.widget.primaryfilters.internal.a aVar3 = (in.swiggy.android.widget.primaryfilters.internal.a) obj2;
            if (aVar3 instanceof e ? Intrinsics.e(((e) aVar3).f76427a.g(), eVar.g()) : false) {
                obj = obj2;
                break;
            }
        }
        in.swiggy.android.widget.primaryfilters.internal.a aVar4 = (in.swiggy.android.widget.primaryfilters.internal.a) obj;
        if (aVar2 != null && (aVar2 instanceof e)) {
            e eVar2 = (e) aVar2;
            TextColor textColorE = eVar2.e();
            eVar2.f76427a.q(false);
            eVar2.r(textColorE);
        }
        if (aVar4 == null || !(aVar4 instanceof e)) {
            return;
        }
        if (aVar2 != null && (aVar2 instanceof e) && Intrinsics.e(((e) aVar2).f76427a.g(), ((e) aVar4).f76427a.g())) {
            return;
        }
        e eVar3 = (e) aVar4;
        eVar3.f76427a.q(true);
        eVar3.a();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String strValueOf;
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        Integer position2 = analyticsData.getPosition();
        if (position2 == null || (strValueOf = String.valueOf(position2.intValue())) == null) {
            strValueOf = "-";
        }
        this.f76409c.a(this.f76409c.s(screenName, impressionObjectName, value, iIntValue, strValueOf, analyticsData.getExtraData()));
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        this.v = null;
        this.w = null;
        this.x = null;
        this.M.removeCallbacksAndMessages(null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        ThemeInfo defaultMode;
        ThemeType themeType;
        WidgetTheme widgetThemeM = this.f76408a.a().m();
        return (widgetThemeM == null || (defaultMode = widgetThemeM.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType;
    }
}
