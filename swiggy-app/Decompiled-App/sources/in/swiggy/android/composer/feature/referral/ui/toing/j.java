package in.swiggy.android.composer.feature.referral.ui.toing;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38650a;
    public final /* synthetic */ k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReferralMediaCta f38651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38652d;

    public j(String str, k0 k0Var, ReferralMediaCta referralMediaCta, Function1 function1) {
        this.f38650a = str;
        this.b = k0Var;
        this.f38651c = referralMediaCta;
        this.f38652d = function1;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        k0 k0Var = this.b;
        l.i(this.f38650a, new ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1$1$1(1, k0Var, k0.class, "logReferralMediaImpression", "logReferralMediaImpression(Ljava/lang/String;)V", 0), new ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1$1$2(1, k0Var, k0.class, "logReferralMediaClick", "logReferralMediaClick(Ljava/lang/String;)V", 0));
        ReferralMediaCta referralMediaCta = this.f38651c;
        if (Intrinsics.e(referralMediaCta.getType(), FirebaseAnalytics.Event.SHARE)) {
            String value = referralMediaCta.getValue();
            if (value == null) {
                value = "";
            }
            this.f38652d.invoke(value);
            k0Var.f62616a.d4("share-ticket");
        } else {
            new Handler(Looper.getMainLooper()).post(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(1, k0Var, referralMediaCta));
        }
        return Unit.f87273a;
    }
}
