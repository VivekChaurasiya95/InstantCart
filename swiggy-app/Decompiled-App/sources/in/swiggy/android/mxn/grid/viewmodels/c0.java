package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59540a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.nativemxn.q f59541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f59543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f59546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f59547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f59548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f59549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59551m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final boolean v;
    public final Lazy w;
    public final Lazy x;

    public c0(SectionIntro sectionIntro, in.swiggy.android.commons.utils.contextservice.c cVar, int i2, BusinessLine businessLine, boolean z, ThemeType themeType, in.swiggy.android.mxn.grid.nativemxn.q qVar) {
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        LabelFont font2;
        DlsFontV2 dlsFontV2B1;
        TextStyleV2 textStyleV2L1;
        cVar.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f59540a = cVar;
        this.b = businessLine;
        this.f59541c = qVar;
        this.f59542d = z;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        this.f59543e = businessLine == businessLine2 ? themeType : null;
        TextInfoV2 text = sectionIntro.getText();
        String title = text != null ? text.getTitle() : null;
        this.f59544f = title == null ? "" : title;
        TextInfoV2 subText = sectionIntro.getSubText();
        String title2 = subText != null ? subText.getTitle() : null;
        this.f59545g = title2 == null ? "" : title2;
        TextInfoV2 text2 = sectionIntro.getText();
        this.f59546h = in.swiggy.android.dlsutils.e.c(text2 != null ? text2.getColor() : null, "text_color_high_emphasis");
        TextInfoV2 subText2 = sectionIntro.getSubText();
        this.f59547i = in.swiggy.android.dlsutils.e.c(subText2 != null ? subText2.getColor() : null, "text_color_high_emphasis");
        TextInfoV2 text3 = sectionIntro.getText();
        this.f59548j = (text3 == null || (font2 = text3.getFont()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) ? TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM : textStyleV2L1;
        TextInfoV2 subText3 = sectionIntro.getSubText();
        this.f59549k = (subText3 == null || (font = subText3.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2L0;
        PaddingInfo padding = sectionIntro.getPadding();
        this.f59550l = f(padding != null ? padding.getStart() : null, 16.0f);
        PaddingInfo padding2 = sectionIntro.getPadding();
        this.f59551m = f(padding2 != null ? padding2.getTop() : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        PaddingInfo padding3 = sectionIntro.getPadding();
        this.n = f(padding3 != null ? padding3.getEnd() : null, 12.0f);
        PaddingInfo padding4 = sectionIntro.getPadding();
        this.o = f(padding4 != null ? padding4.getBottom() : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ItemStyle dimension = sectionIntro.getDimension();
        Dimension width = dimension != null ? dimension.getWidth() : null;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        in.swiggy.android.commons.utils.j jVar = bVar.b;
        Integer numG = g(width, cVar, jVar.d(), jVar.c());
        int iIntValue = numG != null ? numG.intValue() : com.google.android.play.core.appupdate.b.Q(171.0f, bVar.f31949a);
        this.p = iIntValue;
        ItemStyle imageSize = sectionIntro.getImageSize();
        Integer numG2 = g(imageSize != null ? imageSize.getWidth() : null, cVar, iIntValue, jVar.c());
        this.q = numG2 != null ? numG2.intValue() : i2;
        ItemStyle imageSize2 = sectionIntro.getImageSize();
        Integer numG3 = g(imageSize2 != null ? imageSize2.getHeight() : null, cVar, iIntValue, jVar.c());
        this.r = numG3 != null ? numG3.intValue() : i2;
        String imageId = sectionIntro.getImageId();
        boolean z2 = false;
        boolean z3 = imageId == null || StringsKt.T(imageId);
        this.s = !z3;
        if (businessLine == businessLine2 && in.swiggy.android.menu.header.s.w(themeType)) {
            z2 = true;
        }
        this.t = z2;
        if (!z3) {
            bVar.o(8.0f);
        }
        String backgroundImageId = sectionIntro.getBackgroundImageId();
        String str = backgroundImageId != null ? backgroundImageId : "";
        this.u = str;
        this.v = !StringsKt.T(str);
        this.w = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(17, this, sectionIntro));
        this.x = LazyKt.lazy(new c(this, 3));
    }

    public static Integer g(Dimension dimension, in.swiggy.android.commons.utils.contextservice.c cVar, int i2, int i3) {
        Integer numValueOf;
        if (dimension != null) {
            if (dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                dimension = null;
            }
            if (dimension != null) {
                int i4 = b0.f59519a[dimension.getType().ordinal()];
                if (i4 == 1) {
                    return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(dimension.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
                }
                if (i4 == 2) {
                    switch (b0.b[dimension.getReference().ordinal()]) {
                        case 1:
                            numValueOf = Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                            break;
                        case 2:
                        case 3:
                            numValueOf = Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c());
                            break;
                        case 4:
                        case 5:
                            numValueOf = Integer.valueOf(i2);
                            break;
                        case 6:
                            numValueOf = Integer.valueOf(i3);
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                    if (numValueOf != null) {
                        return Integer.valueOf(kotlin.math.c.b(dimension.getValue() * numValueOf.intValue()));
                    }
                }
            }
        }
        return null;
    }

    public final int a() {
        return this.o;
    }

    public final int b() {
        return this.n;
    }

    public final int c() {
        return this.f59550l;
    }

    public final int d() {
        return this.f59551m;
    }

    public final int e() {
        return this.p;
    }

    public final int f(Float f2, float f3) {
        if (f2 != null) {
            f3 = f2.floatValue();
        }
        return com.google.android.play.core.appupdate.b.Q(f3, ((in.swiggy.android.commons.utils.contextservice.b) this.f59540a).f31949a);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
