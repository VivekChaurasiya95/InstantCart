package in.swiggy.android.widget.commons.offers;

import android.graphics.drawable.Drawable;
import com.facebook.appevents.j;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.commons.e;
import in.swiggy.android.widget.commons.f;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f69605a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f69608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f69610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f69613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f69614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f69615l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f69616m;
    public final HeaderTypeV2 n;
    public final Drawable o;
    public final d p;
    public final Font q;
    public final boolean r;
    public final int s;
    public final int t;

    public b(Restaurant restaurant, k kVar, boolean z, int i2, int i3) {
        HeaderTypeV2 headerType;
        String secondaryDiscountCallout;
        String subHeader;
        String header;
        restaurant.getClass();
        kVar.getClass();
        this.f69605a = restaurant;
        this.b = kVar;
        this.f69606c = z;
        this.f69607d = i2;
        int iA = kVar.a(e.default_offers_orange_color);
        this.f69609f = iA;
        this.f69610g = kVar.a(e.segmented_top_up_pink_color);
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
        String strK = (aggregatedDiscountInfoV3X == null || (header = aggregatedDiscountInfoV3X.getHeader()) == null) ? "" : x0.k(header);
        this.f69611h = strK;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
        String strK2 = null;
        String strK3 = (aggregatedDiscountInfoV3X2 == null || (subHeader = aggregatedDiscountInfoV3X2.getSubHeader()) == null) ? null : x0.k(subHeader);
        this.f69612i = strK3;
        this.f69613j = w.D("• ", strK3, " •");
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
        if (aggregatedDiscountInfoV3X3 != null && (secondaryDiscountCallout = aggregatedDiscountInfoV3X3.getSecondaryDiscountCallout()) != null) {
            strK2 = x0.k(secondaryDiscountCallout);
        }
        this.f69614k = w.k(" ", strK2);
        this.f69615l = strK.length() > 0 && restaurant.q();
        this.f69616m = iA;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
        this.n = (aggregatedDiscountInfoV3X4 == null || (headerType = aggregatedDiscountInfoV3X4.getHeaderType()) == null) ? HeaderTypeV2.HEADER_TYPE_V2_INVALID : headerType;
        this.o = kVar.f(f.grey_radius_3);
        kVar.n(g.dimen_30dp);
        this.p = new d(restaurant, kVar, z);
        this.q = Font.DLSGilroyBlack;
        this.r = j.C(Boolean.valueOf(strK3 == null || StringsKt.T(strK3)));
        this.s = kVar.n(g.dimen_3dp);
        this.t = kVar.n(i3);
        a();
        if ((strK3 == null || StringsKt.T(strK3)) && !z) {
            kVar.n(g.dimen_38dp);
            return;
        }
        if (strK3 != null && !StringsKt.T(strK3) && !z) {
            kVar.n(g.dimen_44dp);
        } else if ((strK3 == null || StringsKt.T(strK3)) && z) {
            kVar.n(g.dimen_60dp);
        } else {
            kVar.n(g.dimen_70dp);
        }
    }

    public final void a() {
        boolean z = this.f69606c;
        int i2 = this.f69609f;
        if (!z) {
            this.f69616m = i2;
            return;
        }
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(this.f69605a);
        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeaderType() : null;
        int i3 = headerType == null ? -1 : a.f69604a[headerType.ordinal()];
        if (i3 != 1 && i3 == 2) {
            i2 = this.f69610g;
        }
        this.f69616m = i2;
    }
}
