package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s8 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35565a;
    public final /* synthetic */ q9 b;

    public /* synthetic */ s8(q9 q9Var, int i2, int i3) {
        this.f35565a = i3;
        this.b = q9Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35565a;
        q9 q9Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                e9.o(q9Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                e9.q(q9Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                e9.q(q9Var, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                e9.a(q9Var, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
