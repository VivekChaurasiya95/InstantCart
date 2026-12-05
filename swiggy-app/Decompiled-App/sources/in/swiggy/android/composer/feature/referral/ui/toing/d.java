package in.swiggy.android.composer.feature.referral.ui.toing;

import in.swiggy.android.composer.feature.referral.data.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38629a;
    public final /* synthetic */ h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38630c;

    public /* synthetic */ d(h0 h0Var, Function1 function1, int i2, int i3) {
        this.f38629a = i3;
        this.b = h0Var;
        this.f38630c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38629a;
        Function1 function1 = this.f38630c;
        h0 h0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                l.e(h0Var, function1, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                l.a(h0Var, function1, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
