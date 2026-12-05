package in.swiggy.android.mxn.grid.viewmodels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {
    public static final ScrollBarStyling n = new ScrollBarStyling(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridScrollDotIndicator f59505a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f59509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference f59510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f59511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.view.dotIndicator.model.f f59516m;

    public a0(GridScrollDotIndicator gridScrollDotIndicator, in.swiggy.android.commons.utils.contextservice.c cVar, int i2, int i3, boolean z, boolean z2, boolean z3, Function2 function2) {
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar;
        cVar.getClass();
        this.f59505a = gridScrollDotIndicator;
        this.b = i2;
        this.f59506c = i3;
        this.f59507d = z;
        this.f59508e = z2;
        this.f59509f = function2;
        this.f59511h = new ObservableBoolean(false);
        ScrollBarStyling scrollPadding = (gridScrollDotIndicator == null || (scrollPadding = gridScrollDotIndicator.getScrollPadding()) == null) ? n : scrollPadding;
        this.f59512i = com.google.android.play.core.appupdate.b.Q(scrollPadding.getPadding().getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f59513j = com.google.android.play.core.appupdate.b.Q(scrollPadding.getPadding().getRight(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f59514k = com.google.android.play.core.appupdate.b.Q(scrollPadding.getPadding().getTop(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f59515l = com.google.android.play.core.appupdate.b.Q(scrollPadding.getPadding().getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        if (gridScrollDotIndicator != null) {
            int i4 = 56;
            fVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.f(i2, gridScrollDotIndicator.getWindowSize(), gridScrollDotIndicator.getDotSpacing(), Boolean.valueOf(gridScrollDotIndicator.getShowCount()), null, 10.0f, ((Number) function2.invoke(gridScrollDotIndicator.getTextColor(), -1)).intValue(), 0, new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) function2.invoke(gridScrollDotIndicator.getActiveColor(), -16777216)).intValue(), gridScrollDotIndicator.getActiveHeight(), 1.0f, i4), new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) function2.invoke(gridScrollDotIndicator.getInactiveColor(), -16777216)).intValue(), gridScrollDotIndicator.getInactiveMediumHeight(), 0.5f, i4), new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) function2.invoke(gridScrollDotIndicator.getInactiveColor(), -16777216)).intValue(), gridScrollDotIndicator.getInactiveSmallHeight(), 0.15f, i4), !z3, 144);
        } else {
            fVar = null;
        }
        this.f59516m = fVar;
    }

    public final in.swiggy.dls.common_component_kit.view.dotIndicator.model.f a() {
        return this.f59516m;
    }

    public final ObservableBoolean b() {
        return this.f59511h;
    }

    public final void c(boolean z) {
        this.f59511h.f(this.f59505a != null && this.f59508e && z);
    }

    public /* synthetic */ a0(GridScrollDotIndicator gridScrollDotIndicator, in.swiggy.android.commons.utils.contextservice.c cVar, int i2, boolean z, boolean z2) {
        this(gridScrollDotIndicator, cVar, i2, 1, z, true, z2, new in.swiggy.android.dosplitbill.presentation.ui.c(20));
    }
}
