package in.swiggy.android.viewmodels;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.filterchip.active.LabelAnimationType;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.view.filtergroup.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.view.filtergroup.a, u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.b f68447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f68449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.a f68451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f68452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FilterUiType f68453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f68454m;
    public final BusinessLine n;
    public final ThemeCategories o;
    public final String p;
    public final AnalyticsData q;
    public final Function1 r;
    public final String s;
    public final Integer t;
    public final Function0 u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public boolean x;
    public final String y;

    public /* synthetic */ a(String str, boolean z, in.swiggy.android.dls.filterchip.a aVar, String str2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.dls.a aVar3, boolean z2, FilterUiType filterUiType, String str3, BusinessLine businessLine, ThemeCategories themeCategories, String str4, AnalyticsData analyticsData2, in.swiggy.android.widget.inlineFilters.viewmodels.e eVar, String str5, Integer num, Function0 function0, int i2) {
        this(str, z, aVar, str2, analyticsData, aVar2, aVar3, z2, filterUiType, (i2 & 512) != 0 ? "" : str3, businessLine, (i2 & Barcode.FORMAT_PDF417) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories, (i2 & 4096) != 0 ? null : str4, (i2 & 8192) != 0 ? null : analyticsData2, (i2 & 16384) != 0 ? null : eVar, (32768 & i2) != 0 ? null : str5, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : num, function0);
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final boolean E3() {
        return this.w.b;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final void L() {
        this.w.f(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010 A[PHI: r0
  0x0010: PHI (r0v6 android.view.View) = (r0v1 android.view.View), (r0v1 android.view.View), (r0v8 android.view.View) binds: [B:57:0x00f5, B:59:0x00fb, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    public final in.swiggy.android.dls.filterchip.active.c R3(Context context) {
        View view;
        View view2;
        int i2;
        int i3;
        context.getClass();
        Function1 function1 = this.r;
        if (function1 == null || (view = (View) function1.invoke(context)) == null) {
            view = null;
            String str = this.f68448g;
            FilterUiType filterUiType = this.f68453l;
            if (str == null || str.length() == 0 || str.equals("0")) {
                String str2 = this.p;
                if (str2 == null || str2.length() == 0) {
                    view2 = view;
                } else {
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(filterUiType == FilterUiType.New ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_20dp);
                    DLSLottieAnimationView dLSLottieAnimationView = new DLSLottieAnimationView(context, null, 0, 6, null);
                    dLSLottieAnimationView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                    dLSLottieAnimationView.setAnimationFromUrl(str2);
                    dLSLottieAnimationView.setRepeatCount(0);
                    dLSLottieAnimationView.setPadding(0, context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1dp), 0, 0);
                    dLSLottieAnimationView.setProgress(1.0f);
                    view2 = dLSLottieAnimationView;
                }
            } else {
                ThemeCategories themeCategories = ThemeCategories.THEME_GOURMET;
                ThemeCategories themeCategories2 = this.o;
                LinearLayout linearLayout = new LinearLayout(new ContextThemeWrapper(context, themeCategories2 == themeCategories ? q.Theme_Swiggy_Storefront_Gourmet_Dark : q.Theme_Swiggy_Storefront_Dark));
                BusinessLine businessLine = BusinessLine.Instamart;
                BusinessLine businessLine2 = this.n;
                if (businessLine2 == businessLine || businessLine2 == BusinessLine.Gifting) {
                    i2 = filterUiType == FilterUiType.New ? in.swiggy.android.filters.e.filter_count_background_compact_im : in.swiggy.android.filters.e.filter_count_background_im;
                } else {
                    i2 = filterUiType == FilterUiType.New ? in.swiggy.android.filters.e.filter_count_background_compact : in.swiggy.android.filters.e.filter_count_background;
                }
                linearLayout.setBackground(context.getDrawable(i2));
                Resources resources = context.getResources();
                FilterUiType filterUiType2 = FilterUiType.New;
                int dimensionPixelSize2 = resources.getDimensionPixelSize(filterUiType == filterUiType2 ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_20dp);
                linearLayout.setPadding(0, context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1dp), 0, 0);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
                linearLayout.setGravity(17);
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                Context context2 = linearLayout.getContext();
                context2.getClass();
                if (themeCategories2 == themeCategories) {
                    i3 = q.Theme_Swiggy_Storefront_Gourmet_Dark;
                } else {
                    businessLine2.getClass();
                    if (businessLine2 == businessLine) {
                        i3 = q.Theme_Swiggy_Instamart_Light;
                    } else if (businessLine2 == BusinessLine.Dineout) {
                        ThemeType themeType = ThemeType.DINEOUT_LIGHT;
                        themeType.getClass();
                        int i4 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                        if (i4 != 1) {
                            i3 = i4 != 2 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i3 = q.Theme_Swiggy_Dineout_Light;
                        }
                    } else {
                        i3 = q.Theme_Swiggy_Storefront_Light;
                    }
                }
                DlsTextView dlsTextView = new DlsTextView(new ContextThemeWrapper(context2, i3), null, 2, null);
                dlsTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                dlsTextView.setTextColor(textColor);
                if (filterUiType == filterUiType2) {
                    dlsTextView.setTextStyle(TextStyle.CAPTION_TEXT);
                } else {
                    dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_REGULAR);
                }
                dlsTextView.setText(str);
                linearLayout.addView(dlsTextView);
                view2 = linearLayout;
            }
        } else {
            view2 = view;
        }
        in.swiggy.android.dls.a aVar = this.f68451j;
        ObservableField observableField = this.v;
        String str3 = this.f68445d;
        return new in.swiggy.android.dls.filterchip.active.c(str3, this.f68446e, this.f68447f, view2, aVar, observableField, str3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f68450i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f68449h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.x) {
            return;
        }
        this.x = true;
        AnalyticsData analyticsData = this.q;
        if (analyticsData == null) {
            analyticsData = this.f68449h;
        }
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryActiveButtonViewModel$onImpression$1(this, analyticsData, null), 2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        Function0 function0 = this.u;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public a(String str, boolean z, in.swiggy.android.dls.filterchip.b bVar, String str2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.dls.a aVar2, boolean z2, FilterUiType filterUiType, String str3, BusinessLine businessLine, ThemeCategories themeCategories, String str4, AnalyticsData analyticsData2, Function1 function1, String str5, Integer num, Function0 function0) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        filterUiType.getClass();
        str3.getClass();
        businessLine.getClass();
        themeCategories.getClass();
        this.f68445d = str;
        this.f68446e = z;
        this.f68447f = bVar;
        this.f68448g = str2;
        this.f68449h = analyticsData;
        this.f68450i = aVar;
        this.f68451j = aVar2;
        this.f68452k = z2;
        this.f68453l = filterUiType;
        this.f68454m = str3;
        this.n = businessLine;
        this.o = themeCategories;
        this.p = str4;
        this.q = analyticsData2;
        this.r = function1;
        this.s = str5;
        this.t = num;
        this.u = function0;
        this.v = new ObservableField(LabelAnimationType.INVALID);
        this.w = new ObservableBoolean(true);
        this.y = str3;
    }
}
