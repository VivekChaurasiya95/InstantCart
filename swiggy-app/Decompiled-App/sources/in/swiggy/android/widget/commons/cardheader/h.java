package in.swiggy.android.widget.commons.cardheader;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderIconConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HeaderWidgetEntity f69558a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f69559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f69560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f69561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f69562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LabelFont f69563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LabelFont f69564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f69566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f69567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f69568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LabelAlignment f69569m;
    public final boolean n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final TextColor v;
    public final TextColor w;

    public h(HeaderWidgetEntity headerWidgetEntity, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, String str, BusinessLine businessLine, ThemeType themeType) {
        int i2;
        HeaderIconConfig headerIconConfig;
        HeaderIconConfig headerIconConfig2;
        HeaderIconConfig headerIconConfig3;
        HeaderIconConfig headerIconConfig4;
        LabelFont subtitleTypography;
        LabelFont titleTypography;
        headerWidgetEntity.getClass();
        cVar.getClass();
        kVar.getClass();
        dVar.getClass();
        str.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f69558a = headerWidgetEntity;
        this.b = cVar;
        this.f69559c = businessLine;
        this.f69560d = themeType;
        this.f69561e = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        int iF = in.swiggy.android.dlsutils.e.f(headerWidgetEntity.getData().getBackgroundColor(), "button_background_primary");
        int i3 = in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = q.Theme_Swiggy_Dineout_Light;
        }
        this.f69562f = Integer.valueOf(kVar.t(iF, i2));
        HeaderStyling headerStyling = headerWidgetEntity.getData().getHeaderStyling();
        this.f69563g = (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null) ? LabelFont.V2HeaderH3BiggerBlack : titleTypography;
        HeaderStyling headerStyling2 = headerWidgetEntity.getData().getHeaderStyling();
        this.f69564h = (headerStyling2 == null || (subtitleTypography = headerStyling2.getSubtitleTypography()) == null) ? LabelFont.V2Body3NeutralMedium : subtitleTypography;
        this.f69565i = headerWidgetEntity.getData().getTitle();
        this.f69566j = com.google.android.play.core.appupdate.b.v0(headerWidgetEntity.getData().getSubtitle());
        this.f69567k = headerWidgetEntity.getData().getSubtitle();
        this.f69568l = new ObservableBoolean(false);
        HeaderStyling headerStyling3 = headerWidgetEntity.getData().getHeaderStyling();
        this.f69569m = headerStyling3 != null ? headerStyling3.getLabelAlignment() : null;
        HeaderStyling headerStyling4 = headerWidgetEntity.getData().getHeaderStyling();
        this.n = com.google.android.play.core.appupdate.b.v0((headerStyling4 == null || (headerIconConfig4 = headerStyling4.getHeaderIconConfig()) == null) ? null : headerIconConfig4.getHeadingPrefixIcon());
        Padding padding = headerWidgetEntity.getData().getPadding();
        padding = padding == null ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        float left = padding.getLeft();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.o = com.google.android.play.core.appupdate.b.Q(left, context);
        this.p = com.google.android.play.core.appupdate.b.Q(padding.getTop(), context);
        this.q = com.google.android.play.core.appupdate.b.Q(padding.getRight(), context);
        this.r = com.google.android.play.core.appupdate.b.Q(padding.getBottom(), context);
        HeaderStyling headerStyling5 = headerWidgetEntity.getData().getHeaderStyling();
        this.s = com.google.android.play.core.appupdate.b.v0((headerStyling5 == null || (headerIconConfig3 = headerStyling5.getHeaderIconConfig()) == null) ? null : headerIconConfig3.getHeadingSuffixIcon());
        HeaderStyling headerStyling6 = headerWidgetEntity.getData().getHeaderStyling();
        this.t = com.google.android.play.core.appupdate.b.v0((headerStyling6 == null || (headerIconConfig2 = headerStyling6.getHeaderIconConfig()) == null) ? null : headerIconConfig2.getSubHeadingPrefixIcon());
        HeaderStyling headerStyling7 = headerWidgetEntity.getData().getHeaderStyling();
        this.u = com.google.android.play.core.appupdate.b.v0((headerStyling7 == null || (headerIconConfig = headerStyling7.getHeaderIconConfig()) == null) ? null : headerIconConfig.getSubHeadingSuffixIcon());
        HeaderStyling headerStyling8 = headerWidgetEntity.getData().getHeaderStyling();
        this.v = in.swiggy.android.dlsutils.e.c(headerStyling8 != null ? headerStyling8.getTitleColor() : null, "text_color_highest_emphasis");
        HeaderStyling headerStyling9 = headerWidgetEntity.getData().getHeaderStyling();
        this.w = in.swiggy.android.dlsutils.e.c(headerStyling9 != null ? headerStyling9.getSubtitleColor() : null, "color_highlight");
    }
}
