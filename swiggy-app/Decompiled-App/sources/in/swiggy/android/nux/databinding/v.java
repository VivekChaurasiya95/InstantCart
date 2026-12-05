package in.swiggy.android.nux.databinding;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60555a;
    public in.swiggy.android.nux.viewmodels.loginsignup.n b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f60555a) {
            case 0:
                in.swiggy.android.nux.viewmodels.loginsignup.n nVar = this.b;
                nVar.z4("click-resend-sms");
                nVar.t4();
                nVar.f2.f(true);
                if (!Intrinsics.e(nVar.P, "webEditProfile")) {
                    nVar.F4();
                } else {
                    nVar.G4();
                }
                break;
            case 1:
                this.b.B4();
                break;
            default:
                in.swiggy.android.nux.viewmodels.loginsignup.n nVar2 = this.b;
                nVar2.z4("click-verify-via-whatsapp");
                nVar2.E4();
                break;
        }
        return null;
    }
}
