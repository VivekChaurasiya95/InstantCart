package in.swiggy.android.dovoucher.viewmodels;

import androidx.compose.foundation.pager.h0;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f47541m;
    public in.swiggy.android.analytics.impl.a n;
    public in.swiggy.android.commonsui.utils.dls.j o;
    public in.swiggy.android.commonsui.utils.dls.i p;
    public in.swiggy.android.commons.utils.contextservice.c q;
    public in.swiggy.android.listingkit.interfaces.k r;
    public in.swiggy.android.repositories.interfaces.a s;
    public d0 t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public u1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SkuData skuData, int i2, int i3, String str) {
        super(skuData, str);
        str.getClass();
        this.u = LazyKt.lazy(new h(this, 0));
        this.v = LazyKt.lazy(new h(this, 1));
        this.w = LazyKt.lazy(new h0(i2, this, 9));
        this.x = LazyKt.lazy(new com.moengage.core.internal.storage.database.b(i3, this, i2, 3));
        this.y = LazyKt.lazy(new d(skuData, this, 1));
    }

    @Override // in.swiggy.android.dovoucher.viewmodels.b
    public final void M0(String str) {
        str.getClass();
        u1 u1Var = this.z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.z = kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a), null, null, new VoucherCardViewModel$onAddButtonClick$1(this, str, null), 3);
    }

    public final void P0(AnalyticsData analyticsData) {
        String screenName;
        String clickObjectName;
        String value;
        Integer position;
        in.swiggy.android.analytics.interfaces.a aVarR0 = R0();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "add_button_object";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "add_button_value";
        }
        R0().d(aVarR0.s(screenName, clickObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final in.swiggy.android.dls.imageloading.e Q0(int i2, String str) {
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

    public final in.swiggy.android.analytics.interfaces.a R0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f47541m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void T0() {
        String type;
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        String link;
        SkuData skuData = this.f47511a;
        CTA primaryCta = skuData.getPrimaryCta();
        String string = (primaryCta == null || (link = primaryCta.getLink()) == null) ? null : StringsKt.u0(link).toString();
        if (string == null) {
            string = "";
        }
        if (string.equalsIgnoreCase("swiggydiners://login")) {
            in.swiggy.android.listingkit.interfaces.k kVar = this.r;
            if (kVar != null) {
                in.swiggy.android.listingkit.interfaces.k.v(kVar, "login", null, null, 6);
                return;
            } else {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
        }
        CTA primaryCta2 = skuData.getPrimaryCta();
        if (primaryCta2 == null || (type = primaryCta2.getType()) == null) {
            type = "deeplink";
        }
        HashMap map = new HashMap();
        map.put("EXTRA_SKU_DATA", skuData);
        in.swiggy.android.listingkit.interfaces.k kVar2 = this.r;
        if (kVar2 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        kVar2.c(map, type, string);
        CTA primaryCta3 = skuData.getPrimaryCta();
        AnalyticsData analytics = primaryCta3 != null ? primaryCta3.getAnalytics() : null;
        in.swiggy.android.analytics.interfaces.a aVarR0 = R0();
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = this.b;
        }
        if (analytics == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) {
            impressionObjectName = "voucher_card_object";
        }
        if (analytics == null || (value = analytics.getValue()) == null) {
            value = "voucher_card_value";
        }
        R0().d(aVarR0.s(screenName, impressionObjectName, value, (analytics == null || (position = analytics.getPosition()) == null) ? 9999 : position.intValue(), analytics != null ? analytics.getContext() : null, analytics != null ? analytics.getExtraData() : null));
        in.swiggy.android.analytics.impl.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("swiggyEventLogger");
            throw null;
        }
        SkuInfoData info = skuData.getInfo();
        String voucherId = info != null ? info.getVoucherId() : null;
        aVar.g(voucherId != null ? voucherId : "");
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        super.init();
        SkuData skuData = this.f47511a;
        AnalyticsData analyticsData = skuData.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVarR0 = R0();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "voucher_card_object";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "voucher_card_value";
        }
        R0().a(aVarR0.s(screenName, impressionObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
        K0().g(this.f47516g, skuData);
    }
}
