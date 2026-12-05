package in.swiggy.android.nux.loginsignup.phonenumber;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.databinding.u;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60780a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f60780a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f60780a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = PhoneNumberFragmentV3.y1;
                return new in.swiggy.android.accounts.fragment.d((PhoneNumberFragmentV3) obj, 4);
            case 1:
                return (u) ((f) obj).f60781a.t1();
            default:
                return com.airbnb.lottie.compose.a.h((IFeatureFlags) ((dagger.a) obj).get(), "android_international_login_enabled", false);
        }
    }
}
