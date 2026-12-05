package in.swiggy.android.composer.feature.referral.ui;

import in.swiggy.android.composer.feature.referral.data.a1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38460a = 1;
    public final /* synthetic */ a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38461c;

    public /* synthetic */ l(a1 a1Var, Function1 function1) {
        this.b = a1Var;
        this.f38461c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38460a;
        Function1 function1 = this.f38461c;
        a1 a1Var = this.b;
        switch (i2) {
            case 0:
                String str = a1Var.f38144j;
                function1.invoke(str != null ? str : "");
                a1Var.f38138d.invoke();
                break;
            default:
                a1Var.f38142h.invoke();
                String strO = a1Var.O();
                if (Intrinsics.e(strO, "ReferralLink")) {
                    String strI = a1Var.I();
                    function1.invoke(strI != null ? strI : "");
                } else {
                    Intrinsics.e(strO, "ContactAccess");
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(Function1 function1, a1 a1Var) {
        this.f38461c = function1;
        this.b = a1Var;
    }
}
