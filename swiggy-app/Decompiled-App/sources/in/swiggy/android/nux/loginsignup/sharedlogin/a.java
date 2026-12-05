package in.swiggy.android.nux.loginsignup.sharedlogin;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.onboarding.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60805a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f60805a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f60805a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment = (SharedLoginOnboardingFragment) obj2;
                int i3 = SharedLoginOnboardingFragment.C0;
                if (((Boolean) obj).booleanValue()) {
                    new in.swiggy.android.permission.gps.d(sharedLoginOnboardingFragment, new SharedLoginOnboardingFragment$listenToGpsDeviceOnRequest$1$1(1, sharedLoginOnboardingFragment.u1(), f.class, "handleGpsDeviceOnRequest", "handleGpsDeviceOnRequest(Z)V", 0)).c();
                }
                break;
            default:
                f fVar = (f) obj2;
                String str = (String) obj;
                if (str != null) {
                    fVar.f60819l.setValue(new l(new g(str)));
                }
                break;
        }
        return Unit.f87273a;
    }
}
