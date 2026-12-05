package in.swiggy.android.nux.databinding;

import in.swiggy.android.analytics.utils.EventType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60553a;
    public in.swiggy.android.nux.loginsignup.sharedlogin.f b;

    public /* synthetic */ q(int i2) {
        this.f60553a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f60553a) {
            case 0:
                this.b.V3();
                break;
            case 1:
                in.swiggy.android.nux.loginsignup.sharedlogin.f fVar = this.b;
                fVar.getClass();
                fVar.W3(EventType.CLICK, "click-skip", "-");
                if (!((in.swiggy.android.commons.utils.contextservice.b) fVar.f60813f).I()) {
                    fVar.T3(true);
                } else {
                    ((in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) fVar.K.getF87262a()).b(true);
                }
                break;
            default:
                in.swiggy.android.nux.loginsignup.sharedlogin.f fVar2 = this.b;
                fVar2.getClass();
                fVar2.W3(EventType.CLICK, "click-login", "-");
                fVar2.f60819l.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.r()));
                break;
        }
        return null;
    }
}
