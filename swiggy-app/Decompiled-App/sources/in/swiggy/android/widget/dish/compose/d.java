package in.swiggy.android.widget.dish.compose;

import in.swiggy.android.widget.dish.compose.kit.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70748a;
    public final /* synthetic */ a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f70749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f70750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70751e;

    public /* synthetic */ d(a0 a0Var, androidx.compose.ui.q qVar, Function0 function0, int i2, int i3) {
        this.f70748a = i3;
        this.b = a0Var;
        this.f70749c = qVar;
        this.f70750d = function0;
        this.f70751e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70748a;
        int i3 = this.f70751e;
        Function0 function0 = this.f70750d;
        androidx.compose.ui.q qVar = this.f70749c;
        a0 a0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t.w(a0Var, qVar, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                t.l(a0Var, qVar, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
