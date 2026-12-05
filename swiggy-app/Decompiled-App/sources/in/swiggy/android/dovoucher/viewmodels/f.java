package in.swiggy.android.dovoucher.viewmodels;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f47526m;
    public in.swiggy.android.analytics.impl.a n;
    public in.swiggy.android.commonsui.utils.dls.j o;
    public in.swiggy.android.commonsui.utils.dls.i p;
    public in.swiggy.android.commons.utils.contextservice.c q;
    public in.swiggy.android.listingkit.interfaces.k r;
    public d0 s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SkuData skuData, int i2, int i3, String str) {
        super(skuData, str);
        str.getClass();
        this.t = LazyKt.lazy(new c(this, 2));
        this.u = LazyKt.lazy(new c(this, 3));
        this.v = LazyKt.lazy(new h0(i2, this, 8));
        this.w = LazyKt.lazy(new com.moengage.core.internal.storage.database.b(i3, this, i2, 2));
        this.x = LazyKt.lazy(new d(skuData, this, 0));
    }

    @Override // in.swiggy.android.dovoucher.viewmodels.b
    public final void M0(String str) {
        str.getClass();
    }

    public final in.swiggy.android.dls.imageloading.e P0(int i2, String str) {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.o;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.p;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, i2, false, null, false, 30);
        if (str != null) {
            try {
                if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            if (str != null) {
                return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        super.init();
        AnalyticsData analyticsData = this.f47511a.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar = this.f47526m;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "voucher_card_object";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "voucher_card_value";
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f47526m;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }
}
