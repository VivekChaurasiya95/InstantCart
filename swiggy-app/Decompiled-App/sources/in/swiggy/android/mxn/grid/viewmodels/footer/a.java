package in.swiggy.android.mxn.grid.viewmodels.footer;

import android.util.DisplayMetrics;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {
    public final LabelSpacing A;
    public final LabelSpacing B;
    public final Lazy C;
    public final boolean D;
    public final in.swiggy.android.listingkit.model.a E;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f59588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.c f59589m;
    public final String n;
    public final SearchLabel o;
    public final AnalyticsData p;
    public final boolean q;
    public final boolean r;
    public final float s;
    public final float t;
    public final float u;
    public final LabelFont v;
    public final TextColor w;
    public final String x;
    public final int y;
    public final LabelFont z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FooterEntity footerEntity, String str, in.swiggy.android.analytics.interfaces.a aVar, c cVar, in.swiggy.android.mxn.grid.basevm.c cVar2, String str2) {
        LabelFont fontName;
        String text;
        LabelEntity label;
        LabelEntity label2;
        super(aVar, "impression-grid-collection-see-more", null, str, "click-grid-collection-see-more", null, str, 0);
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        str2.getClass();
        this.f59587k = aVar;
        this.f59588l = cVar;
        this.f59589m = cVar2;
        this.n = str2;
        SearchLabel data = (footerEntity == null || (label2 = footerEntity.getLabel()) == null) ? null : label2.getData();
        this.o = data;
        this.p = (footerEntity == null || (label = footerEntity.getLabel()) == null) ? null : label.getAnalyticsData();
        this.q = data != null;
        this.r = false;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.s = data != null ? data.getFontSize() : 0.0f;
        this.t = data != null ? M0(data.getFontSize()) : 0.0f;
        LabelSpacing labelSpacing = (data == null || (labelSpacing = data.getMargin()) == null) ? new LabelSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : labelSpacing;
        this.u = data != null ? M0(data.getLineSpacing()) : 0.0f;
        LabelSpacing labelSpacing2 = (data == null || (labelSpacing2 = data.getPadding()) == null) ? new LabelSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : labelSpacing2;
        this.v = LabelFont.DlsHeader5;
        this.w = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        this.x = (data == null || (text = data.getText()) == null) ? "" : text;
        if (data != null) {
            data.getMaxLines();
        }
        this.y = data != null ? data.getTextColor() : -16777216;
        this.z = (data == null || (fontName = data.getFontName()) == null) ? LabelFont.Regular : fontName;
        this.A = new LabelSpacing(M0(labelSpacing.getLeft()), M0(labelSpacing.getRight()), M0(labelSpacing.getTop()), M0(labelSpacing.getBottom()));
        this.B = new LabelSpacing(M0(labelSpacing2.getLeft()), M0(labelSpacing2.getRight()), M0(labelSpacing2.getTop()), M0(labelSpacing2.getBottom()));
        this.C = LazyKt.lazy(new x(this, 19));
        this.D = (data != null ? data.getAlignment() : null) == LabelAlignment.CenterAlignment;
        this.E = new in.swiggy.android.listingkit.model.a(data != null ? M0(data.getBorderRadius()) : f2, data != null ? data.getBackgroundColor() : 0, data != null ? data.getBorderColor() : 0, data != null ? (int) M0(data.getBorderWidth()) : 0);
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

    public final float M0(float f2) {
        return ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) this.f59588l).u().f12685c).density * f2;
    }

    public final boolean P0() {
        return this.q;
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
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59587k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }
}
