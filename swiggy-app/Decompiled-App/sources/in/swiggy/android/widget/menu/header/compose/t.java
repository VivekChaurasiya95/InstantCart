package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75637a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f75638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f75639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75640e;

    public /* synthetic */ t(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, Function1 function1, int i2, int i3) {
        this.f75637a = i3;
        this.b = m1Var;
        this.f75638c = yVar;
        this.f75639d = function1;
        this.f75640e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75637a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h0.Q(this.b, this.f75638c, this.f75639d, mVar, androidx.compose.runtime.j.t(this.f75640e | 1));
                break;
            default:
                h0.x(this.b, this.f75638c, this.f75639d, mVar, androidx.compose.runtime.j.t(this.f75640e | 1));
                break;
        }
        return Unit.f87273a;
    }
}
