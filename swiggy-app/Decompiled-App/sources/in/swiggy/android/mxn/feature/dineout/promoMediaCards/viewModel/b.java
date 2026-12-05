package in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel;

import android.content.Context;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.viewmodels.address.e;
import in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.f;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MediaCardDetailsDataModel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIconStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.commons.d;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCardDetailsDataModel f58635a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f58637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f58638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f58639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f58641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f58642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f58643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f58644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f58645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f58646m;
    public final float n;
    public final float o;
    public final float p;
    public final boolean q;
    public final String r;
    public final int s;
    public final ObservableField t;
    public final float u;
    public final int v;
    public final in.swiggy.android.listingkit.analytics.c w;
    public final f x;

    public b(MediaCardDetailsDataModel mediaCardDetailsDataModel, int i2, int i3, c cVar, BusinessLine businessLine, in.swiggy.android.analytics.interfaces.a aVar, String str, Integer num, e eVar) {
        BorderStyleV2 borderStyle;
        BorderStyleV2 borderStyle2;
        OverlayIconStyle iconStyle;
        Dimension height;
        OverlayIconStyle iconStyle2;
        Dimension width;
        String imageId;
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        CornerRadius cornerRadius3;
        CornerRadius cornerRadius4;
        String id;
        Dimension height2;
        Dimension width2;
        String color;
        String color2;
        LabelFont font;
        LabelFont font2;
        cVar.getClass();
        businessLine.getClass();
        aVar.getClass();
        str.getClass();
        this.f58635a = mediaCardDetailsDataModel;
        int iQ = i2;
        this.b = iQ;
        int iQ2 = i3;
        this.f58636c = iQ2;
        this.f58637d = cVar;
        this.f58638e = eVar;
        TextInfoV2 primaryInfo = mediaCardDetailsDataModel.getPrimaryInfo();
        String title = primaryInfo != null ? primaryInfo.getTitle() : null;
        String str2 = title == null ? "" : title;
        this.f58639f = str2;
        TextInfoV2 secondaryInfo = mediaCardDetailsDataModel.getSecondaryInfo();
        String title2 = secondaryInfo != null ? secondaryInfo.getTitle() : null;
        this.f58640g = title2 == null ? "" : title2;
        TextInfoV2 primaryInfo2 = mediaCardDetailsDataModel.getPrimaryInfo();
        this.f58641h = i.l0(in.swiggy.android.instamart_widgets.di.b.b0((primaryInfo2 == null || (font2 = primaryInfo2.getFont()) == null) ? LabelFont.V2Subheading1NeutralMedium : font2, null));
        TextInfoV2 secondaryInfo2 = mediaCardDetailsDataModel.getSecondaryInfo();
        this.f58642i = i.l0(in.swiggy.android.instamart_widgets.di.b.b0((secondaryInfo2 == null || (font = secondaryInfo2.getFont()) == null) ? LabelFont.V2OverlineNeutralMedium : font, null));
        TextInfoV2 primaryInfo3 = mediaCardDetailsDataModel.getPrimaryInfo();
        this.f58643j = new ObservableField(in.swiggy.android.dlsutils.e.c((primaryInfo3 == null || (color2 = primaryInfo3.getColor()) == null) ? "text_color_high_emphasis" : color2, "text_color_high_emphasis"));
        TextInfoV2 secondaryInfo3 = mediaCardDetailsDataModel.getSecondaryInfo();
        this.f58644k = new ObservableField(in.swiggy.android.dlsutils.e.c((secondaryInfo3 == null || (color = secondaryInfo3.getColor()) == null) ? "text_color_high_emphasis" : color, "text_color_high_emphasis"));
        Media media = mediaCardDetailsDataModel.getMedia();
        if (media != null && (width2 = media.getWidth()) != null) {
            float value = width2.getValue();
            Float fValueOf = value <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(value);
            if (fValueOf != null) {
                iQ = com.google.android.play.core.appupdate.b.Q(fValueOf.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            }
        }
        Media media2 = mediaCardDetailsDataModel.getMedia();
        if (media2 != null && (height2 = media2.getHeight()) != null) {
            float value2 = height2.getValue();
            Float fValueOf2 = value2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(value2);
            if (fValueOf2 != null) {
                iQ2 = com.google.android.play.core.appupdate.b.Q(fValueOf2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            }
        }
        Media media3 = mediaCardDetailsDataModel.getMedia();
        this.f58645l = c.i(iQ, iQ2, 192, cVar, businessLine, (media3 == null || (id = media3.getId()) == null) ? "" : id, false, true);
        Media media4 = mediaCardDetailsDataModel.getMedia();
        this.f58646m = F0((media4 == null || (cornerRadius4 = media4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius4.getTopLeft()));
        Media media5 = mediaCardDetailsDataModel.getMedia();
        this.n = F0((media5 == null || (cornerRadius3 = media5.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius3.getTopRight()));
        Media media6 = mediaCardDetailsDataModel.getMedia();
        this.o = F0((media6 == null || (cornerRadius2 = media6.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius2.getBottomRight()));
        Media media7 = mediaCardDetailsDataModel.getMedia();
        this.p = F0((media7 == null || (cornerRadius = media7.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius.getBottomLeft()));
        OverlayIcon overlayIcon = mediaCardDetailsDataModel.getOverlayIcon();
        String imageId2 = overlayIcon != null ? overlayIcon.getImageId() : null;
        int iQ3 = 0;
        this.q = !(imageId2 == null || StringsKt.T(imageId2));
        OverlayIcon overlayIcon2 = mediaCardDetailsDataModel.getOverlayIcon();
        String str3 = (overlayIcon2 == null || (imageId = overlayIcon2.getImageId()) == null) ? "" : imageId;
        OverlayIcon overlayIcon3 = mediaCardDetailsDataModel.getOverlayIcon();
        float value3 = 48.0f;
        float value4 = (overlayIcon3 == null || (iconStyle2 = overlayIcon3.getIconStyle()) == null || (width = iconStyle2.getWidth()) == null) ? 48.0f : width.getValue();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        int iQ4 = com.google.android.play.core.appupdate.b.Q(value4, context);
        OverlayIcon overlayIcon4 = mediaCardDetailsDataModel.getOverlayIcon();
        if (overlayIcon4 != null && (iconStyle = overlayIcon4.getIconStyle()) != null && (height = iconStyle.getHeight()) != null) {
            value3 = height.getValue();
        }
        this.r = c.i(iQ4, com.google.android.play.core.appupdate.b.Q(value3, context), 192, cVar, businessLine, str3, false, false);
        this.s = 8388659;
        OverlayIcon overlayIcon5 = mediaCardDetailsDataModel.getOverlayIcon();
        this.t = new ObservableField(Integer.valueOf(com.facebook.appevents.internal.e.Q((overlayIcon5 == null || (borderStyle2 = overlayIcon5.getBorderStyle()) == null) ? null : borderStyle2.getColor(), 0)));
        this.u = com.google.android.play.core.appupdate.b.Q(24.0f, context);
        OverlayIcon overlayIcon6 = mediaCardDetailsDataModel.getOverlayIcon();
        if (overlayIcon6 != null && (borderStyle = overlayIcon6.getBorderStyle()) != null) {
            iQ3 = com.google.android.play.core.appupdate.b.Q(borderStyle.getHeight(), context);
        }
        this.v = iQ3;
        String str4 = str2;
        AnalyticsData analyticsData = mediaCardDetailsDataModel.getAnalyticsData();
        String clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
        AnalyticsData analyticsData2 = mediaCardDetailsDataModel.getAnalyticsData();
        String value5 = analyticsData2 != null ? analyticsData2.getValue() : null;
        AnalyticsData analyticsData3 = mediaCardDetailsDataModel.getAnalyticsData();
        String context2 = analyticsData3 != null ? analyticsData3.getContext() : null;
        AnalyticsData analyticsData4 = mediaCardDetailsDataModel.getAnalyticsData();
        this.w = new in.swiggy.android.listingkit.analytics.c(aVar, str, num, clickObjectName, value5, context2, analyticsData4 != null ? analyticsData4.getAttributionContext() : null, null, str4, null, num, null);
        AnalyticsData analyticsData5 = mediaCardDetailsDataModel.getAnalyticsData();
        String impressionObjectName = analyticsData5 != null ? analyticsData5.getImpressionObjectName() : null;
        AnalyticsData analyticsData6 = mediaCardDetailsDataModel.getAnalyticsData();
        String value6 = analyticsData6 != null ? analyticsData6.getValue() : null;
        AnalyticsData analyticsData7 = mediaCardDetailsDataModel.getAnalyticsData();
        this.x = new f(aVar, str, num, impressionObjectName, value6, analyticsData7 != null ? analyticsData7.getContext() : null);
    }

    public final float F0(Float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2 != null ? f2.floatValue() : 8.0f, ((in.swiggy.android.commons.utils.contextservice.b) this.f58637d).f31949a);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analyticsData = this.f58635a.getAnalyticsData();
        this.x.m(analyticsData != null ? analyticsData.getExtraData() : null);
    }
}
