package in.swiggy.android.compose.mrocart;

import in.swiggy.android.compose.screen.host.j7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33803a;
    public final /* synthetic */ float b;

    public /* synthetic */ p(float f2, int i2, int i3) {
        this.f33803a = i3;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33803a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                s.b(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                s.b(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                j7.l(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                in.swiggy.android.composer.feature.referral.ui.e.t(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                in.swiggy.android.widget.dish.compose.t.B(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                androidx.transition.o.g(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
