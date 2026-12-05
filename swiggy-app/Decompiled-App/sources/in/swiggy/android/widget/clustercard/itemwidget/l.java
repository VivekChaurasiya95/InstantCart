package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69382a;
    public final /* synthetic */ IFeatureFlags b;

    public /* synthetic */ l(int i2, IFeatureFlags iFeatureFlags) {
        this.f69382a = i2;
        this.b = iFeatureFlags;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value;
        int i2 = this.f69382a;
        boolean z = true;
        IFeatureFlags iFeatureFlags = this.b;
        switch (i2) {
            case 0:
                if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                value = iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled");
                break;
            case 2:
                if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                value = iFeatureFlags.getValue("android_im_auto_add_to_cart_enabled");
                break;
        }
        return com.airbnb.lottie.compose.a.i("true", value, false);
    }
}
