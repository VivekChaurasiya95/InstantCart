package in.swiggy.android.couponlessoffers.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f39113a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CouponLessCroutonData f39114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f39115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f39116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39117f;

    public a(e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f39113a = eVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    public final void J3(Bundle bundle) {
        CouponLessCroutonData couponLessCroutonData;
        if (bundle != null) {
            if (bundle.containsKey("KEY_COUPON_LESS_CROUTON_DATA")) {
                this.f39114c = (CouponLessCroutonData) bundle.getParcelable("KEY_COUPON_LESS_CROUTON_DATA");
            }
            if (bundle.containsKey("KEY_SCREEN_NAME")) {
                this.f39115d = bundle.getString("KEY_SCREEN_NAME");
            }
        }
        if (this.f39116e || (couponLessCroutonData = this.f39114c) == null) {
            return;
        }
        this.f39116e = true;
        Pair pair = new Pair("bl", "IM");
        String str = couponLessCroutonData.b;
        if (str == null) {
            str = "";
        }
        Pair pair2 = new Pair(EntityTileTextContainer.TITLE, str);
        String str2 = couponLessCroutonData.f39090c;
        HashMap mapE = p0.e(pair, pair2, new Pair(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, str2 != null ? str2 : ""));
        String str3 = this.f39115d;
        if (str3 == null) {
            str3 = "Instamart";
        } else {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = "Instamart";
            }
        }
        this.b.a(this.b.v(9999, str3, "impression-offer-auto-applied-card", "-", mapE));
    }
}
