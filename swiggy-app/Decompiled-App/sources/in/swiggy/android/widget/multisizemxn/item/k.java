package in.swiggy.android.widget.multisizemxn.item;

import android.net.Uri;
import androidx.databinding.ObservableFloat;
import defpackage.w;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75962a;
    public final /* synthetic */ o b;

    public /* synthetic */ k(o oVar, int i2) {
        this.f75962a = i2;
        this.b = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iQ;
        String impressionObjectName;
        String id;
        String context;
        HashMap map;
        String str;
        String clickObjectName;
        String id2;
        boolean z;
        String strK;
        String strConcat;
        String attributionContext;
        String host;
        HashMap map2;
        String str2;
        int i2 = this.f75962a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                return oVar.f75966a.getAltText();
            case 1:
                oVar.b();
                return Unit.f87273a;
            case 2:
                ObservableFloat observableFloat = new ObservableFloat();
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.a aVar = oVar.y;
                float fD = aVar != null ? in.swiggy.android.utils.k.d(aVar.b(), oVar.f75967c) : 0.0f;
                if (Intrinsics.e(oVar.f75966a.getAction().getType(), "SELECTION")) {
                    observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    observableFloat.f(fD);
                }
                return observableFloat;
            case 3:
                return ((in.swiggy.android.commons.utils.contextservice.b) oVar.f75967c).A(oVar.v, oVar.x);
            case 4:
                boolean z2 = false;
                BusinessLine businessLine = oVar.v;
                CropType cropType = oVar.z;
                boolean z3 = oVar.A;
                HashMap map3 = oVar.O;
                GridImageItem gridImageItem = oVar.f75966a;
                CropType cropType2 = CropType.CROP_TYPE_FIXED_WIDTH_FROM_TOP;
                in.swiggy.android.commons.utils.contextservice.c cVar = oVar.f75967c;
                if (cropType == cropType2) {
                    int i3 = oVar.C;
                    String imageId = gridImageItem.getImageId();
                    boolean z4 = oVar.B;
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar).w(-1, i3, businessLine, imageId, map3, z4, z4 && z3);
                }
                int i4 = oVar.D;
                int i5 = oVar.C;
                String imageId2 = gridImageItem.getImageId();
                boolean z5 = oVar.B;
                if (z5 && z3) {
                    z2 = true;
                }
                return ((in.swiggy.android.commons.utils.contextservice.b) cVar).w(i4, i5, businessLine, imageId2, map3, z5, z2);
            case 5:
                in.swiggy.android.mvvm.services.k kVar = oVar.f75971g;
                ThemeType themeType = oVar.w;
                BusinessLine businessLine2 = oVar.v;
                if (businessLine2 == BusinessLine.Instamart) {
                    iQ = in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg;
                } else if (businessLine2 == BusinessLine.Events) {
                    iQ = s.w(themeType) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                } else {
                    iQ = (businessLine2 == BusinessLine.Dineout && s.w(themeType)) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                }
                return kVar.f(iQ);
            case 6:
                in.swiggy.android.analytics.interfaces.a aVar2 = oVar.f75969e;
                String str3 = oVar.f75972h;
                Integer numValueOf = Integer.valueOf(oVar.f75970f);
                GridImageItem gridImageItem2 = oVar.f75966a;
                if (gridImageItem2.isManualAds()) {
                    impressionObjectName = "impression-image-card-item-ad";
                } else {
                    AnalyticsData analytics = gridImageItem2.getAnalytics();
                    if (analytics == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) {
                        impressionObjectName = "impression-image-card-item";
                    }
                }
                String str4 = impressionObjectName;
                AnalyticsData analytics2 = gridImageItem2.getAnalytics();
                if (analytics2 == null || (id = analytics2.getValue()) == null) {
                    id = gridImageItem2.getId();
                }
                String str5 = (oVar.v != BusinessLine.Events || (map = oVar.u) == null || (str = (String) map.get("eventId")) == null) ? id : str;
                AnalyticsData analytics3 = gridImageItem2.getAnalytics();
                if (analytics3 == null || (context = analytics3.getContext()) == null) {
                    context = oVar.f75973i;
                }
                return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str3, numValueOf, str4, str5, context);
            case 7:
                in.swiggy.android.analytics.interfaces.a aVar3 = oVar.f75969e;
                String str6 = oVar.f75972h;
                int i6 = oVar.f75970f;
                Integer numValueOf2 = Integer.valueOf(i6);
                GridImageItem gridImageItem3 = oVar.f75966a;
                if (gridImageItem3.isManualAds()) {
                    clickObjectName = "click-image-card-item-ad";
                } else {
                    AnalyticsData analytics4 = gridImageItem3.getAnalytics();
                    if (analytics4 == null || (clickObjectName = analytics4.getClickObjectName()) == null) {
                        clickObjectName = "click-image-card-item";
                    }
                }
                AnalyticsData analytics5 = gridImageItem3.getAnalytics();
                if (analytics5 == null || (id2 = analytics5.getValue()) == null) {
                    id2 = gridImageItem3.getId();
                }
                if (oVar.v == BusinessLine.Events && (map2 = oVar.u) != null && (str2 = (String) map2.get("eventId")) != null) {
                    id2 = str2;
                }
                AnalyticsData analytics6 = gridImageItem3.getAnalytics();
                if (analytics6 == null || (strConcat = analytics6.getContext()) == null) {
                    String str7 = oVar.b;
                    String str8 = oVar.f75972h;
                    CTA action = gridImageItem3.getAction();
                    str8.getClass();
                    action.getClass();
                    if (str8.equals("explore") || str8.equals("presearch")) {
                        String link = action.getLink();
                        if (link != null) {
                            z = true;
                            if (!StringsKt.K(link, "swiggy://search", false)) {
                            }
                            strK = w.k("$", oVar.c0);
                        } else {
                            z = true;
                        }
                        String link2 = action.getLink();
                        if (link2 == null || StringsKt.K(link2, "swiggy://explore", false) != z) {
                            strK = "";
                        } else {
                            strK = w.k("$", oVar.c0);
                        }
                    } else {
                        strK = "";
                    }
                    strConcat = str7.concat(strK);
                }
                AnalyticsData analytics7 = gridImageItem3.getAnalytics();
                if (analytics7 == null || (attributionContext = analytics7.getAttributionContext()) == null) {
                    attributionContext = "image_card";
                }
                String id3 = gridImageItem3.getId();
                String link3 = gridImageItem3.getAction().getLink();
                Uri uri = Uri.parse(link3 != null ? link3 : "");
                String queryParameter = null;
                if (uri != null && (host = uri.getHost()) != null && com.bumptech.glide.d.d0(uri.getQueryParameter("query")) && !com.bumptech.glide.d.a0(host) && (host.equals("explore") || host.equals("search"))) {
                    queryParameter = uri.getQueryParameter("query");
                }
                return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str6, numValueOf2, clickObjectName, id2, strConcat, attributionContext, id3, queryParameter, Integer.valueOf(i6));
            default:
                return new m(oVar, 0);
        }
    }
}
