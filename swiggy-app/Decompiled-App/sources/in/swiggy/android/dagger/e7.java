package in.swiggy.android.dagger;

import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class e7 implements in.swiggy.android.commoninterfaces.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39565a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e7(Object obj, int i2) {
        this.f39565a = i2;
        this.b = obj;
    }

    @Override // in.swiggy.android.commoninterfaces.f
    public final String R() {
        int i2 = this.f39565a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (String) obj;
            case 1:
                return (String) obj;
            case 2:
                return (String) obj;
            default:
                ((RestaurantListingFragment) obj).getClass();
                return "explore";
        }
    }
}
