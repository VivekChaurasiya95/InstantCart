package in.swiggy.android.mxn.feature.home.textbox;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public static final LabelFont w = LabelFont.DlsHeader4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeInfo f59045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThemeType f59046m;
    public final ObservableField n;
    public final String o;
    public final String p;
    public final LabelFont q;
    public final LabelFont r;
    public final TextColor s;
    public final TextColor t;
    public final boolean u;
    public final Integer v;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(in.swiggy.android.analytics.interfaces.a aVar, f fVar, String str, c cVar, ThemeInfo themeInfo, ThemeType themeType) {
        LabelFont subtitleTypography;
        LabelFont titleTypography;
        aVar.getClass();
        fVar.getClass();
        str.getClass();
        cVar.getClass();
        String title = fVar.getData().getTitle();
        super(aVar, "impression-text-box", title == null ? "-" : title, "-", "-", null, "", 9999);
        this.f59044k = str;
        this.f59045l = themeInfo;
        this.f59046m = themeType;
        this.n = new ObservableField(ThemeType.LIGHT);
        GridHeaderData data = fVar.getData();
        HeaderStyling headerStyling = fVar.getData().getHeaderStyling();
        this.o = data.getTitle();
        String subtitle = data.getSubtitle();
        this.p = subtitle;
        String titleColor = headerStyling != null ? headerStyling.getTitleColor() : null;
        String str2 = "text_color_highest_emphasis";
        int iF = e.f((titleColor == null || StringsKt.T(titleColor)) ? "text_color_highest_emphasis" : titleColor, "button_background_primary");
        String subtitleColor = headerStyling != null ? headerStyling.getSubtitleColor() : null;
        if (subtitleColor != null && !StringsKt.T(subtitleColor)) {
            str2 = subtitleColor;
        }
        int iF2 = e.f(str2, "button_background_primary");
        LabelFont labelFont = w;
        this.q = (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null) ? labelFont : titleTypography;
        if (headerStyling != null && (subtitleTypography = headerStyling.getSubtitleTypography()) != null) {
            labelFont = subtitleTypography;
        }
        this.r = labelFont;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.s = e.g(iF, textColor);
        this.t = e.g(iF2, textColor);
        this.u = !(subtitle == null || StringsKt.T(subtitle));
        this.v = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        ThemeType themeType = this.f59046m;
        if (themeType == null) {
            ThemeInfo themeInfo = this.f59045l;
            in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType2 = themeInfo != null ? themeInfo.getThemeType() : null;
            themeType = (themeType2 == null ? -1 : in.swiggy.android.mxn.utils.c.f60102a[themeType2.ordinal()]) == 2 ? ThemeType.DARK : ThemeType.LIGHT;
        }
        this.n.f(themeType);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f59044k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }
}
