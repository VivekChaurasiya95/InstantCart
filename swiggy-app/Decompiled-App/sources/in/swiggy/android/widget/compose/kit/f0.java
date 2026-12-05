package in.swiggy.android.widget.compose.kit;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69872a;
    public final /* synthetic */ h0 b;

    public /* synthetic */ f0(h0 h0Var, int i2) {
        this.f69872a = i2;
        this.b = h0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f69872a;
        h0 h0Var = this.b;
        b bVar = (b) obj;
        switch (i2) {
            case 0:
                bVar.getClass();
                if (!h0Var.o.get()) {
                    h0Var.p.invoke(bVar);
                }
                break;
            default:
                bVar.getClass();
                h0Var.t.invoke(bVar);
                break;
        }
        return Unit.f87273a;
    }
}
