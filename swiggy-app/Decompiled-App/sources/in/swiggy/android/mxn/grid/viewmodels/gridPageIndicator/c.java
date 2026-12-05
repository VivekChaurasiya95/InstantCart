package in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.tejas.commons.listing.grid.model.GridPageIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final ScrollBarStyling n = new ScrollBarStyling(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59597a;
    public final GridPageIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f59600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f59601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f59607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.view.pageIndicator.model.a f59608m;

    public c(int i2, GridPageIndicator gridPageIndicator, int i3, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, Map map) {
        cVar.getClass();
        aVar.getClass();
        this.f59597a = i2;
        this.b = gridPageIndicator;
        this.f59598c = cVar;
        this.f59599d = aVar;
        this.f59600e = map;
        this.f59601f = new ObservableBoolean(false);
        this.f59602g = i3 * 3;
        ScrollBarStyling scrollPadding = (gridPageIndicator == null || (scrollPadding = gridPageIndicator.getScrollPadding()) == null) ? n : scrollPadding;
        this.f59603h = b(scrollPadding.getPadding().getLeft());
        this.f59604i = b(scrollPadding.getPadding().getRight());
        this.f59605j = b(scrollPadding.getPadding().getTop());
        this.f59606k = b(scrollPadding.getPadding().getBottom() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? scrollPadding.getPadding().getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f59607l = gridPageIndicator != null ? Integer.valueOf(b(gridPageIndicator.getIndicatorHeight())) : null;
        if (gridPageIndicator != null) {
            b(gridPageIndicator.getIndicatorWidth());
        }
        this.f59608m = gridPageIndicator != null ? new in.swiggy.dls.componentkit.view.pageIndicator.model.a(gridPageIndicator.getPageCount(), gridPageIndicator.getIndicatorWidth(), gridPageIndicator.getIndicatorHeight(), gridPageIndicator.getIndicatorAnimationEnabled(), gridPageIndicator.getHasScrollStyling(), e.g(e.f(gridPageIndicator != null ? gridPageIndicator.getTextColor() : null, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS)) : null;
    }

    public static final void a(c cVar, String str, int i2) {
        Map mapL;
        in.swiggy.android.analytics.interfaces.a aVar = cVar.f59599d;
        Map map = cVar.f59600e;
        aVar.d(aVar.l("store-menu-instamart", str, "-", map != null ? (String) map.get("vposw") : null, (map == null || (mapL = p0.l(map, new Pair("scrollWindow", String.valueOf((i2 / cVar.f59602g) + 1)))) == null) ? map : mapL));
    }

    public final int b(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) this.f59598c).f31949a);
    }

    public final GridPageIndicator c() {
        return this.b;
    }

    public final ObservableBoolean d() {
        return this.f59601f;
    }

    public final void e(boolean z) {
        GridPageIndicator gridPageIndicator;
        this.f59601f.f((!z || (gridPageIndicator = this.b) == null || gridPageIndicator.getPageCount() == 0) ? false : true);
    }
}
