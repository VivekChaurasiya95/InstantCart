package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallFlatTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantSmallFlatTileData f46989a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f46990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f46991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f46992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f46994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f46995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f46996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f46997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f46998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f46999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f47000m;
    public final boolean n;
    public final String o;
    public final TextColor p;
    public final TextColor q;
    public final TextColor r;
    public final TextColor s;
    public final String t;
    public final CornerRadius u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final in.swiggy.dls.componentkit.rating.b z;

    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4 A[PHI: r2
  0x00f4: PHI (r2v34 java.lang.String) = (r2v14 java.lang.String), (r2v36 java.lang.String) binds: [B:57:0x0103, B:50:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    public r(DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData, int i2, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, Function1 function1) {
        float fFloatValue;
        Media image;
        String id;
        String str;
        TextInfoV2 text;
        TextInfoV2 text2;
        CornerRadius cornerRadius;
        dineoutRestaurantSmallFlatTileData.getClass();
        businessLine.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f46989a = dineoutRestaurantSmallFlatTileData;
        this.b = aVar;
        this.f46990c = function1;
        AnalyticsData analyticsData = dineoutRestaurantSmallFlatTileData.getAnalyticsData();
        if (analyticsData == null) {
            analyticsData = null;
        } else if (analyticsData.getPosition() == null) {
            analyticsData = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, Integer.valueOf(i2), null, null, 223, null);
        }
        this.f46991d = analyticsData;
        this.f46992e = new androidx.camera.camera2.internal.compat.workaround.f();
        Media image2 = dineoutRestaurantSmallFlatTileData.getImage();
        Dimension width = image2 != null ? image2.getWidth() : null;
        Media image3 = dineoutRestaurantSmallFlatTileData.getImage();
        in.swiggy.android.listingkit.utils.c cVar2 = new in.swiggy.android.listingkit.utils.c(cVar, width, image3 != null ? image3.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        int iD = cVar2.d();
        Integer numValueOf = iD <= 0 ? null : Integer.valueOf(iD);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : com.google.android.play.core.appupdate.b.Q(65.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f46993f = iIntValue;
        int iC = cVar2.c();
        Integer numValueOf2 = iC <= 0 ? null : Integer.valueOf(iC);
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : com.google.android.play.core.appupdate.b.Q(56.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f46994g = iIntValue2;
        Media image4 = dineoutRestaurantSmallFlatTileData.getImage();
        if (image4 == null || (cornerRadius = image4.getCornerRadius()) == null) {
            fFloatValue = 12.0f;
        } else {
            float topLeft = cornerRadius.getTopLeft();
            Float fValueOf = topLeft <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(topLeft);
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 12.0f;
            }
        }
        this.f46995h = fFloatValue;
        Media image5 = dineoutRestaurantSmallFlatTileData.getImage();
        if (image5 == null || (id = image5.getUrl()) == null) {
            image = dineoutRestaurantSmallFlatTileData.getImage();
            if (image != null) {
                id = image.getId();
            } else {
                id = null;
            }
            if (id == null) {
                str = "";
            } else {
                str = id;
            }
        } else {
            id = StringsKt.T(id) ? null : id;
            if (id == null) {
                image = dineoutRestaurantSmallFlatTileData.getImage();
                if (image != null) {
                    id = image.getId();
                } else {
                    id = null;
                }
                if (id == null) {
                    str = "";
                } else {
                    str = id;
                }
            } else {
                str = id;
            }
        }
        this.f46996i = StringsKt.T(str) ? "" : in.swiggy.android.commons.utils.contextservice.c.l(cVar, iIntValue2, iIntValue, str, businessLine, 48);
        TextInfoV2 title = dineoutRestaurantSmallFlatTileData.getTitle();
        String title2 = title != null ? title.getTitle() : null;
        this.f46997j = title2 == null ? "" : title2;
        String rating = dineoutRestaurantSmallFlatTileData.getRating();
        this.f46998k = rating;
        TextInfoV2 secondaryInfo = dineoutRestaurantSmallFlatTileData.getSecondaryInfo();
        String title3 = secondaryInfo != null ? secondaryInfo.getTitle() : null;
        title3 = title3 == null ? "" : title3;
        this.f46999l = title3;
        Offer offer = dineoutRestaurantSmallFlatTileData.getOffer();
        String title4 = (offer == null || (text2 = offer.getText()) == null) ? null : text2.getTitle();
        title4 = title4 == null ? "" : title4;
        this.f47000m = title4;
        Offer offer2 = dineoutRestaurantSmallFlatTileData.getOffer();
        String icon = offer2 != null ? offer2.getIcon() : null;
        icon = icon == null ? "" : icon;
        this.n = !StringsKt.T(title4);
        String str2 = !StringsKt.T(icon) ? icon : null;
        String strL = str2 != null ? in.swiggy.android.commons.utils.contextservice.c.l(cVar, 14, 14, str2, businessLine, 48) : null;
        this.o = strL == null ? "" : strL;
        TextInfoV2 title5 = dineoutRestaurantSmallFlatTileData.getTitle();
        this.p = in.swiggy.android.dlsutils.e.c(title5 != null ? title5.getColor() : null, "text_color_high_emphasis");
        this.q = in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis");
        TextInfoV2 secondaryInfo2 = dineoutRestaurantSmallFlatTileData.getSecondaryInfo();
        this.r = in.swiggy.android.dlsutils.e.c(secondaryInfo2 != null ? secondaryInfo2.getColor() : null, "text_color_low_emphasis");
        Offer offer3 = dineoutRestaurantSmallFlatTileData.getOffer();
        this.s = in.swiggy.android.dlsutils.e.c((offer3 == null || (text = offer3.getText()) == null) ? null : text.getColor(), "color_primary");
        Offer offer4 = dineoutRestaurantSmallFlatTileData.getOffer();
        String backgroundColor = offer4 != null ? offer4.getBackgroundColor() : null;
        this.t = backgroundColor != null ? backgroundColor : "";
        Offer offer5 = dineoutRestaurantSmallFlatTileData.getOffer();
        this.u = offer5 != null ? offer5.getCornerRadius() : null;
        this.v = !StringsKt.T(rating);
        this.w = !StringsKt.T(title3);
        this.x = !StringsKt.T(title4);
        this.y = dineoutRestaurantSmallFlatTileData.getPromoted();
        this.z = new in.swiggy.dls.componentkit.rating.b(RatingAssetBracket.GREEN, RatingAssetBracket.NEW, ConfigurableRatingType.FILLED, null, in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f46991d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f46992e;
        if (fVar.f1037a) {
            return;
        }
        fVar.f1037a = true;
        super.n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        ((DineoutRestaurantCollectionViewModel$cards$1$1$1) this.f46990c).invoke(this.f46989a);
    }
}
