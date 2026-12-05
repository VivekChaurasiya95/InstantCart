package in.swiggy.android.widget.compose.kit;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69875a;
    public final /* synthetic */ h0 b;

    public /* synthetic */ g0(in.swiggy.android.widget.im.cross.sell.compose.factory.c cVar, h0 h0Var) {
        this.f69875a = 2;
        this.b = h0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f69875a;
        h0 h0Var = this.b;
        switch (i2) {
            case 0:
                if (!h0Var.o.get()) {
                    h0Var.q.invoke();
                }
                break;
            case 1:
                if (h0Var.o.compareAndSet(false, true)) {
                    h0Var.r.invoke();
                }
                break;
            default:
                h0Var.v.invoke();
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g0(h0 h0Var, int i2) {
        this.f69875a = i2;
        this.b = h0Var;
    }
}
