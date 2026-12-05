package in.swiggy.android.searchcommons;

import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f63523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f63524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f63525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FilterUiType f63526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f63527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.reactivex.processors.c f63528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f63529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f63530k;

    public s(Function1 function1, ThemeType themeType) {
        themeType.getClass();
        this.f63523d = function1;
        this.f63524e = themeType;
        this.f63529j = new ArrayList();
        this.f63530k = new n();
    }

    public static void Z3(s sVar, List list, int i2, int i3, Integer num, int i4) {
        int i5 = (i4 & 2) != 0 ? 0 : i2;
        int i6 = (i4 & 4) != 0 ? 0 : i3;
        if ((i4 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        boolean z = (i4 & 16) == 0;
        boolean z2 = (i4 & 32) != 0;
        sVar.getClass();
        list.getClass();
        sVar.f63523d.invoke(new o(list, i5, i6, num2, z, z2, false, 64));
    }

    public static void i4(s sVar, boolean z) {
        p0.e(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.interfaces.c.class), sVar.T3() == FilterUiType.Old ? WidgetVariant.VARIANT_IM_SHIMMER_WITH_FILTERS : WidgetVariant.VARIANT_IM_SHIMMER_WITHOUT_FILTERS));
        List listY3 = sVar.Y3(z);
        sVar.W3().t(Integer.valueOf(sVar.U3()));
        sVar.f63523d.invoke(new o(listY3, 0, 0, null, false, false, false, 62));
    }

    public abstract void R3();

    public final void S3(String str, LinkedHashMap linkedHashMap) {
        in.swiggy.android.analytics.newrelic.b bVar = this.f63525f;
        if (bVar != null) {
            bVar.c(V3().d(in.swiggy.android.analytics.b.firebase_page_load_trace, str), linkedHashMap);
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final FilterUiType T3() {
        FilterUiType filterUiType = this.f63526g;
        if (filterUiType != null) {
            return filterUiType;
        }
        Intrinsics.l("filterUiType");
        throw null;
    }

    public final int U3() {
        int i2;
        ThemeType themeType = this.f63524e;
        int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return V3().t(in.swiggy.android.dls.f.colorBackgroundPrimary, i2);
    }

    public final in.swiggy.android.mvvm.services.k V3() {
        in.swiggy.android.mvvm.services.k kVar = this.f63527h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final io.reactivex.processors.c W3() {
        io.reactivex.processors.c cVar = this.f63528i;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("searchRecyclerViewBGColor");
        throw null;
    }

    public abstract List X3(HashMap map);

    public abstract List Y3(boolean z);

    public abstract void b4(int i2);

    public abstract void c4(in.swiggy.koordinates.core.e eVar);

    public abstract void d4(int i2);

    public void e4() {
        this.f63523d.invoke(new o(this.f63529j, 0, 0, null, false, false, false, 126));
    }

    public abstract void f4(int i2);

    public void g4(int i2) {
    }

    public final void h4(boolean z) {
        WidgetVariant widgetVariant;
        if (T3() == FilterUiType.Old) {
            widgetVariant = WidgetVariant.VARIANT_IM_SHIMMER_WITH_FILTERS;
        } else {
            widgetVariant = z ? WidgetVariant.VARIANT_IM_SHIMMER_WITH_FILTERS_COMPACT : WidgetVariant.VARIANT_IM_SHIMMER_WITHOUT_FILTERS;
        }
        List listX3 = X3(p0.e(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.interfaces.c.class), widgetVariant)));
        W3().t(Integer.valueOf(U3()));
        this.f63523d.invoke(new o(listX3, 0, 0, null, false, false, z, 62));
    }

    public void j4() {
        this.f63530k.f63499a = new io.reactivex.disposables.a();
    }

    public void k4() {
        this.f63530k.dispose();
    }

    public void a4(int i2, int i3) {
    }
}
