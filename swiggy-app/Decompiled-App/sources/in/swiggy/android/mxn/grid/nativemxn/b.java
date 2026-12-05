package in.swiggy.android.mxn.grid.nativemxn;

import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59431a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f59432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59436g;

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    public b(GridHeaderData gridHeaderData, in.swiggy.android.commons.utils.contextservice.c cVar) {
        Padding padding;
        String title;
        HeaderStyling headerStyling;
        HeaderStyling headerStyling2;
        LabelFont titleTypography;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        HeaderStyling headerStyling3;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
        cVar.getClass();
        textStyleV2.getClass();
        if (gridHeaderData == null || (headerStyling3 = gridHeaderData.getHeaderStyling()) == null || (padding = headerStyling3.getPadding()) == null) {
            padding = gridHeaderData != null ? gridHeaderData.getPadding() : null;
        }
        if (gridHeaderData != null && (title = gridHeaderData.getTitle()) != null) {
            title = StringsKt.T(title) ? null : title;
            title = title == null ? "" : title;
        }
        this.f59431a = title;
        if (gridHeaderData != null && (headerStyling2 = gridHeaderData.getHeaderStyling()) != null && (titleTypography = headerStyling2.getTitleTypography()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) != null && (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) != null) {
            textStyleV2 = textStyleV2L0;
        }
        this.b = textStyleV2;
        this.f59432c = in.swiggy.android.dlsutils.e.c((gridHeaderData == null || (headerStyling = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling.getTitleColor(), "text_color_high_emphasis");
        this.f59433d = in.swiggy.android.swiggylynx.utils.f.J(cVar, padding != null ? Float.valueOf(padding.getLeft()) : null);
        this.f59434e = in.swiggy.android.swiggylynx.utils.f.J(cVar, padding != null ? Float.valueOf(padding.getTop()) : null);
        this.f59435f = in.swiggy.android.swiggylynx.utils.f.J(cVar, padding != null ? Float.valueOf(padding.getRight()) : null);
        this.f59436g = in.swiggy.android.swiggylynx.utils.f.J(cVar, padding != null ? Float.valueOf(padding.getBottom()) : null);
    }
}
