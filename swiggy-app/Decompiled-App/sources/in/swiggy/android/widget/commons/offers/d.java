package in.swiggy.android.widget.commons.offers;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.commons.e;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f69618a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f69621e;

    public d(Restaurant restaurant, k kVar, boolean z) {
        String discountTag;
        restaurant.getClass();
        kVar.getClass();
        this.f69618a = kVar;
        String strB = kVar.b(e.default_offers_orange_color);
        String strB2 = kVar.b(e.segmented_top_up_pink_color);
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = restaurant.mAggregatedDiscountInfoV3;
        String strK = (aggregatedDiscountInfoV3 == null || (discountTag = aggregatedDiscountInfoV3.getDiscountTag()) == null) ? "" : x0.k(discountTag);
        this.b = strK;
        this.f69619c = Color.parseColor(kVar.b(f.white100));
        this.f69620d = strB;
        this.f69621e = z && strK.length() > 0;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV3;
        HeaderTypeV2 headerType = aggregatedDiscountInfoV4 != null ? aggregatedDiscountInfoV4.getHeaderType() : null;
        int i2 = headerType == null ? -1 : c.f69617a[headerType.ordinal()];
        if (i2 != 1 && i2 == 2) {
            strB = strB2;
        }
        this.f69620d = strB;
        Drawable drawableF = kVar.f(in.swiggy.android.widget.commons.f.ic_for_you_tag);
        drawableF.getClass();
        drawableF.mutate().setTint(Color.parseColor(this.f69620d));
    }
}
