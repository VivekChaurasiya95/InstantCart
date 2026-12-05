package in.swiggy.android.discovery.offer.halfcard;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42015a;
    public final /* synthetic */ OfferHalfCardFragment b;

    public /* synthetic */ c(OfferHalfCardFragment offerHalfCardFragment, int i2) {
        this.f42015a = i2;
        this.b = offerHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42015a;
        OfferHalfCardFragment offerHalfCardFragment = this.b;
        switch (i2) {
            case 0:
                return OfferHalfCardFragment.v1(offerHalfCardFragment);
            case 1:
                Context context = offerHalfCardFragment.getContext();
                Object systemService = context != null ? context.getSystemService("clipboard") : null;
                systemService.getClass();
                ClipboardManager clipboardManager = (ClipboardManager) systemService;
                OfferHalfCardInfo offerHalfCardInfo = offerHalfCardFragment.N;
                clipboardManager.setPrimaryClip(ClipData.newPlainText(FirebaseAnalytics.Param.COUPON, offerHalfCardInfo != null ? offerHalfCardInfo.getCouponCode() : null));
                h1 h1Var = offerHalfCardFragment.O;
                String string = offerHalfCardFragment.getString(m.coupon_copied);
                string.getClass();
                ((w2) h1Var).setValue(new a(string));
                return Unit.f87273a;
            default:
                return OfferHalfCardFragment.u1(offerHalfCardFragment);
        }
    }
}
