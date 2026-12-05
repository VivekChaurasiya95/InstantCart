package in.swiggy.android.feature.search.facets;

import android.content.SharedPreferences;
import androidx.databinding.ObservableInt;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_tooltip_kit.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50290a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f50290a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        in.swiggy.android.smart_filters.localsearch.c cVar;
        in.swiggy.android.smart_filters.localsearch.b bVar;
        in.swiggy.android.food.pageviewmodels.d dVar;
        in.swiggy.android.viewmodels.j jVar;
        int i2 = this.f50290a;
        boolean z = false;
        f fVar = this.b;
        switch (i2) {
            case 0:
                f fVar2 = this.b;
                AnalyticsData analyticsDataL = fVar2.l();
                if (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) {
                    screenName = "explore";
                }
                in.swiggy.android.mvvm.services.k kVarH1 = fVar2.h1();
                IFeatureFlags iFeatureFlagsR0 = fVar2.R0();
                SharedPreferences sharedPreferencesI1 = fVar2.i1();
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(fVar2.Q0(), false, null, null, false, false, 511);
                AnalyticsData analyticsDataL2 = fVar2.l();
                CardFacetViewModel$filterDelegateViewModel$2$1 cardFacetViewModel$filterDelegateViewModel$2$1 = new CardFacetViewModel$filterDelegateViewModel$2$1(1, fVar2, f.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/SearchFilterTooltipDelegateViewModel$Companion$SearchFilterTooltipSupportedWidgetEvent;)V", 0);
                c0 c0Var = fVar2.s;
                if (c0Var != null) {
                    return new x0(screenName, kVarH1, iFeatureFlagsR0, sharedPreferencesI1, aVarB, analyticsDataL2, cardFacetViewModel$filterDelegateViewModel$2$1, c0Var.g());
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 1:
                in.swiggy.android.smart_filters.localsearch.c cVar2 = fVar.w;
                if (cVar2 != null) {
                    cVar2.f64492k = true;
                }
                ArrayList arrayList = fVar.u;
                if (!arrayList.isEmpty() && (cVar = fVar.w) != null && (bVar = cVar.f64485d) != null) {
                    ArrayList arrayList2 = bVar.f64484e;
                    in.swiggy.localsearch.text.d dVar2 = bVar.f64483d;
                    if (dVar2 != null) {
                        dVar2.b();
                    }
                    bVar.f64483d = null;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                return Unit.f87273a;
            case 2:
                Iterator<T> it = fVar.U.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof p)) {
                        i3++;
                    }
                }
                if (i3 >= 0 && (dVar = fVar.r) != null && ((Boolean) dVar.invoke(Integer.valueOf(i3))).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                in.swiggy.android.smart_filters.localsearch.c cVar3 = fVar.w;
                if (cVar3 != null) {
                    cVar3.R3();
                }
                in.swiggy.android.smart_filters.g gVar = fVar.q;
                if (gVar != null) {
                    gVar.g();
                }
                return Unit.f87273a;
            case 4:
                return new ObservableInt(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            case 5:
                in.swiggy.android.smart_filters.localsearch.c cVar4 = fVar.w;
                if (cVar4 != null) {
                    cVar4.f64492k = true;
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.smart_filters.j jVar2 = fVar.o;
                if (jVar2 != null && (jVar = jVar2.f64472i) != null) {
                    jVar.f68491d.invoke();
                }
                return Unit.f87273a;
            case 7:
                return new ObservableInt(fVar.h1().n(fVar.T0() == FilterUiType.New ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_8dp));
            case 8:
                return new v(fVar.i1(), fVar.R0(), fVar.Q0());
            case 9:
                return new ObservableInt(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 10:
                return new ObservableInt(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            case 11:
                return new ObservableInt(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
            case 12:
                return new ObservableInt(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            default:
                return Boolean.valueOf(com.facebook.appevents.j.O(fVar.i1().getString("hi_led_filter_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
        }
    }
}
