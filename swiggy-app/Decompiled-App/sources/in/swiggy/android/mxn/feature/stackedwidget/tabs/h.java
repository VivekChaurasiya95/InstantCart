package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tab f59246a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f59247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f59249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f59250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f59251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f59252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f59253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeType f59254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f59256l;

    public h(Tab tab, boolean z, in.swiggy.android.mvvm.services.k kVar, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.commonsui.utils.dls.g gVar, Function1 function1, BusinessLine businessLine, boolean z2, ThemeType themeType) {
        tab.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f59246a = tab;
        this.b = kVar;
        this.f59247c = analyticsData;
        this.f59248d = aVar;
        this.f59249e = aVar2;
        this.f59250f = gVar;
        this.f59251g = function1;
        this.f59252h = businessLine;
        this.f59253i = z2;
        this.f59254j = themeType;
        this.f59255k = kVar.n(z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_8dp);
        this.f59256l = new ObservableBoolean(tab.isSelected());
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59246a;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        this.f59246a.setSelected(z);
        this.f59256l.f(z);
    }

    public final in.swiggy.dls.im.componentkit.stackedWidget.c a() {
        int i2;
        Tab tab = this.f59246a;
        boolean zIsSelected = tab.isSelected();
        int iF = in.swiggy.android.dlsutils.e.f(tab.getSelectedTextColor(), "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(iF, textColor);
        TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getUnselectedTextColor(), "button_background_primary"), textColor);
        String selectedBgColor = tab.getSelectedBgColor();
        String unselectedBgColor = tab.getUnselectedBgColor();
        String selectedBorderColor = tab.getSelectedBorderColor();
        ThemeType themeType = this.f59254j;
        int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        String strC = in.swiggy.android.dlsutils.a.c(selectedBorderColor, i2, new Function2() { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(this.f59245a.b.t(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        });
        if (strC == null) {
            strC = selectedBorderColor;
        }
        return new in.swiggy.dls.im.componentkit.stackedWidget.c(zIsSelected, textColorG, textColorG2, selectedBgColor, unselectedBgColor, strC, new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), this.f59249e, this.f59250f), new com.google.android.material.snackbar.e(this, 28), this.f59252h == BusinessLine.Dineout, this.f59253i, 0);
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59248d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f59247c;
    }
}
