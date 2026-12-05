package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import android.content.Context;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderIconConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f46896a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f46898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f46899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f46901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f46902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f46903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f46904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CTA f46905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f46906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f46907m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final boolean q;
    public final String r;
    public final TextColor s;
    public final TextColor t;
    public final TextStyleV2 u;
    public final TextStyleV2 v;

    public b(HeaderWidgetEntity headerWidgetEntity, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function1) {
        Padding padding;
        String strB;
        LabelFont subtitleTypography;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        LabelFont titleTypography;
        DlsFontV2 dlsFontV2B1;
        TextStyleV2 textStyleV2L1;
        GridHeaderData data;
        HeaderStyling headerStyling;
        HeaderIconConfig headerIconConfig;
        CtaMetaInfo meta;
        GridHeaderData data2;
        Integer subtitleTopPadding;
        GridHeaderData data3;
        GridHeaderData data4;
        businessLine.getClass();
        cVar.getClass();
        this.f46896a = function1;
        GridHeaderData data5 = headerWidgetEntity != null ? headerWidgetEntity.getData() : null;
        HeaderStyling headerStyling2 = data5 != null ? data5.getHeaderStyling() : null;
        if (headerStyling2 == null || (padding = headerStyling2.getPadding()) == null) {
            padding = data5 != null ? data5.getPadding() : null;
        }
        String title = (headerWidgetEntity == null || (data4 = headerWidgetEntity.getData()) == null) ? null : data4.getTitle();
        title = title == null ? "" : title;
        this.b = title;
        String subtitle = (headerWidgetEntity == null || (data3 = headerWidgetEntity.getData()) == null) ? null : data3.getSubtitle();
        subtitle = subtitle == null ? "" : subtitle;
        this.f46897c = subtitle;
        boolean z = false;
        this.f46898d = (StringsKt.T(title) && StringsKt.T(subtitle)) ? false : true;
        this.f46899e = !StringsKt.T(subtitle);
        float fIntValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.f46900f = com.google.android.play.core.appupdate.b.Q(left, context);
        this.f46901g = com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getTop() : 0.0f, context);
        this.f46902h = com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getRight() : 0.0f, context);
        this.f46903i = com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getBottom() : 0.0f, context);
        if (headerStyling2 != null && (subtitleTopPadding = headerStyling2.getSubtitleTopPadding()) != null) {
            fIntValue = subtitleTopPadding.intValue();
        }
        this.f46904j = com.google.android.play.core.appupdate.b.Q(fIntValue, context);
        CTA action = (headerWidgetEntity == null || (data2 = headerWidgetEntity.getData()) == null) ? null : data2.getAction();
        this.f46905k = action;
        String ctaImage = (action == null || (meta = action.getMeta()) == null) ? null : meta.getCtaImage();
        ctaImage = ctaImage == null ? "" : ctaImage;
        String link = action != null ? action.getLink() : null;
        boolean z2 = link == null || StringsKt.T(link);
        this.f46906l = !z2;
        boolean zT = StringsKt.T(ctaImage);
        this.f46907m = !zT;
        this.n = (z2 && zT) ? false : true;
        if (!z2 && zT) {
            z = true;
        }
        this.o = z;
        String str = !StringsKt.T(ctaImage) ? ctaImage : null;
        if (str != null) {
            int iQ = com.google.android.play.core.appupdate.b.Q(12.0f, context);
            strB = in.swiggy.android.commons.utils.contextservice.c.b(iQ, iQ, 192, cVar, businessLine, str, false, true);
        } else {
            strB = null;
        }
        this.p = strB == null ? "" : strB;
        String subHeadingSuffixIcon = (headerWidgetEntity == null || (data = headerWidgetEntity.getData()) == null || (headerStyling = data.getHeaderStyling()) == null || (headerIconConfig = headerStyling.getHeaderIconConfig()) == null) ? null : headerIconConfig.getSubHeadingSuffixIcon();
        subHeadingSuffixIcon = subHeadingSuffixIcon == null ? "" : subHeadingSuffixIcon;
        this.q = !StringsKt.T(subHeadingSuffixIcon);
        String str2 = !StringsKt.T(subHeadingSuffixIcon) ? subHeadingSuffixIcon : null;
        String strB2 = str2 != null ? in.swiggy.android.commons.utils.contextservice.c.b(com.google.android.play.core.appupdate.b.Q(14.0f, context), -1, 192, cVar, businessLine, str2, false, true) : null;
        this.r = strB2 != null ? strB2 : "";
        this.s = in.swiggy.android.dlsutils.e.c(headerStyling2 != null ? headerStyling2.getTitleColor() : null, "text_color_highest_emphasis");
        this.t = in.swiggy.android.dlsutils.e.c(headerStyling2 != null ? headerStyling2.getSubtitleColor() : null, "text_color_low_emphasis");
        this.u = (headerStyling2 == null || (titleTypography = headerStyling2.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, DlsFontV2.V2Body1NeutralMedium)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) ? TextStyleV2.BODY1_NEUTRAL_MEDIUM : textStyleV2L1;
        this.v = (headerStyling2 == null || (subtitleTypography = headerStyling2.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, DlsFontV2.V2Body2NeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) ? TextStyleV2.BODY2_NEUTRAL_REGULAR : textStyleV2L0;
    }
}
