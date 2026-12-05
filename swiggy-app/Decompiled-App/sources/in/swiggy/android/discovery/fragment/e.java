package in.swiggy.android.discovery.fragment;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41912a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f41912a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f41912a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = DiscoveryFragment.v2;
                ((in.swiggy.android.composer.feature.referral.ui.t) obj).invoke();
                break;
            default:
                ((HabitFormationOnboardingFragment) obj).dismissAllowingStateLoss();
                break;
        }
    }
}
