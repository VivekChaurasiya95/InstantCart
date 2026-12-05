package in.swiggy.android.widget.dish.compose;

import in.swiggy.android.widget.dish.compose.kit.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70819a;
    public final /* synthetic */ a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f70820c;

    public /* synthetic */ h(a0 a0Var, int i2, int i3) {
        this.f70819a = i3;
        this.b = a0Var;
        this.f70820c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70819a;
        int i3 = this.f70820c;
        a0 a0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t.h(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                t.p(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                t.p(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                t.G(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                t.F(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                t.F(a0Var, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
