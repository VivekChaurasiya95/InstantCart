package in.swiggy.android.widget.primaryfilters.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextDecoration;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.o;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.textview.y;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.PrimaryFacetTextInfoTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class c extends e {
    public static final List Y1 = a0.j("#33FF5200", "00FF5200");
    public static final List Z1 = a0.j("#FFFFE1D2", "00FFE1D2");
    public final ObservableInt A0;
    public final ObservableField A1;
    public final ObservableInt C0;
    public final ObservableField C1;
    public final ObservableField T1;
    public final ObservableField U1;
    public final ObservableField V1;
    public final ObservableBoolean W1;
    public final Drawable X1;
    public final ObservableInt c1;
    public final ObservableField e1;
    public final ObservableBoolean g1;
    public final ObservableBoolean p1;
    public final ObservableInt x1;
    public final ObservableBoolean y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, boolean z4, int i4, String str, String str2, in.swiggy.android.commons.utils.a aVar2, int i5, WidgetTheme widgetTheme, boolean z5) {
        int iIntValue;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        super(eVar, cVar, kVar, aVar, i2, i3, cVar2, analyticsData, z, z2, z3, z4, i4, str, str2, aVar2, i5, widgetTheme, z5);
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar2.getClass();
        ObservableField observableField = this.x;
        if (z3) {
            Integer num = (Integer) observableField.b;
            iIntValue = (num != null ? num.intValue() : 0) + 22;
        } else {
            Integer num2 = (Integer) observableField.b;
            iIntValue = (num2 != null ? num2.intValue() : 0) + 10;
        }
        this.A0 = new ObservableInt(iIntValue);
        this.C0 = new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        this.c1 = new ObservableInt(o(eVar.p()));
        this.e1 = new ObservableField(w(eVar.p()));
        this.g1 = new ObservableBoolean(eVar.p());
        this.p1 = new ObservableBoolean(eVar.p() && z2);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
        appTypeA.getClass();
        this.x1 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(kVar.s(appTypeA == AppType.Toing ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_0dp), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        this.y1 = new ObservableBoolean(eVar.m() != null);
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM = eVar.m();
        String text = primaryFacetTextInfoTagM != null ? primaryFacetTextInfoTagM.getText() : null;
        this.A1 = new ObservableField(text == null ? "" : text);
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM2 = eVar.m();
        LabelFont font = primaryFacetTextInfoTagM2 != null ? primaryFacetTextInfoTagM2.getFont() : null;
        this.C1 = new ObservableField((font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.CAPTION_NEUTRAL_BLACK : textStyleV2L0);
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM3 = eVar.m();
        String textColor = primaryFacetTextInfoTagM3 != null ? primaryFacetTextInfoTagM3.getTextColor() : null;
        this.T1 = new ObservableField((textColor == null || StringsKt.T(textColor)) ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(textColor, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM4 = eVar.m();
        this.U1 = new ObservableField(primaryFacetTextInfoTagM4 != null ? primaryFacetTextInfoTagM4.getBackgroundColor() : null);
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM5 = eVar.m();
        this.V1 = new ObservableField(primaryFacetTextInfoTagM5 != null ? primaryFacetTextInfoTagM5.getBorderColor() : null);
        this.W1 = new ObservableBoolean(false);
        this.X1 = kVar.f(in.swiggy.android.widgets.primaryfilters.c.ic_pc_filter_placeholder);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final void a() {
        boolean z = this.f76434i;
        ObservableBoolean observableBoolean = this.p1;
        observableBoolean.f(z);
        observableBoolean.b();
        m().f(o(true));
        this.I.f(d());
        this.K.f(f());
        this.O.f(e());
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.o;
        AppType appTypeA = dVar.a();
        appTypeA.getClass();
        AppType appType = AppType.Toing;
        this.L.f(appTypeA != appType);
        AppType appTypeA2 = dVar.a();
        appTypeA2.getClass();
        this.M.f(appTypeA2 != appType);
        this.N.f(false);
        this.g1.f(true);
        this.e1.f(w(true));
        this.U = false;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final q d() {
        String strO;
        TextStyleV2 textStyleV2;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        if (eVar.n().length() > 15) {
            strO = eVar.n().substring(0, 12).concat("...");
        } else {
            strO = androidx.camera.camera2.internal.l.o(eVar.n(), eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD ? " " : "");
        }
        if (this.r) {
            textStyleV2 = eVar.p() ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_REGULAR;
        } else {
            textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        }
        return new q(a0.l(new o(strO, new y(textStyleV2, f(), TextDecoration.NONE, false))), 6);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final TextColor e() {
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        if (!eVar.p()) {
            return v();
        }
        String strL = eVar.l();
        if (StringsKt.T(strL)) {
            strL = null;
        }
        if (strL == null) {
            strL = "primary";
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strL, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final TextColor f() {
        if (this.f76435j) {
            return v();
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        if (!eVar.p()) {
            return v();
        }
        String strL = eVar.l();
        if (StringsKt.T(strL)) {
            strL = null;
        }
        if (strL == null) {
            strL = "primary";
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strL, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final ObservableInt g() {
        return this.C0;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final ObservableInt h() {
        return this.A0;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final int i() {
        this.f76427a.p();
        return (int) (((double) this.w) * 0.79d);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final Drawable j() {
        return this.X1;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public ObservableInt m() {
        return this.c1;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public int o(boolean z) {
        if (z && this.f76436k) {
            return in.swiggy.android.widgets.primaryfilters.c.in_half_card_rounded_gradient_background;
        }
        if (z) {
            return in.swiggy.android.widgets.primaryfilters.c.rounded_gradient_background;
        }
        return 0;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final int p() {
        this.f76427a.p();
        return (int) (((double) this.v) * 0.79d);
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final void r(TextColor textColor) {
        textColor.getClass();
        ObservableBoolean observableBoolean = this.p1;
        observableBoolean.f(false);
        observableBoolean.b();
        m().f(o(false));
        this.I.f(d());
        this.K.f(f());
        this.L.f(false);
        this.M.f(false);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.o).a();
        appTypeA.getClass();
        this.N.f(appTypeA != AppType.Toing);
        this.O.f(textColor);
        this.g1.f(false);
        this.e1.f(w(false));
        this.S = false;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final void s() {
        this.g1.f(true);
        this.f76427a.q(true);
        u();
        m().f(o(true));
        this.e1.f(w(true));
        this.I.f(d());
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e
    public final void t() {
        this.g1.f(false);
        this.f76427a.q(false);
        u();
        m().f(o(false));
        this.e1.f(w(false));
        this.I.f(d());
    }

    public final TextColor v() {
        String strO = this.f76427a.o();
        if (StringsKt.T(strO)) {
            strO = null;
        }
        if (strO == null) {
            strO = "text_color_med_emphasis";
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strO, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public final LayerDrawable w(boolean z) {
        int[] iArr;
        int[] iArr2;
        float fS;
        int i2;
        int i3;
        int i4;
        int i5;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        in.swiggy.android.tejas.commons.gradient.b bVarF = eVar.f();
        List listA = bVarF != null ? bVarF.a() : null;
        if (listA == null) {
            listA = EmptyList.f87280a;
        }
        in.swiggy.android.commons.utils.a aVar = this.o;
        int i6 = 0;
        if (z) {
            boolean zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a());
            List list = Z1;
            iArr = zH0 ? new int[]{in.swiggy.android.foodcartcommons.services.c.N((String) list.get(0), 0), in.swiggy.android.foodcartcommons.services.c.N((String) list.get(0), 0)} : new int[]{in.swiggy.android.foodcartcommons.services.c.N((String) list.get(0), 0), in.swiggy.android.foodcartcommons.services.c.N((String) list.get(1), 0)};
        } else {
            iArr = new int[]{0, 0};
        }
        in.swiggy.android.tejas.commons.gradient.b bVarK = eVar.k();
        List listA2 = bVarK != null ? bVarK.a() : null;
        if (listA2 == null) {
            listA2 = EmptyList.f87280a;
        }
        if (z) {
            boolean zH1 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a());
            List list2 = Y1;
            iArr2 = zH1 ? new int[]{in.swiggy.android.foodcartcommons.services.c.N((String) list2.get(0), 0), in.swiggy.android.foodcartcommons.services.c.N((String) list2.get(0), 0)} : new int[]{in.swiggy.android.foodcartcommons.services.c.N((String) list2.get(0), 0), in.swiggy.android.foodcartcommons.services.c.N((String) list2.get(1), 0)};
        } else {
            iArr2 = new int[]{0, 0};
        }
        in.swiggy.android.tejas.commons.gradient.b bVarF2 = eVar.f();
        GradientDrawable.Orientation orientationA = in.swiggy.android.tejas.commons.gradient.c.a(bVarF2 != null ? bVarF2.b() : null);
        in.swiggy.android.tejas.commons.gradient.b bVarK2 = eVar.k();
        GradientDrawable.Orientation orientationA2 = in.swiggy.android.tejas.commons.gradient.c.a(bVarK2 != null ? bVarK2.b() : null);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA.getClass();
        int i7 = appTypeA == AppType.Toing ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_12dp;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
        List list3 = listA;
        ArrayList arrayList = new ArrayList(b0.q(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue = ((Number) obj).intValue();
            if ((iIntValue != 0) | (iIntValue != -1)) {
                arrayList2.add(obj);
            }
        }
        List list4 = listA2;
        ArrayList arrayList3 = new ArrayList(b0.q(list4, 10));
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it2.next(), 0)));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            int iIntValue2 = ((Number) obj2).intValue();
            if ((iIntValue2 != -1) | (iIntValue2 != 0)) {
                arrayList4.add(obj2);
            }
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList2);
        int[] iArrD1 = CollectionsKt.D0(arrayList4);
        try {
            fS = this.f76428c.s(i7) / ((in.swiggy.android.commons.utils.contextservice.b) cVar).t();
        } catch (Exception unused) {
            fS = 12.0f;
        }
        int iT = (int) (((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * 1.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        try {
            gradientDrawable.setOrientation(orientationA2);
            if (!z) {
                i5 = i6;
                gradientDrawable.setColor(i5);
                break;
            }
            int length = iArr2.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    i5 = i6;
                    gradientDrawable.setColor(i5);
                    break;
                }
                if (iArr2[i8] != -1) {
                    if (arrayList4.isEmpty() || iArrD1.length < 2) {
                        iArrD1 = iArr2;
                    }
                    gradientDrawable.setColors(iArrD1);
                    i5 = 0;
                    break;
                }
                i8++;
                i6 = 0;
            }
            gradientDrawable.setShape(i5);
            gradientDrawable.setCornerRadius(((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * fS);
        } catch (Exception unused2) {
            int length2 = iArr2.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length2) {
                    i2 = 0;
                    gradientDrawable.setColor(0);
                    break;
                }
                if (iArr2[i9] != -1) {
                    gradientDrawable.setColors(iArr2);
                    i2 = 0;
                    break;
                }
                i9++;
            }
            gradientDrawable.setShape(i2);
            gradientDrawable.setCornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        try {
            gradientDrawable2.setOrientation(orientationA);
            if (z) {
                int length3 = iArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length3) {
                        if (arrayList2.isEmpty() || iArrD0.length < 2) {
                            gradientDrawable2.setColors(iArr);
                        } else {
                            gradientDrawable2.setColors(iArrD0);
                        }
                        i4 = 0;
                    } else if (iArr[i10] == -1) {
                        i4 = 0;
                        gradientDrawable2.setColor(0);
                    } else {
                        i10++;
                    }
                }
            } else {
                i4 = 0;
                gradientDrawable2.setColor(0);
            }
            gradientDrawable2.setShape(i4);
            gradientDrawable2.setCornerRadius(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fS - 0.5f) * ((in.swiggy.android.commons.utils.contextservice.b) cVar).t());
        } catch (Exception unused3) {
            int length4 = iArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length4) {
                    i3 = 0;
                    gradientDrawable2.setColor(0);
                    break;
                }
                if (iArr[i11] != -1) {
                    gradientDrawable2.setColors(iArr);
                    i3 = 0;
                    break;
                }
                i11++;
            }
            gradientDrawable2.setShape(i3);
            gradientDrawable2.setCornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
        try {
            layerDrawable.setLayerInset(1, iT, iT, iT, iT);
        } catch (Exception unused4) {
            layerDrawable.setLayerInset(1, iT, iT, iT, iT);
        }
        return layerDrawable;
    }

    public /* synthetic */ c(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, int i4, String str, String str2, in.swiggy.android.commons.utils.a aVar2, int i5, WidgetTheme widgetTheme, int i6) {
        this(eVar, cVar, kVar, aVar, i2, i3, cVar2, analyticsData, z, z2, (i6 & 1024) != 0 ? false : z3, (i6 & Barcode.FORMAT_PDF417) == 0, i4, str, str2, aVar2, i5, widgetTheme, false);
    }
}
