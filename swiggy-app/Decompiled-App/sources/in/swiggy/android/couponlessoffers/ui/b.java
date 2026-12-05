package in.swiggy.android.couponlessoffers.ui;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CouponLessOfferSuccessFragment f39103a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CouponLessOfferSuccessFragment f39104c;

    public b(CouponLessOfferSuccessFragment couponLessOfferSuccessFragment, f fVar, CouponLessOfferSuccessFragment couponLessOfferSuccessFragment2) {
        this.f39103a = couponLessOfferSuccessFragment;
        this.b = fVar;
        this.f39104c = couponLessOfferSuccessFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f39104c.O;
        if (aVar != null) {
            return new ViewModelProvider(this.f39103a, new i(aVar)).get(e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
