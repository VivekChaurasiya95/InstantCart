package in.swiggy.android.referral;

import in.swiggy.android.composer.feature.referral.data.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62611a;
    public final /* synthetic */ q0 b;

    public /* synthetic */ i0(q0 q0Var, int i2) {
        this.f62611a = i2;
        this.b = q0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62611a;
        q0 q0Var = this.b;
        switch (i2) {
            case 0:
                q0Var.l(null, in.swiggy.android.composer.feature.referral.data.x.f38313a);
                break;
            case 1:
                q0Var.l(null, p0.f38275a);
                break;
            default:
                q0Var.l(null, in.swiggy.android.composer.feature.referral.data.z.f38317a);
                break;
        }
        return Unit.f87273a;
    }
}
