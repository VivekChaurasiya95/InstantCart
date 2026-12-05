package in.swiggy.android.mxn.feature.home.textbox;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.mvvm.utils.d;
import in.swiggy.android.mvvm.utils.e;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.GridTextBox;
import in.swiggy.android.tejas.commons.listing.grid.model.TextBoxHeaderStyling;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public static final LabelFont x = LabelFont.DlsHeader4;
    public static final LabelFont y = LabelFont.DlsBody1Regular;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59049m;
    public final LabelFont n;
    public final TextColor o;
    public final String p;
    public final int q;
    public final TextColor r;
    public final TextStyle s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final e w;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(in.swiggy.android.analytics.interfaces.a aVar, h hVar, String str, int i2) {
        Integer maxLines;
        LabelFont textFontName;
        Integer maxLines2;
        aVar.getClass();
        hVar.getClass();
        str.getClass();
        String text = hVar.a().getText();
        super(aVar, "impression-text-box", text == null ? "-" : text, "-", "-", null, "", i2);
        this.f59047k = str;
        GridTextBox gridTextBoxA = hVar.a();
        TextBoxHeaderStyling headerStyling = hVar.a().getHeaderStyling();
        this.f59048l = gridTextBoxA.getText();
        this.f59049m = (headerStyling == null || (maxLines2 = headerStyling.getMaxLines()) == null) ? 1 : maxLines2.intValue();
        String textColor = headerStyling != null ? headerStyling.getTextColor() : null;
        int iF = in.swiggy.android.dlsutils.e.f((textColor == null || StringsKt.T(textColor)) ? "text_color_highest_emphasis" : textColor, "button_background_primary");
        this.n = (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null) ? x : textFontName;
        int iF2 = in.swiggy.android.dlsutils.e.f(headerStyling != null ? headerStyling.getTextColor() : null, "text_color_highest_emphasis");
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.o = in.swiggy.android.dlsutils.e.g(iF2, textColor2);
        TextBoxHeaderStyling subTextStyling = hVar.a().getSubTextStyling();
        String subText = gridTextBoxA.getSubText();
        this.p = subText == null ? "" : subText;
        this.q = (subTextStyling == null || (maxLines = subTextStyling.getMaxLines()) == null) ? 1 : maxLines.intValue();
        String textColor3 = subTextStyling != null ? subTextStyling.getTextColor() : null;
        int iF3 = in.swiggy.android.dlsutils.e.f((textColor3 == null || StringsKt.T(textColor3)) ? "text_color_high_emphasis" : textColor3, "button_background_primary");
        LabelFont textFontName2 = (subTextStyling == null || (textFontName2 = subTextStyling.getTextFontName()) == null) ? y : textFontName2;
        this.r = in.swiggy.android.dlsutils.e.g(iF3, textColor2);
        this.s = in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(textFontName2, null));
        TextBoxHeaderStyling headerStyling2 = hVar.a().getHeaderStyling();
        LabelAlignment alignment = headerStyling2 != null ? headerStyling2.getAlignment() : null;
        LabelAlignment labelAlignment = LabelAlignment.CenterAlignment;
        this.t = alignment == labelAlignment;
        TextBoxHeaderStyling subTextStyling2 = hVar.a().getSubTextStyling();
        this.u = (subTextStyling2 != null ? subTextStyling2.getAlignment() : null) == labelAlignment;
        this.v = Intrinsics.e(headerStyling != null ? Boolean.valueOf(headerStyling.getShowSeparator()) : null, Boolean.TRUE);
        this.w = new e(new d(iF, 28), new d(iF, 0));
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

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f59047k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }
}
