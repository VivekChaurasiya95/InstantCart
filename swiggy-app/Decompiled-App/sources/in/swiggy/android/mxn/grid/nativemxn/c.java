package in.swiggy.android.mxn.grid.nativemxn;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59437a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f59441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59448m;
    public final GradientStyle n;
    public final int o;
    public final int p;
    public final in.swiggy.android.mxn.e q;
    public final in.swiggy.android.mxn.c r;
    public final ThemeType s;
    public final Lazy t;

    public c(GridLayout gridLayout, in.swiggy.android.commons.utils.contextservice.c cVar) {
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        ThemeType themeType;
        WidgetBorderStyle borderStyle;
        ContainerStyle containerStyle;
        CornerRadius containerCornerRadius;
        ContainerStyle containerStyle2;
        ContainerStyle containerStyle3;
        String containerColor;
        ContainerStyle containerStyle4;
        cVar.getClass();
        in.swiggy.android.mxn.c cVarT = null;
        Padding widgetPadding = gridLayout != null ? gridLayout.getWidgetPadding() : null;
        Padding containerPadding = (gridLayout == null || (containerStyle4 = gridLayout.getContainerStyle()) == null) ? null : containerStyle4.getContainerPadding();
        this.f59437a = com.facebook.appevents.internal.e.Q(gridLayout != null ? gridLayout.getBackgroundColor() : null, 0);
        this.b = in.swiggy.android.swiggylynx.utils.f.J(cVar, widgetPadding != null ? Float.valueOf(widgetPadding.getLeft()) : null);
        this.f59438c = in.swiggy.android.swiggylynx.utils.f.J(cVar, widgetPadding != null ? Float.valueOf(widgetPadding.getTop()) : null);
        this.f59439d = in.swiggy.android.swiggylynx.utils.f.J(cVar, widgetPadding != null ? Float.valueOf(widgetPadding.getRight()) : null);
        this.f59440e = in.swiggy.android.swiggylynx.utils.f.J(cVar, widgetPadding != null ? Float.valueOf(widgetPadding.getBottom()) : null);
        this.f59441f = (gridLayout == null || (containerStyle3 = gridLayout.getContainerStyle()) == null || (containerColor = containerStyle3.getContainerColor()) == null) ? null : Integer.valueOf(com.facebook.appevents.internal.e.Q(containerColor, 0));
        this.f59442g = in.swiggy.android.swiggylynx.utils.f.J(cVar, containerPadding != null ? Float.valueOf(containerPadding.getTop()) : null);
        this.f59443h = in.swiggy.android.swiggylynx.utils.f.J(cVar, containerPadding != null ? Float.valueOf(containerPadding.getBottom()) : null);
        this.f59444i = in.swiggy.android.swiggylynx.utils.f.J(cVar, gridLayout != null ? Float.valueOf(gridLayout.getLineSpacing()) : null);
        this.f59445j = in.swiggy.android.swiggylynx.utils.f.J(cVar, containerPadding != null ? Float.valueOf(containerPadding.getLeft()) : null);
        this.f59446k = in.swiggy.android.swiggylynx.utils.f.J(cVar, containerPadding != null ? Float.valueOf(containerPadding.getRight()) : null);
        this.f59447l = in.swiggy.android.swiggylynx.utils.f.J(cVar, gridLayout != null ? Float.valueOf(gridLayout.getItemSpacing()) : null);
        this.f59448m = gridLayout != null ? gridLayout.getRows() : 0;
        if (gridLayout != null) {
            gridLayout.getColumns();
        }
        GradientStyle gradientStyle = (gridLayout == null || (containerStyle2 = gridLayout.getContainerStyle()) == null) ? null : containerStyle2.getGradientStyle();
        this.n = gradientStyle;
        this.o = in.swiggy.android.swiggylynx.utils.f.J(cVar, gradientStyle != null ? Float.valueOf(gradientStyle.getHeight()) : null);
        this.p = in.swiggy.android.swiggylynx.utils.f.J(cVar, gradientStyle != null ? Float.valueOf(gradientStyle.getWidth()) : null);
        this.q = (gridLayout == null || (containerStyle = gridLayout.getContainerStyle()) == null || (containerCornerRadius = containerStyle.getContainerCornerRadius()) == null) ? null : coil3.svg.internal.a.U(containerCornerRadius, cVar);
        if (gridLayout != null && (borderStyle = gridLayout.getBorderStyle()) != null) {
            cVarT = coil3.svg.internal.a.T(borderStyle, cVar);
        }
        this.r = cVarT;
        this.s = (gridLayout == null || (widgetTheme = gridLayout.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType;
        this.t = LazyKt.lazy(new in.swiggy.android.mxn.bindingadapters.x(this, 17));
    }
}
