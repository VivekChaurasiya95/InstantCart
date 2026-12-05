package in.swiggy.android.widget.commons;

import android.content.Context;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69514a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f69517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f69518f;

    public b(HeaderStyling headerStyling, in.swiggy.android.commons.utils.contextservice.c cVar) {
        Padding padding = headerStyling.getPadding();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float top = padding != null ? padding.getTop() : 0.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.f69514a = com.google.android.play.core.appupdate.b.Q(top, context);
        Padding padding2 = headerStyling.getPadding();
        this.b = com.google.android.play.core.appupdate.b.Q(padding2 != null ? padding2.getBottom() : 0.0f, context);
        Padding padding3 = headerStyling.getPadding();
        this.f69515c = com.google.android.play.core.appupdate.b.Q(padding3 != null ? padding3.getLeft() : 0.0f, context);
        Padding padding4 = headerStyling.getPadding();
        this.f69516d = com.google.android.play.core.appupdate.b.Q(padding4 != null ? padding4.getRight() : f2, context);
        this.f69517e = in.swiggy.android.dlsutils.e.c(headerStyling.getTitleColor(), "text_color_high_emphasis");
        LabelFont titleTypography = headerStyling.getTitleTypography();
        this.f69518f = new ObservableField(titleTypography == null ? LabelFont.DlsSubHeader1Bold : titleTypography);
    }
}
