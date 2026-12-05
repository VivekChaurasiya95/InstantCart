package in.swiggy.android.dagger;

import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39439a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f39440c;

    public /* synthetic */ d1(w1 w1Var, f0 f0Var, int i2) {
        this.f39439a = i2;
        this.b = w1Var;
        this.f39440c = f0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39439a;
        f0 f0Var = this.f39440c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                CameraFragment cameraFragment = (CameraFragment) obj;
                cameraFragment.getClass();
                return new e1(w1Var, f0Var, cameraFragment);
            default:
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj;
                payBillDineoutFragment.getClass();
                return new v4(w1Var, f0Var, payBillDineoutFragment);
        }
    }
}
