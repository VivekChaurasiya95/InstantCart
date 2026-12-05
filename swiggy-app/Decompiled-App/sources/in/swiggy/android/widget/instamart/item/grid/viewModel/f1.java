package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74207a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ f1(h1 h1Var, int i2) {
        this.f74207a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74207a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Map mapZ1 = h1Var.z1(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                InstamartProduct instamartProduct = h1Var.d2;
                AnalyticsData analyticsData = h1Var.c0;
                h1Var.y1(new IMProductWithAnalytics(instamartProduct, analyticsData != null ? AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, mapZ1, 127, null) : null, null, null, null, false, 60, null));
                return Unit.f87273a;
            case 1:
                h1Var.y1(h1Var.Z);
                return Unit.f87273a;
            case 2:
                return new in.swiggy.android.instamart_tooltip_kit.q1(h1Var.T0().f74131i, h1Var.T0().f74126d, h1Var.T0().D.g());
            case 3:
                return Integer.valueOf((int) h1Var.T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            case 4:
                return in.swiggy.android.commonsui.utils.dls.i.e(h1Var.T0().f74129g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, true, BucketKey$BucketKeyValue.MODERATE_HIGH, BusinessLine.Instamart);
            case 5:
                return new l(h1Var.T0().f74131i, h1Var.T0().f74126d);
            default:
                in.swiggy.android.mvvm.services.k kVar = h1Var.T0().f74130h;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                return new in.swiggy.android.instamart_tooltip_kit.m(kVar, in.swiggy.android.instamart_tooltip_kit.u.h(h1Var.T0().f74131i), h1Var.F1(), 8);
        }
    }
}
